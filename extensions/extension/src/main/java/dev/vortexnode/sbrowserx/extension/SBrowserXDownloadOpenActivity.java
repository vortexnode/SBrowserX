package dev.vortexnode.sbrowserx.extension;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import java.lang.reflect.Method;

/**
 * Transparent foreground trampoline Activity launched directly via PendingIntent.getActivity(...)
 * when tapping a completed download notification.
 *
 * Fixes Android 17 (SDK 37) Background Activity Launch / notification trampoline blocks where
 * Samsung Internet's stock PendingIntent.getBroadcast -> DownloadBroadcastReceiver -> startActivity
 * is silently dropped when SBrowserMainActivity is not in the foreground.
 */
public final class SBrowserXDownloadOpenActivity extends Activity {

    private static final String TAG = "SBrowserXDownloadOpen";
    private static final String ACTION_DOWNLOAD_NOTIFICATION_CLICKED =
            "android.intent.action.DOWNLOAD_NOTIFICATION_CLICKED";
    private static final String DOWNLOAD_BROADCAST_RECEIVER_CLASS =
            "com.sec.android.app.sbrowser.download.DownloadBroadcastReceiver";
    private static final String DOWNLOAD_FILE_UTILS_CLASS =
            "com.sec.android.app.sbrowser.download.DownloadFileUtils";
    private static final long FALLBACK_FINISH_DELAY_MS = 600L;

    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Runnable mFinishRunnable = this::finishSafely;
    private boolean mDispatched;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        overridePendingTransition(0, 0);
        if (getIntent() == null) {
            finishSafely();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mDispatched) {
            return;
        }
        mDispatched = true;
        Intent incoming = getIntent();
        if (incoming != null) {
            dispatchDownloadIntent(incoming);
        }
        mHandler.postDelayed(mFinishRunnable, FALLBACK_FINISH_DELAY_MS);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mDispatched) {
            finishSafely();
        }
    }

    @Override
    protected void onDestroy() {
        mHandler.removeCallbacks(mFinishRunnable);
        super.onDestroy();
    }

    private void dispatchDownloadIntent(Intent original) {
        Intent dispatch = new Intent(original);
        dispatch.setComponent(new ComponentName(
                getPackageName(),
                DOWNLOAD_BROADCAST_RECEIVER_CLASS));

        String action = dispatch.getAction();
        boolean isCompleted = dispatch.getBooleanExtra("IsCompleted", false);
        Log.i(TAG, "Dispatching download notification click: action=" + action
                + " completed=" + isCompleted);

        if (ACTION_DOWNLOAD_NOTIFICATION_CLICKED.equals(action) && isCompleted) {
            if (invokeOpenDownload(dispatch)) {
                return;
            }
        }
        invokeBroadcastReceiver(dispatch);
    }

    private boolean invokeOpenDownload(Intent intent) {
        try {
            Class<?> cls = Class.forName(DOWNLOAD_FILE_UTILS_CLASS);
            Method method = cls.getMethod("openDownload", Context.class, Intent.class);
            method.invoke(null, this, intent);
            return true;
        } catch (Throwable t) {
            Log.e(TAG, "DownloadFileUtils.openDownload failed, falling back to receiver", t);
            return false;
        }
    }

    private void invokeBroadcastReceiver(Intent intent) {
        try {
            Class<?> cls = Class.forName(DOWNLOAD_BROADCAST_RECEIVER_CLASS);
            Object receiver = cls.getDeclaredConstructor().newInstance();
            Method onReceive = cls.getMethod("onReceive", Context.class, Intent.class);
            onReceive.invoke(receiver, this, intent);
        } catch (Throwable t) {
            Log.e(TAG, "DownloadBroadcastReceiver.onReceive fallback failed", t);
        }
    }

    private void finishSafely() {
        mHandler.removeCallbacks(mFinishRunnable);
        if (!isFinishing()) {
            finish();
            overridePendingTransition(0, 0);
        }
    }
}
