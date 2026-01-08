package com.oplus.vfxsdk.naive.coe.engine;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class PostProcessor extends NativeObject {
    public PostProcessor(NativeEngine nativeEngine) {
        new ConcurrentHashMap();
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }

    private static native void nativeAddEffect(long j, String str, Material material, long j2);

    private static native int nativeGetEffectCount(long j);

    private static native long nativeInit(long j);

    private static native void nativeSetBatchEnabled(long j, boolean z);

    private static native void nativeSetProperty(long j, int i, String str, Object[] objArr);

    private static native void nativeSetRenderSizeByForce(long j, int i, int i2);

    private static native void nativeSetStandalone(long j, boolean z);

    public final void a(String str, Material material) {
        synchronized (this.mLock) {
            if (CheckHandle()) {
                nativeAddEffect(this.mNativeHandle, str, material, this.mEngine.mNativeHandle);
            }
        }
    }

    public final void b(boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetBatchEnabled(j, z);
            }
        }
    }

    public final void c(boolean z) {
        synchronized (this.mLock) {
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetStandalone(j, z);
            }
        }
    }
}
