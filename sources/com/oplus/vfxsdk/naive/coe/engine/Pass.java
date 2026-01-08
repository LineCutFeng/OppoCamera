package com.oplus.vfxsdk.naive.coe.engine;

import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class Pass extends NativeObject {

    /* renamed from: a  reason: collision with root package name */
    public final RenderStateInfo f16227a = new RenderStateInfo();
    public WeakReference<Material> b = null;

    public Pass(NativeEngine nativeEngine, String str, String str2, Boolean bool, int i) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, str, str2, bool.booleanValue(), i, null);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }

    private static native long nativeInit(long j, String str, String str2, boolean z, int i, RenderStateInfo renderStateInfo);

    private static native void nativeSetRenderState(long j, RenderStateInfo renderStateInfo);

    private static native void nativeSetRenderTexture(long j, long j2, long j3);

    public final void a(int i) {
        synchronized (this.mLock) {
            this.f16227a.setBlendDstFactorAlpha(i);
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderState(j, this.f16227a);
            }
        }
    }

    public final void b(int i) {
        synchronized (this.mLock) {
            this.f16227a.setBlendSrcFactorAlpha(i);
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderState(j, this.f16227a);
            }
        }
    }

    public final void c(boolean z) {
        synchronized (this.mLock) {
            this.f16227a.setBlendEnable(z);
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderState(j, this.f16227a);
            }
        }
    }

    public final void d(RenderTexture renderTexture) {
        synchronized (this.mLock) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeSetRenderTexture(this.mNativeHandle, renderTexture.mNativeHandle, this.mEngine.mNativeHandle);
            }
        }
    }

    public final void setBlendDstFactor(int i) {
        synchronized (this.mLock) {
            this.f16227a.setBlendDstFactor(i);
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderState(j, this.f16227a);
            }
        }
    }

    public final void setBlendSrcFactor(int i) {
        synchronized (this.mLock) {
            this.f16227a.setBlendSrcFactor(i);
            long j = this.mNativeHandle;
            if (j != 0) {
                nativeSetRenderState(j, this.f16227a);
            }
        }
    }

    @SafeVarargs
    public final <T> void setParameter(String str, T... tArr) {
        synchronized (this.mLock) {
            WeakReference<Material> weakReference = this.b;
            if (weakReference != null) {
                weakReference.get().f(str, tArr);
            }
        }
    }
}
