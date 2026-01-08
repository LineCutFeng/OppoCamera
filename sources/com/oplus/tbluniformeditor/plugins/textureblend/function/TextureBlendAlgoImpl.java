package com.oplus.tbluniformeditor.plugins.textureblend.function;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.textureblend.constvalue.TextureBlendDetails;
import com.oplus.tbluniformeditor.plugins.textureblend.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.textureblend.engine.TextureBlendAlgoHelper;
import com.oplus.tbluniformeditor.plugins.textureblend.engine.TextureBlendEngine;

/* loaded from: classes3.dex */
public class TextureBlendAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("TextureBlendAlgoImpl");
    private final PluginContext mContext;
    private volatile boolean mHasInitialized;
    private TextureBlendEngine mTextureBlendEngine;

    private TextureBlendAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private int blendTexture(TextureBlendDetails textureBlendDetails) {
        return this.mTextureBlendEngine.doTextureBlend(textureBlendDetails);
    }

    private boolean executeTextureBlend(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        boolean z;
        boolean z2;
        int inputSource = sourceInfo.getInputSource();
        int inputGainId = sourceInfo.getInputGainId();
        int outputSource = sourceInfo.getOutputSource();
        int inputSourceWidth = sourceInfo.getInputSourceWidth();
        int inputSourceHeight = sourceInfo.getInputSourceHeight();
        int outputGainWidth = sourceInfo.getOutputGainWidth();
        int outputGainHeight = sourceInfo.getOutputGainHeight();
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_OVERLAY, -1)).intValue();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_OVERLAY_GAIN, -1)).intValue();
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_PRE_MULTIPLY, Boolean.TRUE)).booleanValue();
        float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_MIX_RATIO, Float.valueOf(1.0f))).floatValue();
        if (intValue == -1 || intValue == 0 || intValue == inputSource || intValue == outputSource) {
            cj0.f(TAG, "[executeTextureBlend] error, input argument is invalid", null);
            TextureBlendAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 603);
            return false;
        }
        int[] iArr = (int[]) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_INPUT_SOURCE_MAP_FORMAT, null);
        TextureBlendDetails textureBlendDetails = new TextureBlendDetails(inputSource, intValue, inputSourceWidth, inputSourceHeight);
        textureBlendDetails.setMixRatio(floatValue);
        textureBlendDetails.setPreMultiply(booleanValue);
        if (iArr[0] == 1) {
            z = true;
        } else {
            z = false;
        }
        textureBlendDetails.setSourceSingleChannel(z);
        int blendTexture = blendTexture(textureBlendDetails);
        if (inputGainId == -1 || inputGainId == 0 || intValue2 == -1 || intValue2 == 0) {
            cj0.m(TAG, "[executeTextureBlend] error, inputGain or overlayGain is invalid", null);
            TextureBlendAlgoHelper.setResultInfo(iPluginArgumentsAccessor, blendTexture);
            if (blendTexture == 0) {
                return true;
            }
            return false;
        }
        this.mTextureBlendEngine.loadFBO(sourceInfo.getOutputGainId(), outputGainWidth, outputGainHeight);
        TextureBlendDetails textureBlendDetails2 = new TextureBlendDetails(inputGainId, intValue2, outputGainWidth, outputGainHeight);
        textureBlendDetails2.setMixRatio(floatValue);
        textureBlendDetails2.setPreMultiply(booleanValue);
        if (iArr[1] == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        textureBlendDetails2.setSourceSingleChannel(z2);
        int blendTexture2 = blendTexture(textureBlendDetails2);
        if (blendTexture != blendTexture2) {
            cj0.f(TAG, cfi.a("[executeTextureBlend] error, blendTextureCode:", blendTexture, "; blendGainCode:", blendTexture2), null);
        }
        TextureBlendAlgoHelper.setResultInfo(iPluginArgumentsAccessor, blendTexture);
        if (blendTexture == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[execute] texture_blend_plugin");
        SourceInfo checkAndGetSourceFromPipeline = TextureBlendAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null) {
            return false;
        }
        this.mTextureBlendEngine.loadFBO(checkAndGetSourceFromPipeline.getOutputSource(), checkAndGetSourceFromPipeline.getOutputSourceWidth(), checkAndGetSourceFromPipeline.getOutputSourceHeight());
        return executeTextureBlend(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in texture_blend_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] in texture_blend_plugin fail: accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = TextureBlendAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            TextureBlendAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in texture_blend_plugin");
        boolean argFromPipelineDuringGetOutputInfo = TextureBlendAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return TextureBlendAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (!this.mHasInitialized) {
            TextureBlendEngine textureBlendEngine = new TextureBlendEngine(this.mContext.getContext());
            this.mTextureBlendEngine = textureBlendEngine;
            textureBlendEngine.ifNeedInit();
            this.mHasInitialized = this.mTextureBlendEngine.isInitialized();
        }
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "onBindGL");
        return this.mTextureBlendEngine.initializeOnGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return this.mTextureBlendEngine.releaseOnGL();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        this.mTextureBlendEngine.release();
    }
}
