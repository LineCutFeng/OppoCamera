package com.oplus.vfxsdk.naive.coe.engine;

/* loaded from: classes4.dex */
public class Transform extends NativeObject {
    public Transform(NativeEngine nativeEngine) {
        if (nativeEngine != null && nativeEngine.CheckHandle()) {
            this.mNativeHandle = nativeInit(nativeEngine.mNativeHandle, null);
            this.mEngine = nativeEngine;
            nativeEngine.setNativeObjectLocked(this);
        }
    }

    private static native float[] nativeGetEuler(long j);

    private static native float[] nativeGetPosition(long j);

    private static native float[] nativeGetRotation(long j);

    private static native float[] nativeGetScale(long j);

    private static native long nativeInit(long j, float[] fArr);

    private static native void nativeSetEuler(long j, float f, float f2, float f3);

    private static native void nativeSetPosition(long j, float f, float f2, float f3);

    private static native void nativeSetRotation(long j, float f, float f2, float f3, float f4);

    private static native void nativeSetScale(long j, float f, float f2, float f3);

    public final void a(float f, float f2, float f3) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetEuler(j, f, f2, f3);
            }
        }
    }

    public final void b(float f, float f2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetPosition(j, f, f2, 0.0f);
            }
        }
    }

    public final void c(float f, float f2) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetScale(j, f, f2, 1.0f);
            }
        }
    }
}
