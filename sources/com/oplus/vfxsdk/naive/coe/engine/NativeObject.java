package com.oplus.vfxsdk.naive.coe.engine;

import android.util.Log;
import androidx.annotation.Keep;

@Keep
/* loaded from: classes4.dex */
public abstract class NativeObject {
    private static boolean libraryFound = false;
    protected NativeEngine mEngine;
    final Object mLock;
    protected long mNativeHandle;

    static {
        loadLibrary();
    }

    public NativeObject() {
        this.mNativeHandle = 0;
        this.mLock = new Object();
    }

    public static void loadLibrary() {
        if (!libraryFound) {
            try {
                System.loadLibrary("naiveEngine");
                libraryFound = true;
            } catch (Error e) {
                libraryFound = false;
                Log.d("VFX:COE_LOGGER", "System.loadLibrary Error: " + e);
            } catch (Exception e2) {
                libraryFound = false;
                Log.d("VFX:COE_LOGGER", "System.loadLibrary Exception: " + e2);
            }
        }
    }

    private static native void nativeRelease(long j, long j2, boolean z);

    private static native void nativeRetain(long j, long j2);

    public boolean CheckEngine() {
        NativeEngine nativeEngine = this.mEngine;
        if (nativeEngine == null || nativeEngine.mNativeHandle == 0) {
            return false;
        }
        return true;
    }

    public boolean CheckHandle() {
        boolean z;
        synchronized (this.mLock) {
            if (this.mNativeHandle == 0 || !CheckEngine()) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    public void finalize() {
        try {
            release();
        } finally {
            super.finalize();
        }
    }

    public long getNativeHandle() {
        return this.mNativeHandle;
    }

    public void release() {
        releaseWithCtx(false);
    }

    public void releaseWithCtx(boolean z) {
        synchronized (this.mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeRelease(this.mNativeHandle, this.mEngine.mNativeHandle, z);
                this.mNativeHandle = 0;
            }
        }
    }

    public void retain() {
        synchronized (this.mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeRetain(this.mNativeHandle, this.mEngine.mNativeHandle);
            }
        }
    }

    public void setNativeHandle(long j) {
        this.mNativeHandle = j;
    }

    public NativeObject(long j) {
        this.mLock = new Object();
        this.mNativeHandle = j;
    }

    public NativeObject(NativeObject nativeObject) {
        this.mNativeHandle = 0;
        this.mLock = new Object();
        nativeObject.retain();
        this.mNativeHandle = nativeObject.mNativeHandle;
        this.mEngine = nativeObject.mEngine;
    }
}
