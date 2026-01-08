package com.oplus.tbluniformeditor.plugins.imagereplace.function;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.gl.OpenGlUtil;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.imagereplace.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.imagereplace.engine.ImageReplaceAlgoHelper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class ImageReplaceAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("ImageReplaceAlgoImpl");
    private final PluginContext mContext;
    private volatile boolean mHasInitialized = false;

    private ImageReplaceAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean checkArgSrcError(int i, int i2, int i3, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i3 != -1 && i3 != 0 && i3 != i && i3 != i2) {
            return false;
        }
        ImageReplaceAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 1203);
        return true;
    }

    private boolean executeImageReplace(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        boolean z;
        boolean checkIsInputSDR = ImageReplaceAlgoHelper.checkIsInputSDR(iPluginArgumentsAccessor);
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_GAIN, -1)).intValue();
        if (intValue != -1) {
            z = true;
        } else {
            z = false;
        }
        int inputSource = sourceInfo.getInputSource();
        int outputSource = sourceInfo.getOutputSource();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_PRIM, -1)).intValue();
        if (checkArgSrcError(inputSource, outputSource, intValue2, iPluginArgumentsAccessor)) {
            cj0.f(TAG, "[executeImageReplace] error, replace primary texture id is invalid", null);
            return false;
        }
        OpenGlUtil.d(intValue2, outputSource, sourceInfo.getOutputSourceWidth(), sourceInfo.getOutputSourceHeight());
        if (z && !checkIsInputSDR) {
            int outputGainId = sourceInfo.getOutputGainId();
            if (checkArgSrcError(outputGainId, intValue, iPluginArgumentsAccessor)) {
                cj0.f(TAG, "[executeImageReplace] error, replace gain texture id is invalid", null);
                return false;
            }
            OpenGlUtil.d(intValue, outputGainId, sourceInfo.getOutputGainWidth(), sourceInfo.getOutputGainHeight());
            HashMap hashMap = (HashMap) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_REPLACE_SOURCE_HDR_INFO, null);
            if (hashMap == null) {
                cj0.f(TAG, "[executeImageReplace] error, replace dynamic source hdr info is null", null);
                return false;
            }
            iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_OUTPUT_SOURCE_HDR_INFO, hashMap);
        }
        ImageReplaceAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[execute] image_replace_plugin");
        SourceInfo checkAndGetSourceFromPipeline = ImageReplaceAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null) {
            return false;
        }
        return executeImageReplace(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in image_replace_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] in image_replace_plugin fail: accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = ImageReplaceAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            ImageReplaceAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in image_replace_plugin");
        boolean argFromPipelineDuringGetOutputInfo = ImageReplaceAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return ImageReplaceAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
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
            if (iPluginArgumentsAccessor == null) {
                cj0.f(TAG, "[initialize] fail: accessor is null", null);
                return false;
            }
            this.mHasInitialized = true;
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onBindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        this.mHasInitialized = false;
    }

    private boolean checkArgSrcError(int i, int i2, @NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (i2 != -1 && i2 != 0 && i != -1 && i != 0 && i2 != i) {
            return false;
        }
        ImageReplaceAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 1203);
        return true;
    }
}
