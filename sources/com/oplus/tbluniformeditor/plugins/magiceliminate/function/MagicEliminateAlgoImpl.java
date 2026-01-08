package com.oplus.tbluniformeditor.plugins.magiceliminate.function;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.magiceliminate.constvalue.Const;
import com.oplus.tbluniformeditor.plugins.magiceliminate.data.SourceInfo;
import com.oplus.tbluniformeditor.plugins.magiceliminate.engine.EliminateAlgoHelper;
import com.oplus.tbluniformeditor.plugins.magiceliminate.engine.MagicEliminateEngine;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.List;

/* loaded from: classes3.dex */
public class MagicEliminateAlgoImpl implements IPluginFuncDelegate {
    private static final float MINIMUM_STROKE_WIDTH = 1.0f;
    private static final String TAG = e93.d("MagicEliminateAlgoImpl");
    private final PluginContext mContext;
    private volatile boolean mHasInitialized = false;
    private MagicEliminateEngine mMagicEliminateEngine;

    private MagicEliminateAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private int completePhoto(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo, List<PointF> list, float f) {
        int doEliminate = this.mMagicEliminateEngine.doEliminate(sourceInfo.getInputBitmap(), list, f);
        if (doEliminate == 0) {
            new Canvas(sourceInfo.getOutputBitmap()).drawBitmap(sourceInfo.getInputBitmap(), 0.0f, 0.0f, (Paint) null);
        }
        return doEliminate;
    }

    private boolean executeComplete(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, SourceInfo sourceInfo) {
        List<PointF> list = (List) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_MAGIC_ELIMINATE_POINT, null);
        float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_MAGIC_ELIMINATE_STROKE_WIDTH, Float.valueOf(0.0f))).floatValue();
        if (list == null || list.isEmpty()) {
            cj0.f(TAG, "[executeComplete] error, eliminate points is invalid", null);
            EliminateAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 703);
            return false;
        } else if (floatValue < 1.0f) {
            cj0.f(TAG, "[executeComplete] error, stroke width is invalid", null);
            EliminateAlgoHelper.setResultInfo(iPluginArgumentsAccessor, 703);
            return false;
        } else {
            int completePhoto = completePhoto(iPluginArgumentsAccessor, sourceInfo, list, floatValue);
            EliminateAlgoHelper.setResultInfo(iPluginArgumentsAccessor, completePhoto);
            if (completePhoto == 0) {
                return true;
            }
            return false;
        }
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    private boolean loadLibrary(String str) {
        try {
            System.load(str);
            String str2 = TAG;
            cj0.c(str2, "[loadLibrary] successfully loaded the native library from: " + str);
            return true;
        } catch (UnsatisfiedLinkError e) {
            cj0.f(TAG, e.getMessage(), null);
            return false;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[execute] magic_eliminate_plugin");
        SourceInfo checkAndGetSourceFromPipeline = EliminateAlgoHelper.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor);
        if (checkAndGetSourceFromPipeline == null || checkAndGetSourceFromPipeline.getInputBitmap() == null || checkAndGetSourceFromPipeline.getOutputBitmap() == null) {
            return false;
        }
        return executeComplete(iPluginArgumentsAccessor, checkAndGetSourceFromPipeline);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[getInputInfo] in magic_eliminate_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[getInputInfo] fail, accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = EliminateAlgoHelper.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            EliminateAlgoHelper.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        cj0.c(TAG, "[getOutputInfo] in magic_eliminate_plugin");
        boolean argFromPipelineDuringGetOutputInfo = EliminateAlgoHelper.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return EliminateAlgoHelper.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetOutputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean hasInitialized() {
        cj0.c(TAG, "hasInitialized called");
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean initialize(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        String str = TAG;
        cj0.c(str, "[initialize] magic_eliminate_plugin");
        if (iPluginArgumentsAccessor == null) {
            cj0.f(str, "[initialize] fail, accessor is null", null);
            return false;
        }
        if (!this.mHasInitialized) {
            String str2 = (String) iPluginArgumentsAccessor.getArg(Const.PARAM_KEY_LIBRARY_PATH, null);
            if (str2 == null) {
                cj0.f(str, "[initialize] fail, libPath is null", null);
                EliminateAlgoHelper.setResultInfo(iPluginArgumentsAccessor, Const.CODE_LOAD_LIBRARY_FAIL);
                return false;
            } else if (!loadLibrary(str2)) {
                cj0.f(str, "[initialize] failed to load the native library from: ".concat(str2), null);
                EliminateAlgoHelper.setResultInfo(iPluginArgumentsAccessor, Const.CODE_LOAD_LIBRARY_FAIL);
                return false;
            } else {
                MagicEliminateEngine magicEliminateEngine = new MagicEliminateEngine();
                this.mMagicEliminateEngine = magicEliminateEngine;
                magicEliminateEngine.ifNeedInit();
                this.mHasInitialized = this.mMagicEliminateEngine.isInitialized();
            }
        }
        return this.mHasInitialized;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
        MagicEliminateEngine magicEliminateEngine = this.mMagicEliminateEngine;
        if (magicEliminateEngine != null) {
            magicEliminateEngine.release();
            this.mMagicEliminateEngine = null;
        }
    }
}
