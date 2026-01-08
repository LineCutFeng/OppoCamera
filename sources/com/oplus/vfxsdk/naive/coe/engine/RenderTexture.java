package com.oplus.vfxsdk.naive.coe.engine;

import com.oplus.vfxsdk.naive.coe.engine.TexCreateInfo;

/* loaded from: classes4.dex */
public class RenderTexture extends Texture {
    public RenderTexture() {
    }

    private static native long nativeInit(long j, TexCreateInfo[] texCreateInfoArr);

    @Override // com.oplus.vfxsdk.naive.coe.engine.Texture, com.oplus.vfxsdk.naive.coe.engine.NativeObject
    public final void release() {
        releaseWithCtx(true);
    }

    public RenderTexture(NativeEngine nativeEngine, int i, int i2) {
        if (nativeEngine != null) {
            synchronized (nativeEngine.mLock) {
                this.mEngine = nativeEngine;
                if (nativeEngine.CheckHandle()) {
                    TexCreateInfo texCreateInfo = new TexCreateInfo();
                    TexCreateInfo[] texCreateInfoArr = {texCreateInfo};
                    texCreateInfo.setWidth(i);
                    texCreateInfoArr[0].setHeight(i2);
                    texCreateInfoArr[0].setFilterMode(TexCreateInfo.FilterMode.LINEAR);
                    texCreateInfoArr[0].setWrapMode(TexCreateInfo.WrapMode.CLAMP);
                    this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle, texCreateInfoArr);
                }
                this.mEngine.setNativeObjectLocked(this);
            }
        }
    }
}
