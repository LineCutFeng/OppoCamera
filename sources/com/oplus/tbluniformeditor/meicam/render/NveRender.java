package com.oplus.tbluniformeditor.meicam.render;

import androidx.annotation.NonNull;
import com.meicam.effect.sdk.NvsEffect;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoFrameInfo;
import com.meicam.sdk.NvsVideoResolution;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.core.NveSDKHolder;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.data.NveRenderOutput;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import com.oplus.tbluniformeditor.meicam.utils.EGLUtil;
import com.oplus.tbluniformeditor.meicam.utils.NveEffectUtil;
import com.oplus.tbluniformeditor.meicam.utils.TextureUtil;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class NveRender {
    private static final int DEFAULT_DEN = 1;
    private static final int DEFAULT_NUM = 1;
    private static final int DEFAULT_ROTATION = 180;
    private static final String TAG = e93.c("NveRender");
    private List<NveFx> mClearCacheEffectList;
    private int mLastRenderMode;
    private List<NveFx> mReleaseEffectList;
    private NveRenderOutput mRenderOutput;
    private NveSDKHolder mSdk;
    private NvsVideoFrameInfo mVideoFrameInfo = new NvsVideoFrameInfo();
    private NvsVideoResolution mVideoResolution;

    public NveRender(@NonNull NveSDKHolder nveSDKHolder) {
        this.mSdk = nveSDKHolder;
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        this.mVideoResolution = nvsVideoResolution;
        nvsVideoResolution.imagePAR = new NvsRational(1, 1);
    }

    private void doTextureToTexture(NveRenderInput nveRenderInput, NveRenderOutput nveRenderOutput, List<NveFx> list, long j) {
        boolean isMirror = nveRenderInput.isMirror();
        NveSize size = nveRenderInput.getSize();
        if (nveRenderInput.getTextureType() == 1) {
            nveRenderInput.setTextureId(TextureUtil.convertOesToTexture2D(nveRenderInput.getTextureId(), size.getWidth(), size.getHeight(), nveRenderInput.getOrientation(), isMirror));
        }
        if (nveRenderOutput.getTextureId() <= 0) {
            cj0.f(TAG, "[doTextureToTexture] fail: invalid texture id", null);
        }
        if (!list.isEmpty()) {
            int renderEffects = this.mSdk.renderEffects(NveEffectUtil.getEffectArrays(list), nveRenderInput, this.mVideoFrameInfo, this.mVideoResolution, nveRenderOutput, j);
            if (renderEffects != 0) {
                String str = TAG;
                cj0.f(str, "[doTextureToTexture] fail: " + renderEffects, null);
            }
            nveRenderOutput.setOutputCode(renderEffects);
            return;
        }
        OpenGlUtil.d(nveRenderInput.getTextureId(), nveRenderOutput.getTextureId(), size.getWidth(), size.getHeight());
        nveRenderOutput.setTextureId(nveRenderInput.getTextureId());
        nveRenderOutput.setOutputCode(0);
    }

    private NveRenderOutput getRenderOutput(int i) {
        NveRenderOutput nveRenderOutput;
        if (i == this.mLastRenderMode && (nveRenderOutput = this.mRenderOutput) != null) {
            return nveRenderOutput;
        }
        if (i == 0) {
            this.mRenderOutput = new NveRenderOutput();
        } else {
            this.mRenderOutput = new NveRenderOutput();
        }
        NveRenderOutput nveRenderOutput2 = this.mRenderOutput;
        if (nveRenderOutput2 != null) {
            nveRenderOutput2.setSize(new NveSize());
        }
        this.mLastRenderMode = i;
        return this.mRenderOutput;
    }

    public void addToClearCacheEffectList(List<NveFx> list) {
        if (this.mClearCacheEffectList == null) {
            this.mClearCacheEffectList = new ArrayList();
        }
        this.mClearCacheEffectList.addAll(list);
    }

    public void addToReleaseEffectList(List<NveFx> list) {
        if (this.mReleaseEffectList == null) {
            this.mReleaseEffectList = new ArrayList();
        }
        this.mReleaseEffectList.addAll(list);
    }

    public NveSDKHolder getSdkHolder() {
        return this.mSdk;
    }

    public void release() {
        TextureUtil.releaseResource();
        releaseEffectResource(this.mReleaseEffectList);
        NveSDKHolder nveSDKHolder = this.mSdk;
        if (nveSDKHolder != null) {
            nveSDKHolder.release();
        }
    }

    public void releaseEffectResource(List<NveFx> list) {
        if (list != null && list.size() > 0) {
            if (this.mSdk != null) {
                for (NveFx nveFx : list) {
                    NvsEffect nvsEffect = NveEffectUtil.getNvsEffect(nveFx);
                    this.mSdk.getEffectSdk().releaseEffect(nvsEffect);
                    if (nvsEffect != null) {
                        nvsEffect.release();
                        nveFx.setEffect(null);
                    }
                }
            }
            list.clear();
        }
    }

    public NveRenderOutput renderEffects(NveRenderInput nveRenderInput, List<NveFx> list, List<NveFx> list2, int i, long j) {
        if (this.mSdk == null) {
            return null;
        }
        NveSize size = nveRenderInput.getSize();
        int renderMode = nveRenderInput.getRenderMode();
        NveRenderOutput renderOutput = getRenderOutput(renderMode);
        boolean isMirror = nveRenderInput.isMirror();
        int rotation = nveRenderInput.getRotation();
        if (rotation % 180 != 0) {
            int width = size.getWidth();
            size.setWidth(size.getHeight());
            size.setHeight(width);
        }
        this.mVideoResolution.imageWidth = size.getWidth();
        this.mVideoResolution.imageHeight = size.getHeight();
        this.mVideoFrameInfo.frameWidth = size.getWidth();
        this.mVideoFrameInfo.frameHeight = size.getHeight();
        NvsVideoFrameInfo nvsVideoFrameInfo = this.mVideoFrameInfo;
        nvsVideoFrameInfo.displayRotation = rotation;
        nvsVideoFrameInfo.flipHorizontally = isMirror;
        nvsVideoFrameInfo.isRec601 = true;
        nvsVideoFrameInfo.isFullRangeYuv = true;
        nvsVideoFrameInfo.pixelFormat = nveRenderInput.getPixelFormat();
        NveSize size2 = renderOutput.getSize();
        if (size2 == null) {
            size2 = new NveSize();
            renderOutput.setSize(size2);
        }
        renderOutput.setTextureId(i);
        size2.setWidth(size.getWidth());
        size2.setHeight(size.getHeight());
        int[] iArr = new int[1];
        EGLUtil.bindFboBuffer(iArr);
        releaseEffectResource(this.mReleaseEffectList);
        if (list != null) {
            releaseEffectResource(list);
        }
        if (renderMode == 0) {
            doTextureToTexture(nveRenderInput, renderOutput, list2, j);
        }
        EGLUtil.restoreFboBuffer(iArr);
        return renderOutput;
    }

    public void setSdkHolder(NveSDKHolder nveSDKHolder) {
        this.mSdk = nveSDKHolder;
    }

    public void addToClearCacheEffectList(NveFx nveFx) {
        if (NveEffectUtil.getNvsEffect(nveFx) != null) {
            if (this.mClearCacheEffectList == null) {
                this.mClearCacheEffectList = new ArrayList();
            }
            this.mClearCacheEffectList.add(nveFx);
        }
    }

    public void addToReleaseEffectList(NveFx nveFx) {
        if (NveEffectUtil.getNvsEffect(nveFx) != null) {
            if (this.mReleaseEffectList == null) {
                this.mReleaseEffectList = new ArrayList();
            }
            this.mReleaseEffectList.add(nveFx);
        }
    }

    public void releaseEffectResource() {
        releaseEffectResource(this.mReleaseEffectList);
    }
}
