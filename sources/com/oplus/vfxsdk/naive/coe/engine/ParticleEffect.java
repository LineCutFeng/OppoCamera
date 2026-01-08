package com.oplus.vfxsdk.naive.coe.engine;

/* loaded from: classes4.dex */
public class ParticleEffect extends NativeObject {
    public ParticleEffect(NativeEngine nativeEngine, String str) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckEngine()) {
                    this.mNativeHandle = nativeInitEffect(this.mEngine.mNativeHandle, str);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }

    private static native long nativeInitEffect(long j, String str);
}
