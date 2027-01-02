package dev.vortexnode.sbrowserx.extension;

import android.app.Activity;
import android.app.Application;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.content.IntentFilter;
import android.net.TrafficStats;
import android.os.BatteryManager;
import android.os.Debug;
import android.os.Process;
import android.os.SystemClock;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.view.FrameMetrics;
import android.view.Window;
import android.util.Log;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class SBrowserXLogManager {
    private static final String TAG = "SBrowserXLog";
    private static final String LAST_CRASH_FILE = "sbrowserx_last_crash.txt";
    private static final String TELEMETRY_FILE = "sbrowserx_telemetry.log";
    private static final String DOWNLOAD_SUBDIR = "SBrowserX-logs";
    private static final int MAX_RING_EVENTS = 500;
    private static final long MAX_TELEMETRY_BYTES = 512L * 1024L;
    private static final long SAMPLE_INTERVAL_MS = 60_000L;
    private static final long WARMUP_GRACE_MS = 3_000L;
    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static volatile boolean sCrashHandlerInstalled = false;

    // --- Lightweight Telemetry State ---
    private static volatile boolean sTelemetryInited = false;
    private static volatile Context sAppCtx = null;
    private static volatile long sSessionStartWallMs = 0L;
    private static volatile long sSessionStartCpuMs = 0L;
    private static volatile long sLastSampleWallMs = 0L;
    private static volatile long sLastSampleCpuMs = 0L;
    private static volatile long sStartRxBytes = -1L;
    private static volatile long sStartTxBytes = -1L;
    private static volatile int sStartBatteryPct = -1;
    private static volatile int sStartChargeUah = -1;

    private static final Object TELEMETRY_LOCK = new Object();
    private static final java.util.ArrayDeque<String> sEventRing = new java.util.ArrayDeque<>(MAX_RING_EVENTS);
    private static final java.util.HashMap<String, String> sLastDedupByTag = new java.util.HashMap<>();
    private static double sCpuPctSum = 0.0;
    private static double sCpuPctPeak = 0.0;
    private static int sCpuSamples = 0;
    private static long sRamMbSum = 0L;
    private static long sRamMbPeak = 0L;
    private static long sLastRamMb = 0L;
    private static int sRamSamples = 0;
    private static int sAnomalyCount = 0;

    // FrameMetrics counters (API 24+)
    private static volatile long sTotalFrames = 0L;
    private static volatile long sJankFrames = 0L;
    private static volatile long sFreezeFrames = 0L;
    private static volatile double sFrameTotalMsSum = 0.0;
    private static volatile double sFrameMaxMs = 0.0;
    private static volatile int sFrameMetricsWindowHash = 0;

    public static final class SessionSnapshot {
        public long durationSec;
        public double cpuAvgPct;
        public double cpuPeakPct;
        public double fpsAvg;
        public double jankPct;
        public long ramAvgMb;
        public long ramPeakMb;
        public int batteryDeltaPct;
        public int batteryMahEst;
        public float batteryTempC;
        public boolean isCharging;
        public double browserMahEst;
        public long rxBytes;
        public long txBytes;
        public int statusLevel; // 0 = optimal, 1 = elevated, 2 = anomaly
    }

    private SBrowserXLogManager() {}

    public static synchronized void installCrashHandler(final Context ctx) {
        if (sCrashHandlerInstalled || ctx == null) return;
        final Context appCtx = ctx.getApplicationContext() != null ? ctx.getApplicationContext() : ctx;
        final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        if (previous instanceof SbxCrashHandler) {
            sCrashHandlerInstalled = true;
            initTelemetry(appCtx);
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(new SbxCrashHandler(appCtx, previous));
        sCrashHandlerInstalled = true;
        initTelemetry(appCtx);
    }

    public static synchronized void initTelemetry(Context ctx) {
        if (sTelemetryInited || ctx == null) return;
        sAppCtx = ctx.getApplicationContext() != null ? ctx.getApplicationContext() : ctx;
        sTelemetryInited = true;
        sSessionStartWallMs = SystemClock.elapsedRealtime();
        sSessionStartCpuMs = Process.getElapsedCpuTime();
        sLastSampleWallMs = sSessionStartWallMs;
        sLastSampleCpuMs = sSessionStartCpuMs;
        try {
            int uid = Process.myUid();
            long rx = TrafficStats.getUidRxBytes(uid);
            long tx = TrafficStats.getUidTxBytes(uid);
            if (rx >= 0) sStartRxBytes = rx;
            if (tx >= 0) sStartTxBytes = tx;
        } catch (Throwable ignored) {}
        try {
            BatteryManager bm = (BatteryManager) sAppCtx.getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                int cap = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                if (cap >= 0 && cap <= 100) sStartBatteryPct = cap;
                int chg = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CHARGE_COUNTER);
                if (chg > 0) sStartChargeUah = chg;
            }
        } catch (Throwable ignored) {}
        try {
            if (sAppCtx instanceof Application) {
                ((Application) sAppCtx).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
                    @Override public void onActivityCreated(Activity a, Bundle b) {}
                    @Override public void onActivityStarted(Activity a) {}
                    @Override public void onActivityResumed(Activity a) { attachFrameMetrics(a); }
                    @Override public void onActivityPaused(Activity a) {}
                    @Override public void onActivityStopped(Activity a) {}
                    @Override public void onActivitySaveInstanceState(Activity a, Bundle b) {}
                    @Override public void onActivityDestroyed(Activity a) {}
                });
            }
        } catch (Throwable ignored) {}
        try {
            if (SBrowserXPrefs.isDebugLoggingEnabled(sAppCtx)) {
                appendTelemetryFileLine(sAppCtx, readableTimestamp() + " === SESSION START (pid=" + Process.myPid() + ") ===");
            }
        } catch (Throwable ignored) {}
        scheduleNextSample();
    }

    private static void scheduleNextSample() {
        MAIN_HANDLER.postDelayed(() -> {
            try {
                Context ctx = sAppCtx;
                if (ctx != null && (SBrowserXPrefs.isDebugLoggingEnabled(ctx) || SBrowserXPrefs.isExitSummaryEnabled(ctx))) {
                    sampleMetricsInternal(ctx, SBrowserXPrefs.isDebugLoggingEnabled(ctx));
                }
            } catch (Throwable ignored) {}
            scheduleNextSample();
        }, SAMPLE_INTERVAL_MS);
    }

    public static void attachFrameMetrics(Activity activity) {
        if (activity == null || Build.VERSION.SDK_INT < 24) return;
        try {
            Context ctx = activity.getApplicationContext();
            if (!SBrowserXPrefs.isDebugLoggingEnabled(ctx) && !SBrowserXPrefs.isExitSummaryEnabled(ctx)) return;
            Window win = activity.getWindow();
            if (win == null) return;
            int h = System.identityHashCode(win);
            if (h == sFrameMetricsWindowHash) return;
            sFrameMetricsWindowHash = h;
            win.addOnFrameMetricsAvailableListener((window, frameMetrics, dropCountSinceLastInvocation) -> {
                try {
                    if (sSessionStartWallMs > 0L && (SystemClock.elapsedRealtime() - sSessionStartWallMs) < WARMUP_GRACE_MS) {
                        return;
                    }
                    if (frameMetrics.getMetric(FrameMetrics.FIRST_DRAW_FRAME) == 1L) {
                        return;
                    }
                    long totalNs = frameMetrics.getMetric(FrameMetrics.TOTAL_DURATION);
                    double totalMs = totalNs / 1_000_000.0;
                    double budgetMs = 16.67;
                    if (Build.VERSION.SDK_INT >= 31) {
                        long deadlineNs = frameMetrics.getMetric(FrameMetrics.DEADLINE);
                        if (deadlineNs > 0L) {
                            budgetMs = deadlineNs / 1_000_000.0;
                        }
                    }
                    sTotalFrames++;
                    sFrameTotalMsSum += Math.min(totalMs, 100.0);
                    if (totalMs > sFrameMaxMs) sFrameMaxMs = totalMs;
                    if (totalMs > (budgetMs + 2.0)) sJankFrames++;
                    if (totalMs > Math.max(50.0, budgetMs * 3.0)) sFreezeFrames++;
                } catch (Throwable ignored) {}
            }, MAIN_HANDLER);
        } catch (Throwable ignored) {}
    }

    public static void logEvent(String tag, String msg) {
        Context ctx = sAppCtx != null ? sAppCtx : SBrowserXPrefs.getAppContext();
        if (ctx == null || !SBrowserXPrefs.isDebugLoggingEnabled(ctx)) return;
        if (tag == null || msg == null) return;
        synchronized (TELEMETRY_LOCK) {
            int sp = msg.indexOf(' ');
            String dedupKey = sp > 0 ? (tag + ":" + msg.substring(0, sp)) : tag;
            String prev = sLastDedupByTag.get(dedupKey);
            if (msg.equals(prev)) return;
            sLastDedupByTag.put(dedupKey, msg);
            String line = readableTimestamp() + " [" + tag + "] " + msg;
            if (sEventRing.size() >= MAX_RING_EVENTS) sEventRing.pollFirst();
            sEventRing.addLast(line);
            appendTelemetryFileLine(ctx, line);
        }
    }

    private static void logAnomaly(Context ctx, String msg) {
        synchronized (TELEMETRY_LOCK) {
            sAnomalyCount++;
            String line = readableTimestamp() + " [ANOMALY] " + msg;
            if (sEventRing.size() >= MAX_RING_EVENTS) sEventRing.pollFirst();
            sEventRing.addLast(line);
            if (ctx != null && SBrowserXPrefs.isDebugLoggingEnabled(ctx)) {
                appendTelemetryFileLine(ctx, line);
            }
        }
    }

    private static void appendTelemetryFileLine(Context ctx, String line) {
        if (ctx == null) return;
        try {
            File f = new File(ctx.getFilesDir(), TELEMETRY_FILE);
            if (f.exists() && f.length() > MAX_TELEMETRY_BYTES) {
                File old = new File(ctx.getFilesDir(), TELEMETRY_FILE + ".1");
                if (old.exists()) old.delete();
                f.renameTo(old);
            }
            try (FileOutputStream fos = new FileOutputStream(f, true)) {
                fos.write((line + "\n").getBytes(StandardCharsets.UTF_8));
            }
        } catch (Throwable ignored) {}
    }

    private static java.util.List<String> readPersistentTelemetryTail(Context ctx, int maxLines) {
        if (ctx == null || maxLines <= 0) return null;
        java.util.ArrayDeque<String> tail = new java.util.ArrayDeque<>(maxLines);
        File[] files = new File[] {
                new File(ctx.getFilesDir(), TELEMETRY_FILE + ".1"),
                new File(ctx.getFilesDir(), TELEMETRY_FILE)
        };
        for (File f : files) {
            if (!f.exists() || f.length() <= 0) continue;
            try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (tail.size() >= maxLines) tail.pollFirst();
                    tail.addLast(line);
                }
            } catch (Throwable ignored) {}
        }
        return new java.util.ArrayList<>(tail);
    }

    private static void sampleMetricsInternal(Context ctx, boolean writeLine) {
        long nowWall = SystemClock.elapsedRealtime();
        long nowCpu = Process.getElapsedCpuTime();
        long dWall = Math.max(1L, nowWall - sLastSampleWallMs);
        long dCpu = Math.max(0L, nowCpu - sLastSampleCpuMs);
        sLastSampleWallMs = nowWall;
        sLastSampleCpuMs = nowCpu;

        int cores = Math.max(1, Runtime.getRuntime().availableProcessors());
        double cpuPct = Math.min(100.0, (dCpu * 100.0) / (dWall * (double) cores));

        Debug.MemoryInfo mi = new Debug.MemoryInfo();
        Debug.getMemoryInfo(mi);
        long pssMb = Math.max(1L, mi.getTotalPss() / 1024L);
        long javaMb = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (1024L * 1024L);
        long nativeMb = Debug.getNativeHeapAllocatedSize() / (1024L * 1024L);

        int batPct = -1;
        int curMa = 0;
        float tempC = 0f;
        try {
            BatteryManager bm = (BatteryManager) ctx.getSystemService(Context.BATTERY_SERVICE);
            if (bm != null) {
                batPct = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                curMa = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CURRENT_NOW) / 1000;
            }
            Intent bi = ctx.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            if (bi != null) {
                tempC = bi.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f;
            }
        } catch (Throwable ignored) {}

        synchronized (TELEMETRY_LOCK) {
            sCpuPctSum += cpuPct;
            if (cpuPct > sCpuPctPeak) sCpuPctPeak = cpuPct;
            sCpuSamples++;

            if (sLastRamMb > 0 && (pssMb - sLastRamMb) > 80L) {
                logAnomaly(ctx, "RAM jump +" + (pssMb - sLastRamMb) + " MB (" + sLastRamMb + " -> " + pssMb + " MB)");
            }
            sLastRamMb = pssMb;
            sRamMbSum += pssMb;
            if (pssMb > sRamMbPeak) sRamMbPeak = pssMb;
            sRamSamples++;

            if (cpuPct > 35.0) {
                logAnomaly(ctx, String.format(Locale.US, "High CPU %.1f%% (cores=%d)", cpuPct, cores));
            }
            double jankPct = sTotalFrames > 0 ? (sJankFrames * 100.0 / sTotalFrames) : 0.0;
            if (sTotalFrames >= 60 && jankPct > 15.0) {
                logAnomaly(ctx, String.format(Locale.US, "High jank %.1f%% (freeze=%d, max=%.1fms)", jankPct, sFreezeFrames, sFrameMaxMs));
            }

            if (writeLine) {
                String line = String.format(Locale.US,
                        "%s [TELEMETRY] cpu=%.1f%% ram=%dMB(java=%d,nat=%d) frames=%d(jank=%d,max=%.1fms) bat=%d%%(%dmA,%.1fC)",
                        readableTimestamp(), cpuPct, pssMb, javaMb, nativeMb,
                        sTotalFrames, sJankFrames, sFrameMaxMs, batPct, curMa, tempC);
                if (sEventRing.size() >= MAX_RING_EVENTS) sEventRing.pollFirst();
                sEventRing.addLast(line);
                appendTelemetryFileLine(ctx, line);
            }
        }
    }

    public static SessionSnapshot captureSessionSnapshot(Context ctx) {
        SessionSnapshot s = new SessionSnapshot();
        try {
            if (!sTelemetryInited && ctx != null) initTelemetry(ctx);
            sampleMetricsInternal(ctx, false);

            long nowWall = SystemClock.elapsedRealtime();
            s.durationSec = Math.max(1L, (nowWall - sSessionStartWallMs) / 1000L);

            synchronized (TELEMETRY_LOCK) {
                s.cpuAvgPct = sCpuSamples > 0 ? (sCpuPctSum / sCpuSamples) : 0.0;
                s.cpuPeakPct = sCpuPctPeak;
                s.ramAvgMb = sRamSamples > 0 ? (sRamMbSum / sRamSamples) : sLastRamMb;
                s.ramPeakMb = Math.max(sRamMbPeak, s.ramAvgMb);
                s.jankPct = sTotalFrames > 0 ? (sJankFrames * 100.0 / sTotalFrames) : 0.0;
                if (sTotalFrames > 0 && sFrameTotalMsSum > 0.0) {
                    double avgFrameMs = sFrameTotalMsSum / sTotalFrames;
                    s.fpsAvg = Math.min(120.0, 1000.0 / Math.max(8.33, avgFrameMs));
                } else {
                    s.fpsAvg = 0.0;
                }
            }

            try {
                int uid = Process.myUid();
                long rx = TrafficStats.getUidRxBytes(uid);
                long tx = TrafficStats.getUidTxBytes(uid);
                s.rxBytes = (sStartRxBytes >= 0 && rx >= sStartRxBytes) ? (rx - sStartRxBytes) : 0L;
                s.txBytes = (sStartTxBytes >= 0 && tx >= sStartTxBytes) ? (tx - sStartTxBytes) : 0L;
            } catch (Throwable ignored) {}

            try {
                BatteryManager bm = (BatteryManager) ctx.getSystemService(Context.BATTERY_SERVICE);
                if (bm != null) {
                    int nowPct = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
                    if (sStartBatteryPct >= 0 && nowPct >= 0) {
                        s.batteryDeltaPct = Math.max(0, sStartBatteryPct - nowPct);
                    }
                    int nowChg = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CHARGE_COUNTER);
                    if (sStartChargeUah > 0 && nowChg > 0 && sStartChargeUah >= nowChg) {
                        s.batteryMahEst = (sStartChargeUah - nowChg) / 1000;
                    }
                }
                Intent bi = ctx.registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
                if (bi != null) {
                    s.batteryTempC = bi.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10f;
                    int plugged = bi.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
                    int status = bi.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
                    s.isCharging = (plugged != 0) || (status == BatteryManager.BATTERY_STATUS_CHARGING);
                }
                long cpuMsTotal = Math.max(0L, Process.getElapsedCpuTime() - sSessionStartCpuMs);
                double cpuMah = (cpuMsTotal / 3600000.0) * 260.0;
                double activeMah = (s.durationSec / 3600.0) * 32.0;
                double netMah = ((s.rxBytes + s.txBytes) / (1024.0 * 1024.0)) * 0.45;
                s.browserMahEst = Math.max(0.1, cpuMah + activeMah + netMah);
            } catch (Throwable ignored) {}

            if (sAnomalyCount > 0 || s.cpuPeakPct > 45.0 || (sTotalFrames >= 60 && s.jankPct > 15.0)) {
                s.statusLevel = 2;
            } else if (s.cpuAvgPct > 15.0 || (sTotalFrames >= 30 && s.jankPct > 7.0) || s.ramPeakMb > 700) {
                s.statusLevel = 1;
            } else {
                s.statusLevel = 0;
            }
        } catch (Throwable ignored) {}
        return s;
    }

    private static String buildTelemetrySummary(Context ctx) {
        StringBuilder sb = new StringBuilder();
        try {
            SessionSnapshot snap = captureSessionSnapshot(ctx);
            sb.append("=== Telemetry Summary ===\n");
            sb.append(String.format(Locale.US,
                    "Session: %ds | CPU avg=%.1f%% peak=%.1f%% | GPU fps=%.0f jank=%.1f%%(freeze=%d) | RAM avg=%dMB peak=%dMB | Bat delta=%d%% (~%dmAh, %.1fC) | Data rx=%dKB tx=%dKB | Anomalies=%d\n",
                    snap.durationSec, snap.cpuAvgPct, snap.cpuPeakPct, snap.fpsAvg, snap.jankPct, sFreezeFrames,
                    snap.ramAvgMb, snap.ramPeakMb, snap.batteryDeltaPct, snap.batteryMahEst, snap.batteryTempC,
                    snap.rxBytes / 1024L, snap.txBytes / 1024L, sAnomalyCount));
            java.util.List<String> persisted = readPersistentTelemetryTail(ctx, 1200);
            if (persisted != null && !persisted.isEmpty()) {
                sb.append("\n=== Telemetry History (").append(persisted.size()).append(" lines across restarts) ===\n");
                for (String ev : persisted) {
                    sb.append(ev).append('\n');
                }
            } else {
                synchronized (TELEMETRY_LOCK) {
                    if (!sEventRing.isEmpty()) {
                        sb.append("\n=== Telemetry Events (").append(sEventRing.size()).append(") ===\n");
                        for (String ev : sEventRing) {
                            sb.append(ev).append('\n');
                        }
                    }
                }
            }
            sb.append('\n');
        } catch (Throwable ignored) {}
        return sb.toString();
    }

    private static final class SbxCrashHandler implements Thread.UncaughtExceptionHandler {
        private final Context appCtx;
        private final Thread.UncaughtExceptionHandler previous;

        SbxCrashHandler(Context appCtx, Thread.UncaughtExceptionHandler previous) {
            this.appCtx = appCtx;
            this.previous = previous;
        }

        @Override
        public void uncaughtException(Thread thread, Throwable throwable) {
            try {
                String report = buildCrashReport(appCtx, thread, throwable);
                writeInternalCrash(appCtx, report);
                SBrowserXPrefs.setPendingCrashDialog(appCtx, true);
                try {
                    saveLogToDownloads(appCtx, report, "sbrowserx-crash");
                } catch (Throwable ignored) {}
            } catch (Throwable ignored) {}
            if (previous != null) {
                previous.uncaughtException(thread, throwable);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
        }
    }

    private static boolean isRu(Context ctx) {
        String lang = Locale.getDefault().getLanguage();
        return "ru".equalsIgnoreCase(lang);
    }

    private static String timestamp() {
        return new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
    }

    private static String readableTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
    }

    private static String buildHeader(Context ctx, String kind) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== SBrowserX ").append(kind).append(" ===\n");
        sb.append("Time: ").append(readableTimestamp()).append('\n');
        sb.append("SBrowserX: v").append(SBrowserXChangelogDialog.CURRENT_VERSION).append('\n');
        sb.append("Device: ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL).append('\n');
        sb.append("Android: ").append(Build.VERSION.RELEASE).append(" (SDK ").append(Build.VERSION.SDK_INT).append(")\n");
        sb.append("PID: ").append(Process.myPid()).append('\n');
        if (ctx != null) {
            sb.append("Debug logging: ").append(SBrowserXPrefs.isDebugLoggingEnabled(ctx)).append('\n');
        }
        sb.append('\n');
        return sb.toString();
    }

    private static String capturePidLogcat(Context ctx, int maxLines) {
        StringBuilder sb = new StringBuilder();
        java.lang.Process proc = null;
        try {
            int pid = Process.myPid();
            long clearSince = ctx != null ? SBrowserXPrefs.getLogClearSinceMs(ctx) : 0L;
            String[] cmd;
            if (clearSince > 0L) {
                String sinceStr = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US).format(new Date(clearSince));
                cmd = new String[]{
                        "logcat", "-d", "-v", "threadtime", "-T", sinceStr, "-t", String.valueOf(maxLines), "--pid=" + pid
                };
            } else {
                cmd = new String[]{
                        "logcat", "-d", "-v", "threadtime", "-t", String.valueOf(maxLines), "--pid=" + pid
                };
            }
            proc = Runtime.getRuntime().exec(cmd);
            int filteredInvalidRes = 0;
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.contains("Invalid resource ID 0x00000000")) {
                        filteredInvalidRes++;
                        continue;
                    }
                    sb.append(line).append('\n');
                }
            }
            if (filteredInvalidRes > 0) {
                sb.append("[SBrowserXLogManager] Filtered ")
                  .append(filteredInvalidRes)
                  .append(" stock \"Invalid resource ID 0x00000000\" noise lines.\n");
            }
        } catch (Throwable t) {
            sb.append("logcat capture error: ").append(t).append('\n');
        } finally {
            if (proc != null) {
                try { proc.destroy(); } catch (Throwable ignored) {}
            }
        }
        return sb.toString();
    }

    private static String buildCrashReport(Context ctx, Thread thread, Throwable throwable) {
        StringBuilder sb = new StringBuilder();
        sb.append(buildHeader(ctx, "CRASH REPORT"));
        sb.append("Thread: ").append(thread != null ? thread.getName() : "unknown").append('\n');
        sb.append("Exception:\n");
        sb.append(Log.getStackTraceString(throwable)).append('\n');
        sb.append("=== Process Logcat (tail) ===\n");
        sb.append(capturePidLogcat(ctx, 450));
        return sb.toString();
    }

    public static String collectLiveLog(Context ctx) {
        StringBuilder sb = new StringBuilder();
        sb.append(buildHeader(ctx, "DIAGNOSTIC LOG"));
        sb.append(buildTelemetrySummary(ctx));
        sb.append("=== Process Logcat ===\n");
        sb.append(capturePidLogcat(ctx, 1500));
        String lastCrash = readInternalCrash(ctx);
        if (lastCrash != null && !lastCrash.isEmpty()) {
            sb.append("\n=== Last Recorded Crash ===\n");
            sb.append(lastCrash);
        }
        return sb.toString();
    }

    private static void writeInternalCrash(Context ctx, String content) {
        try {
            File f = new File(ctx.getFilesDir(), LAST_CRASH_FILE);
            try (FileOutputStream fos = new FileOutputStream(f, false)) {
                fos.write(content.getBytes(StandardCharsets.UTF_8));
                fos.flush();
            }
        } catch (Throwable ignored) {}
    }

    public static String readInternalCrash(Context ctx) {
        if (ctx == null) return null;
        try {
            File f = new File(ctx.getFilesDir(), LAST_CRASH_FILE);
            if (!f.exists() || f.length() <= 0) return null;
            byte[] buf = new byte[(int) Math.min(f.length(), 512 * 1024)];
            try (FileInputStream fis = new FileInputStream(f)) {
                int read = fis.read(buf);
                if (read > 0) {
                    return new String(buf, 0, read, StandardCharsets.UTF_8);
                }
            }
        } catch (Throwable ignored) {}
        return null;
    }

    public static void clearInternalCrash(Context ctx) {
        if (ctx == null) return;
        try {
            File f = new File(ctx.getFilesDir(), LAST_CRASH_FILE);
            if (f.exists()) f.delete();
        } catch (Throwable ignored) {}
        SBrowserXPrefs.setPendingCrashDialog(ctx, false);
    }

    public static void clearAllLogsAsync(final Activity act) {
        if (act == null) return;
        final boolean ru = isRu(act);
        new Thread(() -> {
            clearInternalCrash(act);
            try {
                File tf = new File(act.getFilesDir(), TELEMETRY_FILE);
                if (tf.exists()) tf.delete();
                File tf1 = new File(act.getFilesDir(), TELEMETRY_FILE + ".1");
                if (tf1.exists()) tf1.delete();
                synchronized (TELEMETRY_LOCK) {
                    sEventRing.clear();
                    sLastDedupByTag.clear();
                    sAnomalyCount = 0;
                }
            } catch (Throwable ignored) {}
            SBrowserXPrefs.setLogClearSinceMs(act, System.currentTimeMillis());
            java.lang.Process proc = null;
            try {
                proc = Runtime.getRuntime().exec(new String[]{"logcat", "-c"});
                proc.waitFor();
            } catch (Throwable ignored) {
            } finally {
                if (proc != null) {
                    try { proc.destroy(); } catch (Throwable ignored) {}
                }
            }
            MAIN_HANDLER.post(() -> {
                if (!act.isFinishing() && !act.isDestroyed()) {
                    Toast.makeText(act,
                            ru ? "Логи и прошлый сбой очищены" : "Logs and last crash cleared",
                            Toast.LENGTH_SHORT).show();
                }
            });
        }, "sbx-clear-logs").start();
    }

    public static String saveLogToDownloads(Context ctx, String content, String prefix) {
        if (ctx == null || content == null) return null;
        String fileName = prefix + "-" + timestamp() + ".txt";
        byte[] bytes = content.getBytes(StandardCharsets.UTF_8);
        try {
            String customUriStr = SBrowserXPrefs.getLogFolderUri(ctx);
            if (customUriStr != null && !customUriStr.isEmpty()) {
                try {
                    Uri treeUri = Uri.parse(customUriStr);
                    String treeDocId = DocumentsContract.getTreeDocumentId(treeUri);
                    Uri parentDocUri = DocumentsContract.buildDocumentUriUsingTree(treeUri, treeDocId);
                    ContentResolver cr = ctx.getContentResolver();
                    Uri created = DocumentsContract.createDocument(cr, parentDocUri, "text/plain", fileName);
                    if (created != null) {
                        try (OutputStream os = cr.openOutputStream(created)) {
                            if (os != null) {
                                os.write(bytes);
                                os.flush();
                            }
                        }
                        String lbl = SBrowserXPrefs.getLogFolderLabel(ctx);
                        return (lbl != null && !lbl.isEmpty() ? lbl : "SAF") + "/" + fileName;
                    }
                } catch (Throwable safErr) {
                    Log.w(TAG, "SAF log save failed, falling back to Downloads", safErr);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver cr = ctx.getContentResolver();
                ContentValues cv = new ContentValues();
                cv.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
                cv.put(MediaStore.Downloads.MIME_TYPE, "text/plain");
                cv.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/" + DOWNLOAD_SUBDIR);
                cv.put(MediaStore.Downloads.IS_PENDING, 1);
                Uri uri = cr.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cv);
                if (uri != null) {
                    try (OutputStream os = cr.openOutputStream(uri)) {
                        if (os != null) {
                            os.write(bytes);
                            os.flush();
                        }
                    }
                    cv.clear();
                    cv.put(MediaStore.Downloads.IS_PENDING, 0);
                    cr.update(uri, cv, null, null);
                    return Environment.DIRECTORY_DOWNLOADS + "/" + DOWNLOAD_SUBDIR + "/" + fileName;
                }
            } else {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), DOWNLOAD_SUBDIR);
                if (!dir.exists()) dir.mkdirs();
                File out = new File(dir, fileName);
                try (FileOutputStream fos = new FileOutputStream(out)) {
                    fos.write(bytes);
                    fos.flush();
                }
                return out.getAbsolutePath();
            }
        } catch (Throwable t) {
            Log.w(TAG, "saveLogToDownloads failed", t);
        }
        return null;
    }

    public static void saveLiveLogAsync(final Activity act) {
        if (act == null) return;
        final boolean ru = isRu(act);
        new Thread(() -> {
            String log = collectLiveLog(act);
            final String savedPath = saveLogToDownloads(act, log, "sbrowserx-log");
            MAIN_HANDLER.post(() -> {
                if (!act.isFinishing() && !act.isDestroyed()) {
                    String msg = (savedPath != null)
                            ? (ru ? "Лог сохранён: " + savedPath : "Log saved: " + savedPath)
                            : (ru ? "Не удалось сохранить лог" : "Failed to save log");
                    Toast.makeText(act, msg, Toast.LENGTH_LONG).show();
                }
            });
        }, "sbx-save-log").start();
    }

    public static void shareLiveLogAsync(final Activity act) {
        if (act == null) return;
        new Thread(() -> {
            String log = collectLiveLog(act);
            MAIN_HANDLER.post(() -> shareTextAsFile(act, log, "sbrowserx-log-" + timestamp() + ".txt"));
        }, "sbx-share-log").start();
    }

    public static void shareTextAsFile(Activity act, String content, String fileName) {
        if (act == null || content == null) return;
        final boolean ru = isRu(act);
        try {
            File dir = new File(act.getFilesDir(), "Download");
            if (!dir.exists()) dir.mkdirs();
            File outFile = new File(dir, fileName);
            try (FileOutputStream fos = new FileOutputStream(outFile)) {
                fos.write(content.getBytes(StandardCharsets.UTF_8));
                fos.flush();
            }
            Class<?> fpCls = Class.forName("androidx.core.content.FileProvider");
            Method m = fpCls.getMethod("getUriForFile", Context.class, String.class, File.class);
            Uri uri = (Uri) m.invoke(null, act, act.getPackageName() + ".FileProvider", outFile);
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_STREAM, uri);
            send.putExtra(Intent.EXTRA_SUBJECT, fileName);
            send.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            act.startActivity(Intent.createChooser(send, ru ? "Отправить лог" : "Share log"));
        } catch (Throwable t) {
            Log.w(TAG, "shareTextAsFile failed", t);
            Toast.makeText(act, ru ? "Не удалось отправить лог" : "Failed to share log", Toast.LENGTH_SHORT).show();
        }
    }

    public static void showPendingCrashDialogIfNeeded(final Activity act) {
        if (act == null || act.isFinishing() || act.isDestroyed()) return;
        if (!SBrowserXPrefs.hasPendingCrashDialog(act)) return;
        SBrowserXPrefs.setPendingCrashDialog(act, false);
        final String crashText = readInternalCrash(act);
        if (crashText == null || crashText.isEmpty()) return;
        showCrashViewerDialog(act, crashText, true);
    }

    public static void showLastCrashDialog(final Activity act) {
        if (act == null || act.isFinishing() || act.isDestroyed()) return;
        final String crashText = readInternalCrash(act);
        if (crashText == null || crashText.isEmpty()) {
            boolean ru = isRu(act);
            Toast.makeText(act, ru ? "Сохранённых сбоев нет" : "No recorded crashes", Toast.LENGTH_SHORT).show();
            return;
        }
        showCrashViewerDialog(act, crashText, false);
    }

    private static void showCrashViewerDialog(final Activity act, final String crashText, final boolean fromStartup) {
        final boolean ru = isRu(act);
        boolean night = SBrowserXHooks.isBrowserNightMode(act);
        int dialogTheme = night
                ? android.R.style.Theme_DeviceDefault_Dialog_Alert
                : android.R.style.Theme_DeviceDefault_Light_Dialog_Alert;

        String preview = crashText.length() > 4000 ? crashText.substring(0, 4000) + "\n..." : crashText;
        ScrollView sv = new ScrollView(act);
        int pad = Math.round(16f * act.getResources().getDisplayMetrics().density);
        sv.setPadding(pad, pad / 2, pad, pad / 2);
        TextView tv = new TextView(act);
        tv.setText(fromStartup
                ? (ru ? "Предыдущая сессия завершилась сбоем. Копия отчёта сохранена в Загрузки/SBrowserX-logs.\n\n"
                        : "The previous session crashed. A copy was saved to Downloads/SBrowserX-logs.\n\n") + preview
                : preview);
        tv.setTextSize(12f);
        tv.setTypeface(android.graphics.Typeface.MONOSPACE);
        tv.setTextIsSelectable(true);
        sv.addView(tv);

        AlertDialog.Builder b = new AlertDialog.Builder(act, dialogTheme);
        b.setTitle(fromStartup
                ? (ru ? "Обнаружен сбой SBrowserX" : "SBrowserX crash detected")
                : (ru ? "Последний сбой" : "Last crash report"));
        b.setView(sv);
        b.setPositiveButton(ru ? "Отправить" : "Share", (d, w) ->
                shareTextAsFile(act, crashText, "sbrowserx-crash-" + timestamp() + ".txt"));
        b.setNeutralButton(ru ? "В Загрузки" : "Save", (d, w) -> {
            String path = saveLogToDownloads(act, crashText, "sbrowserx-crash");
            Toast.makeText(act,
                    path != null
                            ? (ru ? "Сохранено: " + path : "Saved: " + path)
                            : (ru ? "Ошибка сохранения" : "Save failed"),
                    Toast.LENGTH_LONG).show();
        });
        b.setNegativeButton(fromStartup ? (ru ? "Закрыть" : "Close") : (ru ? "Очистить" : "Clear"), (d, w) -> {
            if (!fromStartup) {
                clearInternalCrash(act);
                Toast.makeText(act, ru ? "Лог сбоя очищен" : "Crash log cleared", Toast.LENGTH_SHORT).show();
            }
        });
        b.show();
    }
}
