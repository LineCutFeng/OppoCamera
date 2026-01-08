package com.meicam.effect.sdk;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class NvsEffectRenderCore {
    public static final int NV_EFFECT_CORE_ERROR_UNKNOWN = -1;
    public static final int NV_EFFECT_CORE_FLAGS_ALWAYS_CREATE_WITH_SHARE_CONTEXT = 32;
    public static final int NV_EFFECT_CORE_FLAGS_CREATE_GLCONTEXT_IF_NEED = 2;
    public static final int NV_EFFECT_CORE_FLAGS_IN_SINGLE_GLTHREAD = 1;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_16K = 16;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_4K = 4;
    public static final int NV_EFFECT_CORE_FLAGS_SUPPORT_8K = 8;
    public static final int NV_EFFECT_CORE_INVALID_TEXTURE = -2;
    public static final int NV_EFFECT_CORE_NO_ERROR = 0;
    public static final int NV_EFFECT_CORE_RENDER_FLAGS_SHOW_ANIMATED_STICKER_POSTER = 8;
    public static final int NV_EFFECT_CORE_RENDER_FLAGS_SHOW_CAPTION_POSTER = 4;
    public static final int NV_EFFECT_CORE_RENDER_Flags_ISFLIPHORIZONTAL = 2;
    public static final int NV_EFFECT_CORE_RENDER_Flags_ISUPSIDEDOWN = 1;
    public static final int NV_GPU_TEXTURE_FORMAT_RGB10A2 = 3;
    public static final int NV_GPU_TEXTURE_FORMAT_RGBA16F = 2;
    public static final int NV_GPU_TEXTURE_FORMAT_RGBA8 = 1;
    long m_internalObject = 0;

    /* loaded from: classes6.dex */
    public static class GPUTexture {
        public GPUTextureInfo textureInfo;
        public int texId = 0;
        public boolean isUpSideDown = false;
        public boolean needHorizontalFlip = false;
        public int texFormat = 1;
    }

    /* loaded from: classes6.dex */
    public static class GPUTextureInfo {
        public NvsRational imagePAR;
        public NvsRational proxyScale;
        public int textureWidth = 0;
        public int textureHeight = 0;
        public int centerPointX = 0;
        public int centerPointY = 0;
        public int colorPrimaries = 1;
        public int colorTransfer = 1;
    }

    private native int nativeCalcVariantSizeEffectOutputSize(long j, NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i, NvsVideoResolution nvsVideoResolution, GPUTextureInfo gPUTextureInfo, long j2, int i2);

    private native void nativeCleanUp(long j);

    private native void nativeClearCacheResources(long j);

    private native void nativeClearEffectResources(long j, NvsEffect nvsEffect);

    private native void nativeDestory(long j);

    private native ByteBuffer nativeDownloadFromTexture(long j, int i, NvsVideoResolution nvsVideoResolution, int i2, int i3, boolean z);

    private native boolean nativeInitialize(long j, int i);

    private native int nativeRenderEffect(long j, NvsEffect nvsEffect, int[] iArr, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j2, int i4);

    private native int nativeRenderEffectArray(long j, NvsEffect[] nvsEffectArr, GPUTexture gPUTexture, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i, GPUTexture gPUTexture2, long j2, int i2);

    private native ByteBuffer nativeRenderEffectWithBuffer(long j, NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, int i2, boolean z, long j2, int i3);

    private native int nativeRenderEffects(long j, NvsEffect[] nvsEffectArr, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j2, int i4);

    private native int nativeRenderVariantSizeEffect(long j, NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i, GPUTexture gPUTexture, long j2, int i2);

    private native int nativeRotateTexture(long j, int i, int i2, NvsVideoResolution nvsVideoResolution, int i3, NvsVideoResolution nvsVideoResolution2, int i4);

    private native int nativeUploadBitmaptoTexture(long j, Bitmap bitmap, int i, GPUTexture gPUTexture);

    private native int nativeUploadBufferToTexture(long j, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, GPUTexture gPUTexture);

    private native int nativeUploadtoTexture(long j, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i);

    public int calcVariantSizeEffectOutputSize(NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i, NvsVideoResolution nvsVideoResolution, GPUTextureInfo gPUTextureInfo, long j, int i2) {
        if (nvsEffect == null) {
            return -1;
        }
        if (gPUTextureInfo == null) {
            return -2;
        }
        return nativeCalcVariantSizeEffectOutputSize(this.m_internalObject, nvsEffect, gPUTextureArr, i, nvsVideoResolution, gPUTextureInfo, j, i2);
    }

    public void cleanUp() {
        nativeCleanUp(this.m_internalObject);
    }

    public void clearCacheResources() {
        nativeClearCacheResources(this.m_internalObject);
    }

    public void clearEffectResources(NvsEffect nvsEffect) {
        nativeClearEffectResources(this.m_internalObject, nvsEffect);
    }

    public ByteBuffer downloadFromTexture(int i, NvsVideoResolution nvsVideoResolution, int i2, int i3) {
        if (i <= 0 || nvsVideoResolution == null) {
            return null;
        }
        return nativeDownloadFromTexture(this.m_internalObject, i, nvsVideoResolution, i2, i3, false);
    }

    public void finalize() {
        release();
        super.finalize();
    }

    public boolean initialize() {
        return nativeInitialize(this.m_internalObject, 0);
    }

    public void release() {
        long j = this.m_internalObject;
        if (j != 0) {
            nativeDestory(j);
            this.m_internalObject = 0;
        }
    }

    public int renderEffect(NvsEffect nvsEffect, int i, NvsVideoResolution nvsVideoResolution, int i2, long j, int i3) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (i <= 0 || i2 <= 0) {
            return -2;
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, new int[]{i}, 1, null, null, 0, nvsVideoResolution, i2, j, i3);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
        if (nvsEffectArr == null) {
            return -1;
        }
        return nativeRenderEffects(this.m_internalObject, nvsEffectArr, i, byteBuffer, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
    }

    public int renderVariantSizeEffect(NvsEffect nvsEffect, GPUTexture[] gPUTextureArr, int i, GPUTexture gPUTexture, long j, int i2) {
        if (nvsEffect == null) {
            return -1;
        }
        if (gPUTexture == null) {
            return -2;
        }
        return nativeRenderVariantSizeEffect(this.m_internalObject, nvsEffect, gPUTextureArr, i, gPUTexture, j, i2);
    }

    public int rotateTexture(int i, int i2, NvsVideoResolution nvsVideoResolution, int i3, NvsVideoResolution nvsVideoResolution2, int i4) {
        return nativeRotateTexture(this.m_internalObject, i, i2, nvsVideoResolution, i3, nvsVideoResolution2, i4);
    }

    public void setInternalObject(long j) {
        this.m_internalObject = j;
    }

    public int uploadBitmapToTexture(Bitmap bitmap, int i, int i2) {
        if (bitmap == null || i2 <= 0) {
            return -1;
        }
        GPUTexture gPUTexture = new GPUTexture();
        GPUTextureInfo gPUTextureInfo = new GPUTextureInfo();
        gPUTextureInfo.textureWidth = bitmap.getWidth();
        gPUTextureInfo.textureHeight = bitmap.getHeight();
        gPUTextureInfo.proxyScale = new NvsRational(1, 1);
        gPUTextureInfo.imagePAR = new NvsRational(1, 1);
        gPUTextureInfo.centerPointX = 0;
        gPUTextureInfo.centerPointY = 0;
        if (i == 1 || i == 3) {
            gPUTextureInfo.textureWidth = bitmap.getHeight();
            gPUTextureInfo.textureHeight = bitmap.getWidth();
        }
        gPUTexture.texId = i2;
        gPUTexture.textureInfo = gPUTextureInfo;
        gPUTexture.isUpSideDown = false;
        gPUTexture.needHorizontalFlip = false;
        gPUTexture.texFormat = 1;
        return nativeUploadBitmaptoTexture(this.m_internalObject, bitmap, i, gPUTexture);
    }

    public int uploadBufferToTexture(ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, GPUTexture gPUTexture) {
        if (nvsVideoFrameInfo == null || byteBuffer == null || gPUTexture == null) {
            return -1;
        }
        return nativeUploadBufferToTexture(this.m_internalObject, byteBuffer, nvsVideoFrameInfo, gPUTexture);
    }

    public int uploadVideoFrameToTexture(byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i) {
        if (nvsVideoFrameInfo == null || bArr == null || i <= 0) {
            return -1;
        }
        return nativeUploadtoTexture(this.m_internalObject, bArr, nvsVideoFrameInfo, i);
    }

    public ByteBuffer downloadFromTexture(int i, NvsVideoResolution nvsVideoResolution, int i2, int i3, boolean z) {
        if (i <= 0 || nvsVideoResolution == null) {
            return null;
        }
        return nativeDownloadFromTexture(this.m_internalObject, i, nvsVideoResolution, i2, i3, z);
    }

    public boolean initialize(int i) {
        return nativeInitialize(this.m_internalObject, i);
    }

    public int renderEffect(NvsEffect nvsEffect, int i, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (i <= 0 || i3 <= 0) {
            return -2;
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, new int[]{i}, 1, byteBuffer, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
    }

    public int renderEffects(NvsEffect[] nvsEffectArr, GPUTexture gPUTexture, ByteBuffer byteBuffer, NvsVideoFrameInfo nvsVideoFrameInfo, int i, GPUTexture gPUTexture2, long j, int i2) {
        if (nvsEffectArr == null) {
            return -1;
        }
        return nativeRenderEffectArray(this.m_internalObject, nvsEffectArr, gPUTexture, byteBuffer, nvsVideoFrameInfo, i, gPUTexture2, j, i2);
    }

    public int uploadBitmapToTexture(Bitmap bitmap, int i, GPUTexture gPUTexture) {
        if (bitmap == null || gPUTexture == null) {
            return -1;
        }
        return nativeUploadBitmaptoTexture(this.m_internalObject, bitmap, i, gPUTexture);
    }

    public int renderEffect(NvsEffect nvsEffect, int i, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i2, NvsVideoResolution nvsVideoResolution, int i3, long j, int i4) {
        return renderEffect(nvsEffect, i, bArr != null ? ByteBuffer.wrap(bArr) : null, nvsVideoFrameInfo, i2, nvsVideoResolution, i3, j, i4);
    }

    public ByteBuffer renderEffects(NvsEffect[] nvsEffectArr, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, int i2, boolean z, long j, int i3) {
        if (nvsEffectArr == null || nvsVideoFrameInfo == null) {
            return null;
        }
        return nativeRenderEffectWithBuffer(this.m_internalObject, nvsEffectArr, bArr, nvsVideoFrameInfo, i, i2, z, j, i3);
    }

    public int renderEffect(NvsEffect nvsEffect, int[] iArr, int i, NvsVideoResolution nvsVideoResolution, int i2, long j, int i3) {
        if (nvsEffect == null || nvsVideoResolution == null) {
            return -1;
        }
        if (iArr == null || i2 <= 0) {
            return -2;
        }
        return nativeRenderEffect(this.m_internalObject, nvsEffect, iArr, i, null, null, 0, nvsVideoResolution, i2, j, i3);
    }

    public ByteBuffer renderEffect(NvsEffect nvsEffect, byte[] bArr, NvsVideoFrameInfo nvsVideoFrameInfo, int i, int i2, boolean z, long j, int i3) {
        if (nvsEffect == null || nvsVideoFrameInfo == null) {
            return null;
        }
        return nativeRenderEffectWithBuffer(this.m_internalObject, new NvsEffect[]{nvsEffect}, bArr, nvsVideoFrameInfo, i, i2, z, j, i3);
    }
}
