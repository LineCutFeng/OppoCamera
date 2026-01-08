package com.oplus.vfxsdk.naive.coe.engine;

/* loaded from: classes4.dex */
public class ParticleEmitter extends NativeObject {
    public ParticleEmitter(NativeEngine nativeEngine, String str) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, str);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }

    private static native long nativeInit(long j, String str);
}
