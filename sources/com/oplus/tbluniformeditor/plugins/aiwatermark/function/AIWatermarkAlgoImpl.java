package com.oplus.tbluniformeditor.plugins.aiwatermark.function;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.aiunit.vision.onb;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.aiwatermark.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.aiwatermark.engine.AIWatermarkAlgoHelper;
import com.oplus.tbluniformeditor.plugins.aiwatermark.engine.AIWatermarkEngine;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class AIWatermarkAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("AIWatermarkAlgoImpl");
    private AIWatermarkEngine mAIWatermarkEngine;
    private final PluginContext mContext;
    private volatile boolean mHasInitialized = false;

    public AIWatermarkAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
        this.mAIWatermarkEngine = new AIWatermarkEngine(pluginContext.getContext());
    }

    private boolean copyBitmapByBuffer(Bitmap bitmap, Bitmap bitmap2) {
        int i;
        if (BitmapUtil.b(bitmap) || BitmapUtil.b(bitmap2)) {
            cj0.f(TAG, "[copyBitmapByBuffer] fail, src or dst bitmap is invalid.", null);
            return false;
        } else if (bitmap.getConfig() != bitmap2.getConfig()) {
            cj0.f(TAG, "[copyBitmapByBuffer] fail, src and dst bitmap config different", null);
            return false;
        } else {
            if (bitmap2.getConfig() == Bitmap.Config.ALPHA_8) {
                i = 1;
            } else {
                i = 4;
            }
            try {
                ByteBuffer allocate = ByteBuffer.allocate(bitmap2.getWidth() * bitmap2.getHeight() * i);
                bitmap.copyPixelsToBuffer(allocate);
                allocate.position(0);
                bitmap2.copyPixelsFromBuffer(allocate);
                allocate.clear();
                return true;
            } catch (Exception | OutOfMemoryError e) {
                cj0.f(TAG, "[copyBitmapByBuffer] fail: " + e.getMessage(), null);
                return false;
            }
        }
    }

    private boolean executeWatermarkGenerate(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        String str = (String) iPluginArgumentsAccessor.getArg(Constant.PARAM_KEY_WATERMARK_CONTENT_TEXT, "");
        if (iyl.a(str)) {
            cj0.f(TAG, "[executeWatermarkGenerate] error, contentText is invalid", null);
            setExecuteResultInfo(iPluginArgumentsAccessor, 903);
            return false;
        }
        setExecuteResultInfo(iPluginArgumentsAccessor, generateWatermark(iPluginArgumentsAccessor, sourceInfo, str));
        return true;
    }

    private int generateWatermark(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo, String str) {
        Bitmap generateWatermarkBitmap = this.mAIWatermarkEngine.generateWatermarkBitmap(sourceInfo.getInputBitmap(), str);
        if (generateWatermarkBitmap != null) {
            return 1 ^ copyBitmapByBuffer(generateWatermarkBitmap, sourceInfo.getOutputBitmap());
        }
        copyBitmapByBuffer(sourceInfo.getInputBitmap(), sourceInfo.getOutputBitmap());
        return 1;
    }

    public static String getExecuteMessage(int i) {
        if (i == -1) {
            return "";
        }
        if (i == 0) {
            return Constant.MSG_SUCCESS;
        }
        if (i == 1) {
            return Constant.MSG_FAIL;
        }
        if (i != 903) {
            return onb.a("Excepted error (code: ", i, ")");
        }
        return "invalid argument";
    }

    public static void setExecuteResultInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, int i) {
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_CODE, Integer.valueOf(i));
        String executeMessage = getExecuteMessage(i);
        iPluginArgumentsAccessor.setTemporaryArg(Constants.GLOBAL_KEY_RESULT_MSG, executeMessage);
        if (i != 0) {
            String str = TAG;
            cj0.f(str, i + EventType.EventAssociationExtra.JOINT + executeMessage, null);
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[execute] ai_watermark_plugin");
        SourceInfo checkAndGetSourceFromPipeline = AIWatermarkAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null || checkAndGetSourceFromPipeline.getInputBitmap() == null || checkAndGetSourceFromPipeline.getOutputBitmap() == null) {
            return false;
        }
        return executeWatermarkGenerate(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in ai_watermark_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] fail, accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = AIWatermarkAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            AIWatermarkAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in ai_watermark_plugin");
        boolean argFromPipelineDuringGetOutputInfo = AIWatermarkAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return AIWatermarkAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[initialize] ai_watermark_plugin");
        if (!this.mHasInitialized) {
            this.mAIWatermarkEngine.ifNeedInit();
            this.mHasInitialized = this.mAIWatermarkEngine.isInitialized();
        }
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        AIWatermarkEngine aIWatermarkEngine = this.mAIWatermarkEngine;
        if (aIWatermarkEngine != null) {
            aIWatermarkEngine.release();
            this.mAIWatermarkEngine = null;
        }
    }
}
