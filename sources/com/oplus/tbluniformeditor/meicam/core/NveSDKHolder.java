package com.oplus.tbluniformeditor.meicam.core;

import android.content.Context;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.effect.sdk.NvsEffectRenderCore;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.themehelper.NvsEffectSdkManager;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.data.NveRenderOutput;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public class NveSDKHolder {
    private static final int DEFAULT_FLAG = 0;
    private static final int DEFAULT_PHYSICAL_ORIENTATION = 0;
    private static final long DEFAULT_RENDER_TIME = 0;
    private static final String TAG = e93.c("NveSDKHolder");
    private NvsEffectSdkManager.NvsEffectSdk mEffectSdk;
    private boolean mHadInitManager = false;

    private synchronized void reset() {
        this.mHadInitManager = false;
        this.mEffectSdk = null;
    }

    public NvsEffectSdkManager.NvsEffectSdk getEffectSdk() {
        return this.mEffectSdk;
    }

    public void init(Context context, String str, int i) {
        this.mEffectSdk = NvsEffectSdkManager.obtainSdk(context, str, i, 8);
        this.mHadInitManager = true;
    }

    public void release() {
        NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk = this.mEffectSdk;
        if (nvsEffectSdk != null) {
            nvsEffectSdk.close();
        }
        reset();
    }

    public int renderEffect(NvsEffect nvsEffect, int i, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, NvsVideoResolution nvsVideoResolution, int i2) {
        NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk = this.mEffectSdk;
        if (nvsEffectSdk == null || !this.mHadInitManager) {
            return -1;
        }
        return nvsEffectSdk.renderEffect(nvsEffect, i, bArr, nvsVideoFrameInfo, 0, nvsVideoResolution, i2, 0, 0);
    }

    public ByteBuffer renderEffects(NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, boolean z) {
        NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk = this.mEffectSdk;
        if (nvsEffectSdk == null || !this.mHadInitManager) {
            return null;
        }
        return nvsEffectSdk.renderEffects(nvsEffectArr, bArr, nvsVideoFrameInfo, 0, i, z, 0, 0);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, NvsVideoResolution nvsVideoResolution, int i2) {
        NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk = this.mEffectSdk;
        if (nvsEffectSdk == null || !this.mHadInitManager) {
            return -1;
        }
        return nvsEffectSdk.renderEffects(nvsEffectArr, i, byteBuffer, nvsVideoFrameInfo, 0, nvsVideoResolution, i2, 0, 0);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, int i, NvsVideoFrameInfo nvsVideoFrameInfo, NvsVideoResolution nvsVideoResolution, int i2, long j) {
        NvsEffectSdkManager.NvsEffectSdk nvsEffectSdk = this.mEffectSdk;
        if (nvsEffectSdk == null || !this.mHadInitManager) {
            return -1;
        }
        return nvsEffectSdk.renderEffects(nvsEffectArr, i, null, nvsVideoFrameInfo, 0, nvsVideoResolution, i2, j, 0);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, NveRenderInput nveRenderInput, NvsVideoFrameInfo nvsVideoFrameInfo, NvsVideoResolution nvsVideoResolution, NveRenderOutput nveRenderOutput, long j) {
        if (this.mEffectSdk == null || !this.mHadInitManager) {
            return -1;
        }
        NvsEffectRenderCore.GPUTextureInfo gPUTextureInfo = new NvsEffectRenderCore.GPUTextureInfo();
        gPUTextureInfo.textureWidth = nveRenderInput.getSize().getWidth();
        gPUTextureInfo.textureHeight = nveRenderInput.getSize().getHeight();
        gPUTextureInfo.imagePAR = new NvsRational(1, 1);
        gPUTextureInfo.proxyScale = new NvsRational(1, 1);
        NvsEffectRenderCore.GPUTexture gPUTexture = new NvsEffectRenderCore.GPUTexture();
        gPUTexture.texId = nveRenderInput.getTextureId();
        gPUTexture.textureInfo = gPUTextureInfo;
        gPUTexture.texFormat = nveRenderInput.getPixelFormat();
        NvsEffectRenderCore.GPUTexture gPUTexture2 = new NvsEffectRenderCore.GPUTexture();
        gPUTexture2.texId = nveRenderOutput.getTextureId();
        gPUTexture2.textureInfo = gPUTextureInfo;
        gPUTexture2.texFormat = nveRenderInput.getPixelFormat();
        return this.mEffectSdk.renderEffects(nvsEffectArr, gPUTexture, (ByteBuffer) null, nvsVideoFrameInfo, 0, gPUTexture2, j, 0);
    }
}
