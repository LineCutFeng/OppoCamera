package com.oplus.tblplayer.utils.executor;

import com.oplus.tblplayer.utils.LogUtil;

/* loaded from: classes8.dex */
public abstract class SafeRunnable implements Runnable {
    private static final String TAG = "SafeRunnable";

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                safeRun();
            } catch (Exception e) {
                String str = TAG;
                LogUtil.e(str, "SafeRunnable catch exception:" + e.getMessage() + ", runnable:" + toString());
            }
        } finally {
            doLast();
        }
    }

    public abstract void safeRun();

    public void doLast() {
    }
}
