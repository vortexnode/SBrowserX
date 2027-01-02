package dev.vortexnode.sbrowserx.extension;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * One UI 8.5 frosted-glass Session Summary card shown before browser exit
 * when the opt-in "Session summary on exit" toggle is enabled in SBrowserX Hub.
 */
public final class SBrowserXExitSummaryDialog {

    private SBrowserXExitSummaryDialog() {}

    public static void show(final Activity activity, final Runnable onConfirmExit) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            if (onConfirmExit != null) onConfirmExit.run();
            return;
        }
        try {
            final SBrowserXLogManager.SessionSnapshot snap = SBrowserXLogManager.captureSessionSnapshot(activity);
            final boolean night = SBrowserXHooks.isBrowserNightMode(activity);
            final float d = activity.getResources().getDisplayMetrics().density;

            final Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(true);
            dialog.setCanceledOnTouchOutside(true);

            Window win = dialog.getWindow();

            // Outer wrapper so margins and scale/blur animation never clip
            FrameLayout rootWrap = new FrameLayout(activity);
            int outerPad = Math.round(18 * d);
            rootWrap.setPadding(outerPad, outerPad, outerPad, outerPad);

            final LinearLayout card = new LinearLayout(activity);
            card.setOrientation(LinearLayout.VERTICAL);
            int cardPadH = Math.round(20 * d);
            int cardPadV = Math.round(20 * d);
            card.setPadding(cardPadH, cardPadV, cardPadH, cardPadV);
            SBrowserXHooks.applyExitCardGlass(card, win, activity, night, 28 * d);

            int textPrimary = night ? 0xFFF5F7FA : 0xFF12141A;
            int textSecondary = night ? 0xFF9EA6B8 : 0xFF5A6270;

            // --- Header row: Title + Status Badge ---
            LinearLayout header = new LinearLayout(activity);
            header.setOrientation(LinearLayout.HORIZONTAL);
            header.setGravity(Gravity.CENTER_VERTICAL);

            LinearLayout titleCol = new LinearLayout(activity);
            titleCol.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams titleColLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            titleCol.setLayoutParams(titleColLp);

            TextView tvTitle = new TextView(activity);
            tvTitle.setText(SBrowserXStrings.get(SBrowserXStrings.EXIT_CARD_TITLE));
            tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
            tvTitle.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
            tvTitle.setTextColor(textPrimary);
            titleCol.addView(tvTitle);

            TextView tvSub = new TextView(activity);
            tvSub.setText(formatDuration(snap.durationSec) + "  •  SBrowserX");
            tvSub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
            tvSub.setTextColor(textSecondary);
            LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            subLp.topMargin = Math.round(2 * d);
            tvSub.setLayoutParams(subLp);
            titleCol.addView(tvSub);
            header.addView(titleCol);

            // Status badge
            int badgeColor;
            int badgeBgColor;
            String badgeText;
            if (snap.statusLevel == 2) {
                badgeColor = 0xFFFF5C5C;
                badgeBgColor = night ? 0x2E3D161A : 0x1FFF4444;
                badgeText = SBrowserXStrings.get(SBrowserXStrings.EXIT_STATUS_ANOMALY);
            } else if (snap.statusLevel == 1) {
                badgeColor = 0xFFFBBF24;
                badgeBgColor = night ? 0x2E3D2E10 : 0x22F59E0B;
                badgeText = SBrowserXStrings.get(SBrowserXStrings.EXIT_STATUS_ELEVATED);
            } else {
                badgeColor = 0xFF34D399;
                badgeBgColor = night ? 0x2E11382B : 0x1F10B981;
                badgeText = SBrowserXStrings.get(SBrowserXStrings.EXIT_STATUS_OPTIMAL);
            }

            LinearLayout badge = new LinearLayout(activity);
            badge.setOrientation(LinearLayout.HORIZONTAL);
            badge.setGravity(Gravity.CENTER_VERTICAL);
            badge.setPadding(Math.round(10 * d), Math.round(5 * d), Math.round(10 * d), Math.round(5 * d));
            GradientDrawable badgeBg = new GradientDrawable();
            badgeBg.setCornerRadius(16 * d);
            badgeBg.setColor(badgeBgColor);
            badgeBg.setStroke(Math.max(1, Math.round(0.8f * d)), (badgeColor & 0x00FFFFFF) | 0x66000000);
            badge.setBackground(badgeBg);

            View dot = new View(activity);
            GradientDrawable dotBg = new GradientDrawable();
            dotBg.setShape(GradientDrawable.OVAL);
            dotBg.setColor(badgeColor);
            dot.setBackground(dotBg);
            LinearLayout.LayoutParams dotLp = new LinearLayout.LayoutParams(Math.round(7 * d), Math.round(7 * d));
            dotLp.rightMargin = Math.round(6 * d);
            badge.addView(dot, dotLp);

            TextView tvBadge = new TextView(activity);
            tvBadge.setText(badgeText);
            tvBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
            tvBadge.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
            tvBadge.setTextColor(badgeColor);
            badge.addView(tvBadge);
            header.addView(badge);

            card.addView(header);

            int gap = Math.round(10 * d);
            String peakWord = SBrowserXStrings.get(SBrowserXStrings.EXIT_PEAK_LABEL);

            // --- Row 1: CPU (Blue) + GPU (Violet) ---
            LinearLayout row1 = new LinearLayout(activity);
            row1.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams row1Lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            row1Lp.topMargin = Math.round(16 * d);
            row1.setLayoutParams(row1Lp);

            String cpuMain = String.format(java.util.Locale.US, "%.1f%%", snap.cpuAvgPct);
            String cpuSub = peakWord + " " + String.format(java.util.Locale.US, "%.0f%%", snap.cpuPeakPct);
            View cpuTile = buildMetricTile(activity, d, night, 0xFF4C9AFF, ICON_CPU,
                    SBrowserXStrings.get(SBrowserXStrings.EXIT_METRIC_CPU), cpuMain, cpuSub);
            LinearLayout.LayoutParams leftLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            leftLp.rightMargin = gap / 2;
            row1.addView(cpuTile, leftLp);

            String gpuMain = snap.fpsAvg > 0 ? (Math.round(snap.fpsAvg) + " FPS") : "OK";
            String gpuSub = String.format(java.util.Locale.US, "%.1f%% jank", snap.jankPct);
            View gpuTile = buildMetricTile(activity, d, night, 0xFFA87CFF, ICON_GPU,
                    SBrowserXStrings.get(SBrowserXStrings.EXIT_METRIC_GPU), gpuMain, gpuSub);
            LinearLayout.LayoutParams rightLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            rightLp.leftMargin = gap / 2;
            row1.addView(gpuTile, rightLp);
            card.addView(row1);

            // --- Row 2: RAM (Teal) + Battery (Amber) ---
            LinearLayout row2 = new LinearLayout(activity);
            row2.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams row2Lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            row2Lp.topMargin = gap;
            row2.setLayoutParams(row2Lp);

            String ramMain = snap.ramAvgMb + " MB";
            String ramSub = peakWord + " " + snap.ramPeakMb + " MB";
            View ramTile = buildMetricTile(activity, d, night, 0xFF2DD4BF, ICON_RAM,
                    SBrowserXStrings.get(SBrowserXStrings.EXIT_METRIC_RAM), ramMain, ramSub);
            LinearLayout.LayoutParams left2Lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            left2Lp.rightMargin = gap / 2;
            row2.addView(ramTile, left2Lp);

            String mahStr = snap.browserMahEst >= 10.0
                    ? ("~" + Math.round(snap.browserMahEst) + " mAh")
                    : String.format(java.util.Locale.US, "~%.1f mAh", snap.browserMahEst);
            String batMain;
            String batSub;
            if (!snap.isCharging && snap.batteryDeltaPct > 0) {
                batMain = "-" + snap.batteryDeltaPct + "%";
                batSub = mahStr + (snap.batteryTempC > 0f ? String.format(java.util.Locale.US, " • %.1f°C", snap.batteryTempC) : "");
            } else {
                batMain = mahStr;
                String tempPart = snap.batteryTempC > 0f ? String.format(java.util.Locale.US, "%.1f°C", snap.batteryTempC) : "";
                batSub = snap.isCharging ? (tempPart.isEmpty() ? "⚡" : ("⚡ " + tempPart)) : tempPart;
            }
            View batTile = buildMetricTile(activity, d, night, 0xFFFBBF24, ICON_BATTERY,
                    SBrowserXStrings.get(SBrowserXStrings.EXIT_METRIC_BATTERY), batMain, batSub);
            LinearLayout.LayoutParams right2Lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            right2Lp.leftMargin = gap / 2;
            row2.addView(batTile, right2Lp);
            card.addView(row2);

            // --- Row 3: Data (Full-width Coral tile) ---
            String dataMain = "↓ " + formatBytes(snap.rxBytes) + "    ↑ " + formatBytes(snap.txBytes);
            View dataTile = buildMetricTile(activity, d, night, 0xFFFB923C, ICON_DATA,
                    SBrowserXStrings.get(SBrowserXStrings.EXIT_METRIC_DATA), dataMain, null);
            LinearLayout.LayoutParams dataLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            dataLp.topMargin = gap;
            card.addView(dataTile, dataLp);

            // --- Bottom OK Button ---
            final TextView btnOk = new TextView(activity);
            btnOk.setText(SBrowserXStrings.get(SBrowserXStrings.EXIT_BTN_OK));
            btnOk.setGravity(Gravity.CENTER);
            btnOk.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            btnOk.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
            btnOk.setTextColor(Color.WHITE);
            GradientDrawable btnBg = new GradientDrawable();
            btnBg.setCornerRadius(24 * d);
            btnBg.setColor(SBrowserXHooks.getExitAccentColorPublic(activity));
            btnOk.setBackground(btnBg);
            LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Math.round(48 * d));
            btnLp.topMargin = Math.round(16 * d);
            btnOk.setLayoutParams(btnLp);
            card.addView(btnOk);

            btnOk.setOnClickListener(v -> {
                btnOk.setEnabled(false);
                animateDissolveAndExit(card, dialog, onConfirmExit);
            });

            rootWrap.addView(card, new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            dialog.setContentView(rootWrap);

            if (win != null) {
                int w = Math.min(activity.getResources().getDisplayMetrics().widthPixels, Math.round(410 * d));
                win.setLayout(w, ViewGroup.LayoutParams.WRAP_CONTENT);
                win.setGravity(Gravity.CENTER);
            }

            // Smooth entrance animation
            card.setAlpha(0f);
            card.setScaleX(0.92f);
            card.setScaleY(0.92f);
            dialog.show();
            if (win != null) {
                try {
                    WindowManager.LayoutParams lp = win.getAttributes();
                    if (lp != null) {
                        lp.flags |= WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                        lp.dimAmount = night ? 0.82f : 0.72f;
                        win.setAttributes(lp);
                    }
                    win.setDimAmount(night ? 0.82f : 0.72f);
                } catch (Throwable ignored) {}
            }
            card.animate()
                    .alpha(1f)
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(210L)
                    .setInterpolator(new DecelerateInterpolator(1.6f))
                    .start();
        } catch (Throwable t) {
            if (onConfirmExit != null) onConfirmExit.run();
        }
    }

    private static void animateDissolveAndExit(final View card, final Dialog dialog, final Runnable onConfirmExit) {
        try {
            ValueAnimator va = ValueAnimator.ofFloat(0f, 1f);
            va.setDuration(240L);
            va.setInterpolator(new DecelerateInterpolator(1.4f));
            va.addUpdateListener(anim -> {
                float f = (Float) anim.getAnimatedValue();
                card.setAlpha(1f - f);
                float sc = 1f - (0.08f * f);
                card.setScaleX(sc);
                card.setScaleY(sc);
                if (Build.VERSION.SDK_INT >= 31) {
                    float blur = f * 28f;
                    if (blur >= 1.0f) {
                        try {
                            card.setRenderEffect(RenderEffect.createBlurEffect(blur, blur, Shader.TileMode.CLAMP));
                        } catch (Throwable ignored) {}
                    }
                }
            });
            va.addListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    try { dialog.dismiss(); } catch (Throwable ignored) {}
                    if (onConfirmExit != null) onConfirmExit.run();
                }
            });
            va.start();
        } catch (Throwable t) {
            try { dialog.dismiss(); } catch (Throwable ignored) {}
            if (onConfirmExit != null) onConfirmExit.run();
        }
    }

    private static final int ICON_CPU = 1;
    private static final int ICON_GPU = 2;
    private static final int ICON_RAM = 3;
    private static final int ICON_BATTERY = 4;
    private static final int ICON_DATA = 5;

    private static View buildMetricTile(Context ctx, float d, boolean night, int accent, int iconType,
                                        String label, String value, String subValue) {
        LinearLayout tile = new LinearLayout(ctx);
        tile.setOrientation(LinearLayout.HORIZONTAL);
        tile.setGravity(Gravity.CENTER_VERTICAL);
        tile.setPadding(Math.round(12 * d), Math.round(12 * d), Math.round(12 * d), Math.round(12 * d));

        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(18 * d);
        int tintAlpha = night ? 0x26 : 0x18;
        int strokeAlpha = night ? 0x66 : 0x44;
        bg.setColor((accent & 0x00FFFFFF) | (tintAlpha << 24));
        bg.setStroke(Math.max(1, Math.round(0.9f * d)), (accent & 0x00FFFFFF) | (strokeAlpha << 24));
        tile.setBackground(bg);

        MetricIconView icon = new MetricIconView(ctx, iconType, accent);
        LinearLayout.LayoutParams iconLp = new LinearLayout.LayoutParams(Math.round(28 * d), Math.round(28 * d));
        iconLp.rightMargin = Math.round(10 * d);
        tile.addView(icon, iconLp);

        LinearLayout textCol = new LinearLayout(ctx);
        textCol.setOrientation(LinearLayout.VERTICAL);

        TextView tvLabel = new TextView(ctx);
        tvLabel.setText(label);
        tvLabel.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        tvLabel.setTextColor(night ? 0xFFB8C0D0 : 0xFF525A68);
        textCol.addView(tvLabel);

        TextView tvVal = new TextView(ctx);
        tvVal.setText(value);
        tvVal.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
        tvVal.setTypeface(Typeface.create("sans-serif-medium", Typeface.BOLD));
        tvVal.setTextColor(night ? 0xFFFFFFFF : 0xFF111318);
        textCol.addView(tvVal);

        if (subValue != null && !subValue.isEmpty()) {
            TextView tvSub = new TextView(ctx);
            tvSub.setText(subValue);
            tvSub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
            tvSub.setTextColor(night ? 0xFF9EA6B8 : 0xFF666E7C);
            textCol.addView(tvSub);
        }

        tile.addView(textCol);
        return tile;
    }

    private static String formatDuration(long sec) {
        if (sec < 60) return sec + " s";
        long min = sec / 60;
        if (min < 60) return min + " min";
        long h = min / 60;
        long m = min % 60;
        return h + "h " + m + "m";
    }

    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        double kb = bytes / 1024.0;
        if (kb < 1024.0) return String.format(java.util.Locale.US, "%.1f KB", kb);
        double mb = kb / 1024.0;
        if (mb < 1024.0) return String.format(java.util.Locale.US, "%.1f MB", mb);
        return String.format(java.util.Locale.US, "%.2f GB", mb / 1024.0);
    }

    private static final class MetricIconView extends View {
        private final int type;
        private final Paint paint;

        MetricIconView(Context ctx, int type, int color) {
            super(ctx);
            this.type = type;
            float d = ctx.getResources().getDisplayMetrics().density;
            this.paint = new Paint(Paint.ANTI_ALIAS_FLAG);
            this.paint.setColor(color);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(1.9f * d);
            this.paint.setStrokeCap(Paint.Cap.ROUND);
            this.paint.setStrokeJoin(Paint.Join.ROUND);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float w = getWidth();
            float h = getHeight();
            float cx = w / 2f;
            float cy = h / 2f;
            float s = Math.min(w, h) * 0.36f;

            if (type == ICON_CPU || type == ICON_RAM) {
                RectF r = new RectF(cx - s, cy - s, cx + s, cy + s);
                canvas.drawRoundRect(r, s * 0.28f, s * 0.28f, paint);
                if (type == ICON_CPU) {
                    RectF inner = new RectF(cx - s * 0.42f, cy - s * 0.42f, cx + s * 0.42f, cy + s * 0.42f);
                    canvas.drawRoundRect(inner, s * 0.14f, s * 0.14f, paint);
                }
                float pin = s * 0.36f;
                for (float off : new float[] { -s * 0.45f, 0f, s * 0.45f }) {
                    canvas.drawLine(cx + off, cy - s, cx + off, cy - s - pin, paint);
                    canvas.drawLine(cx + off, cy + s, cx + off, cy + s + pin, paint);
                    canvas.drawLine(cx - s, cy + off, cx - s - pin, cy + off, paint);
                    canvas.drawLine(cx + s, cy + off, cx + s + pin, cy + off, paint);
                }
            } else if (type == ICON_GPU) {
                RectF r = new RectF(cx - s * 1.15f, cy - s * 0.72f, cx + s * 1.15f, cy + s * 0.72f);
                canvas.drawRoundRect(r, s * 0.25f, s * 0.25f, paint);
                canvas.drawCircle(cx - s * 0.35f, cy, s * 0.36f, paint);
                canvas.drawLine(cx + s * 0.35f, cy - s * 0.28f, cx + s * 0.75f, cy - s * 0.28f, paint);
                canvas.drawLine(cx + s * 0.35f, cy + s * 0.28f, cx + s * 0.75f, cy + s * 0.28f, paint);
            } else if (type == ICON_BATTERY) {
                RectF r = new RectF(cx - s * 0.62f, cy - s * 0.95f, cx + s * 0.62f, cy + s * 1.05f);
                canvas.drawRoundRect(r, s * 0.22f, s * 0.22f, paint);
                canvas.drawLine(cx - s * 0.26f, cy - s * 1.18f, cx + s * 0.26f, cy - s * 1.18f, paint);
                canvas.drawLine(cx - s * 0.25f, cy + s * 0.1f, cx + s * 0.25f, cy + s * 0.1f, paint);
            } else if (type == ICON_DATA) {
                // Down arrow (left) + Up arrow (right)
                float lx = cx - s * 0.48f;
                float rx = cx + s * 0.48f;
                canvas.drawLine(lx, cy - s * 0.85f, lx, cy + s * 0.85f, paint);
                Path p1 = new Path();
                p1.moveTo(lx - s * 0.35f, cy + s * 0.45f);
                p1.lineTo(lx, cy + s * 0.85f);
                p1.lineTo(lx + s * 0.35f, cy + s * 0.45f);
                canvas.drawPath(p1, paint);

                canvas.drawLine(rx, cy + s * 0.85f, rx, cy - s * 0.85f, paint);
                Path p2 = new Path();
                p2.moveTo(rx - s * 0.35f, cy - s * 0.45f);
                p2.lineTo(rx, cy - s * 0.85f);
                p2.lineTo(rx + s * 0.35f, cy - s * 0.45f);
                canvas.drawPath(p2, paint);
            }
        }
    }
}
