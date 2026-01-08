package com.oplus.tbluniformeditor.plugins.blur.function;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo;
import com.oplus.tbluniformeditor.meicam.bean.mask.NveEllipse2D;
import com.oplus.tbluniformeditor.meicam.bean.mask.NveMaskRegionInfo;
import com.oplus.tbluniformeditor.meicam.bean.mask.NvePosition2D;
import com.oplus.tbluniformeditor.meicam.bean.mask.NveRegionInfo;
import com.oplus.tbluniformeditor.meicam.bean.mask.NveTransform2D;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.editor.NveEditor;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import com.oplus.tbluniformeditor.plugins.blur.data.Const;
import com.oplus.tbluniformeditor.plugins.blur.utils.BlurUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class BlurAlgoImpl implements IPluginFuncDelegate {
    private static final String TAG = e93.d("BlurAlgoImpl");
    private static final int TBL_PIXEL_FORMAT_RGBA = 2;
    private final PluginContext mContext;
    private NveEditor mEditor;
    private NveMaskRegionInfo mMaskRegionInfo;
    private NveFx mNveEffect;
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;

    private BlurAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private boolean doBlur(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, @NonNull String str) {
        this.mMaskRegionInfo = new NveMaskRegionInfo();
        Float valueOf = Float.valueOf(0.0f);
        float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_BLUR_TYPE_RADIUS, valueOf)).floatValue();
        float floatValue2 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_BLUR_FEATHER, valueOf)).floatValue();
        str.getClass();
        if (str.equals(Const.CMD_BLUR_LINE)) {
            List<PointF> list = (List) iPluginArgumentsAccessor.getArg(Const.KEY_BLUR_POINTS, null);
            if (list == null) {
                cj0.f(TAG, "[doBlur] fail: points are null", null);
                return false;
            }
            this.mMaskRegionInfo = new NveMaskRegionInfo();
            NveRegionInfo nveRegionInfo = new NveRegionInfo(0);
            ArrayList arrayList = new ArrayList();
            for (PointF pointF : list) {
                arrayList.add(new NvePosition2D(pointF.x, pointF.y));
            }
            nveRegionInfo.setPoints(arrayList);
            this.mMaskRegionInfo.addRegionInfo(nveRegionInfo);
        } else if (!str.equals(Const.CMD_BLUR_CIRCLE)) {
            cj0.f(TAG, "[doBlur] fail: invalid command", null);
            return false;
        } else {
            PointF pointF2 = (PointF) iPluginArgumentsAccessor.getArg(Const.KEY_BLUR_ELLIPSE, null);
            PointF pointF3 = (PointF) iPluginArgumentsAccessor.getArg(Const.KEY_BLUR_CENTER, null);
            if (pointF3 == null || pointF2 == null) {
                cj0.f(TAG, "[doBlur] fail: center or ellipse is null", null);
                return false;
            }
            NveRegionInfo nveRegionInfo2 = new NveRegionInfo(2);
            nveRegionInfo2.setEllipse2D(new NveEllipse2D(new NvePosition2D(pointF3.x, pointF3.y), pointF2.x, pointF2.y, 0.0f));
            NveTransform2D nveTransform2D = new NveTransform2D();
            nveTransform2D.setAnchor(new NvePosition2D(pointF3.x, pointF3.y));
            nveRegionInfo2.setTransform2D(nveTransform2D);
            this.mMaskRegionInfo.addRegionInfo(nveRegionInfo2);
        }
        this.mNveEffect.setArbDataValue(Const.NVE_KEY_BLUR_REGION, this.mMaskRegionInfo);
        this.mNveEffect.setFloatValue(Const.NVE_KEY_BLUR_FEATHER, floatValue2);
        this.mNveEffect.setFloatValue("Radius", floatValue);
        this.mNveEffect.setBooleanValue(Const.NVE_KEY_BLUR_IGNORE, false);
        this.mNveEffect.setBooleanValue(Const.NVE_KEY_BLUR_ENABLE, true);
        this.mNveEffect.setBooleanValue(Const.NVE_KEY_BLUR_INVERSE, true);
        return true;
    }

    private boolean onRenderEffects(NveSourceInfo nveSourceInfo) {
        if (nveSourceInfo == null) {
            cj0.f(TAG, "[onRenderEffects] fail: sourceInfo is null", null);
            return false;
        }
        NveRenderInput nveRenderInput = new NveRenderInput();
        nveRenderInput.setRenderMode(0);
        nveRenderInput.setPixelFormat(2);
        nveRenderInput.setTextureId(nveSourceInfo.getInTexId());
        nveRenderInput.setSize(new NveSize(nveSourceInfo.getInSrcWidth(), nveSourceInfo.getInSrcHeight()));
        nveRenderInput.setTextureType(0);
        nveRenderInput.setTextureOrientation(0);
        if (this.mEditor.renderEffects(nveRenderInput, nveSourceInfo.getOutTexId(), 0) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        BlurUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean execute(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveSourceInfo checkAndGetSourceFromPipeline;
        String str = (String) iPluginArgumentsAccessor.getArg(Constants.GLOBAL_KEY_EXECUTE_COMMAND, null);
        if (BlurUtil.checkCommandError(str, iPluginArgumentsAccessor) || (checkAndGetSourceFromPipeline = BlurUtil.checkAndGetSourceFromPipeline(iPluginArgumentsAccessor)) == null) {
            return false;
        }
        if (!doBlur(iPluginArgumentsAccessor, str)) {
            BlurUtil.setResultInfo(iPluginArgumentsAccessor, 302);
            return false;
        } else if (onRenderEffects(checkAndGetSourceFromPipeline)) {
            BlurUtil.setResultInfo(iPluginArgumentsAccessor, 0);
            return true;
        } else {
            BlurUtil.setResultInfo(iPluginArgumentsAccessor, 301);
            return false;
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public String getAlgoPluginName() {
        return this.mContext.getMeta().getName();
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getInputInfo(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        if (iPluginArgumentsAccessor == null) {
            cj0.f(TAG, "[getInputInfo] fail: accessor is null", null);
            return false;
        }
        boolean argFromPipelineDuringGetInputInfo = BlurUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            BlurUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = BlurUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetOutputInfo) {
            return BlurUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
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
        if (this.mEditor != null) {
            return super.onBindGL(iPluginArgumentsAccessor);
        }
        String str = (String) iPluginArgumentsAccessor.getArg("meicam_licence_file_path", null);
        if (iyl.a(str)) {
            cj0.f(TAG, "[onBindGL] fail: licPath is null", null);
            return false;
        }
        NveEditor nveEditor = new NveEditor();
        this.mEditor = nveEditor;
        if (nveEditor.initEditor(this.mContext.getContext(), str)) {
            this.mNveEffect = this.mEditor.addBuiltInEffect(Const.NVE_INDEX_FX_BLUR, new NveRational(1, 1));
            return true;
        }
        cj0.f(TAG, "[onBindGL] fail: NvsEffectSdkContext is null", null);
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean onUnbindGL(@Nullable IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveEditor nveEditor = this.mEditor;
        if (nveEditor != null) {
            nveEditor.release();
            this.mEditor = null;
        }
        return super.onUnbindGL(iPluginArgumentsAccessor);
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public void release() {
    }
}
