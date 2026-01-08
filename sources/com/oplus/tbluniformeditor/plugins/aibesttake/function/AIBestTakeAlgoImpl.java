package com.oplus.tbluniformeditor.plugins.aibesttake.function;

import android.graphics.Bitmap;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.u61;
import com.oplus.tbluniformeditor.plugins.aibesttake.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.FaceDataConvertKt;
import com.oplus.tbluniformeditor.plugins.aibesttake.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.aibesttake.engine.AIBestTakeAlgoHelper;
import com.oplus.tbluniformeditor.plugins.aibesttake.engine.AIBestTakeEngine;
import com.oplus.tbluniformeditor.plugins.aibesttake.engine.AlgoClientWrapper;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public class AIBestTakeAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("AIBestTakeAlgoImpl");
    private AIBestTakeEngine mAIBestTakeEngine;
    private AlgoClientWrapper mAlgoClientWrapper;
    private final PluginContext mContext;
    private volatile boolean mHasInitialized;
    private volatile boolean mIsCommandCancelled = false;

    private AIBestTakeAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean executeOptimize(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        List list = (List) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_BEST_TAKE_OPTIMIZE_INPUTS, new ArrayList());
        List<Bitmap> list2 = (List) iPluginArgumentsAccessor.getArg(Const.KEY_BEST_TAKE_OPTIMIZE_INPUT_SRC_BITMAPS, new ArrayList());
        List<Bitmap> list3 = (List) iPluginArgumentsAccessor.getArg(Const.KEY_BEST_TAKE_OPTIMIZE_INPUT_DST_BITMAPS, new ArrayList());
        if (list.isEmpty() || list2.isEmpty() || list3.isEmpty()) {
            cj0.f(TAG, "[executeOptimize] error, input argument is invalid", null);
            AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 603);
            return false;
        }
        Map<String, Object> bestTake = this.mAlgoClientWrapper.bestTake(FaceDataConvertKt.asAIFaceGroupInfoMirrors(list), list2, list3);
        if (this.mIsCommandCancelled) {
            this.mIsCommandCancelled = false;
            cj0.f(TAG, "[executeOptimize] cancelled", null);
            return false;
        }
        iPluginArgumentsAccessor.setImmediateArg(Const.PARAM_KEY_BEST_TAKE_OPTIMIZE_OUTPUTS, bestTake);
        AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    private boolean executeReplacingFaces(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        this.mAIBestTakeEngine.loadFBO(sourceInfo.getOutputTextureId(), sourceInfo.getOutputSourceWidth(), sourceInfo.getOutputSourceHeight());
        int inputTextureId = sourceInfo.getInputTextureId();
        int inputSourceWidth = sourceInfo.getInputSourceWidth();
        int inputSourceHeight = sourceInfo.getInputSourceHeight();
        int intValue = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_ORIGIN_IMAGE_WIDTH, Integer.valueOf(inputSourceWidth))).intValue();
        int intValue2 = ((Integer) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_ORIGIN_IMAGE_HEIGHT, Integer.valueOf(inputSourceHeight))).intValue();
        String str = TAG;
        StringBuilder a2 = bl2.a("[executeReplacingFaces]  inputSource: ", inputTextureId, ", sourceWidth: ", inputSourceWidth, ", sourceHeight: ");
        u61.b(a2, inputSourceHeight, ", orgWidth: ", intValue, ", orgHeight: ");
        a2.append(intValue2);
        cj0.c(str, a2.toString());
        List<Pair<Bitmap, float[]>> list = (List) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_BEST_TAKE_FACES, new ArrayList());
        if (list.isEmpty()) {
            cj0.f(str, "[executeReplaceFace] error, input argument is invalid", null);
            AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 603);
            return false;
        }
        int doReplaceFace = this.mAIBestTakeEngine.doReplaceFace(inputTextureId, list, inputSourceWidth, inputSourceHeight, intValue, intValue2);
        AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, doReplaceFace);
        if (doReplaceFace == 0) {
            return true;
        }
        return false;
    }

    private boolean executeVerify(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Map map = (Map) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_BEST_TAKE_VERIFY_INPUTS, new HashMap());
        if (map.isEmpty()) {
            cj0.f(TAG, "[executeVerify] error, input argument is invalid", null);
            AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 603);
            return false;
        }
        Map<String, List<String>> batchVerify = this.mAlgoClientWrapper.batchVerify(FaceDataConvertKt.asAIFaceInfoMaps(map));
        if (this.mIsCommandCancelled) {
            this.mIsCommandCancelled = false;
            cj0.f(TAG, "[executeVerify] cancelled", null);
            return false;
        }
        String str = TAG;
        cj0.f(str, "[executeVerify] verify result  = " + batchVerify, null);
        iPluginArgumentsAccessor.setImmediateArg(Const.PARAM_KEY_BEST_TAKE_VERIFY_OUTPUTS, batchVerify);
        AIBestTakeAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        String str2 = TAG;
        cj0.c(str2, "[cancel] cancel command is : " + str);
        this.mIsCommandCancelled = true;
        str.getClass();
        if (!str.equals(Const.CMD_BEST_TAKE_OPTIMIZE) && !str.equals(Const.CMD_BEST_TAKE_VERIFY)) {
            return false;
        }
        this.mAlgoClientWrapper.cancel();
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        SourceInfo checkAndGetSourceFromPipeline = AIBestTakeAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null) {
            cj0.m(TAG, "[execute] Error!!! sourceInfo is null.", null);
            return false;
        }
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        cj0.c(TAG, "[execute] ai_best_take_plugin command : " + str);
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1152059489:
                if (str.equals(Const.CMD_BEST_TAKE_OPTIMIZE)) {
                    c = 0;
                    break;
                }
                break;
            case 782790066:
                if (str.equals(Const.CMD_BEST_TAKE_REPLACE)) {
                    c = 1;
                    break;
                }
                break;
            case 2079487419:
                if (str.equals(Const.CMD_BEST_TAKE_VERIFY)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return executeOptimize(iPluginArgumentsAccessor);
            case 1:
                return executeReplacingFaces(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
            case 2:
                return executeVerify(iPluginArgumentsAccessor);
            default:
                return false;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in ai_best_take_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] in ai_best_take_plugin fail: accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = AIBestTakeAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            AIBestTakeAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in ai_best_take_plugin");
        boolean argFromPipelineDuringGetOutputInfo = AIBestTakeAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return AIBestTakeAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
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
            this.mAIBestTakeEngine = new AIBestTakeEngine(this.mContext.getContext());
            this.mAlgoClientWrapper = new AlgoClientWrapper(this.mContext.getContext());
            this.mAIBestTakeEngine.ifNeedInit();
            this.mHasInitialized = this.mAIBestTakeEngine.isInitialized();
        }
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onBindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "onBindGL");
        return this.mAIBestTakeEngine.initializeOnGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "onUnbindGL");
        return this.mAIBestTakeEngine.releaseOnGL();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        this.mAIBestTakeEngine.release();
    }
}
