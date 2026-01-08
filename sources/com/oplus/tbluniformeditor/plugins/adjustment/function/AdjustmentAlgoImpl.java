package com.oplus.tbluniformeditor.plugins.adjustment.function;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meishe.libait.AiAdjust;
import com.meishe.libait.AitInfo;
import com.meishe.libait.NvsImageContentInfo;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.iyl;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;
import com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo;
import com.oplus.tbluniformeditor.meicam.data.NveRenderInput;
import com.oplus.tbluniformeditor.meicam.editor.NveEditor;
import com.oplus.tbluniformeditor.meicam.effect.NveFx;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.PluginContext;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class AdjustmentAlgoImpl implements IPluginFuncDelegate {
    private static final float MAX_FLOAT_VALUE = Float.MAX_VALUE;
    private static final int TBL_PIXEL_FORMAT_RGBA = 2;
    private AitInfo mAiInfo;
    private final PluginContext mContext;
    private NveEditor mEditor;
    private static final String TAG = e93.d("AdjustmentAlgoImpl");
    private static final String[] NVE_EFFECTS_INDEX_LIST = {Const.NVE_INDEX_FX_BASIC, "Tint", Const.NVE_INDEX_FX_SHARPEN, Const.NVE_INDEX_FX_VIGNETTE, Const.NVE_INDEX_FX_DENOISE};
    private static final String[] NVE_BASIC_ADJUSTMENT_KEY_LIST = {Const.NVE_KEY_ADJUSTMENT_BRILLIANCE, Const.NVE_KEY_ADJUSTMENT_EXPOSURE, Const.NVE_KEY_ADJUSTMENT_HIGHLIGHT, Const.NVE_KEY_ADJUSTMENT_SHADOW, Const.NVE_KEY_ADJUSTMENT_BRIGHTNESS, "Contrast", Const.NVE_KEY_ADJUSTMENT_BLACKPOINT, "Saturation", Const.NVE_KEY_ADJUSTMENT_VIBRANCE, Const.NVE_KEY_ADJUSTMENT_DEFINITION};
    private static final String[] TBL_BASIC_ADJUSTMENT_KEY_LIST = {Const.KEY_ADJUSTMENT_BRILLIANCE, Const.KEY_ADJUSTMENT_EXPOSURE, Const.KEY_ADJUSTMENT_HIGHLIGHT, Const.KEY_ADJUSTMENT_SHADOW, Const.KEY_ADJUSTMENT_BRIGHTNESS, Const.KEY_ADJUSTMENT_CONTRAST, Const.KEY_ADJUSTMENT_BLACKPOINT, Const.KEY_ADJUSTMENT_SATURATION, Const.KEY_ADJUSTMENT_VIBRANCE, Const.KEY_ADJUSTMENT_DEFINITION};
    private final HashMap<String, NveFx> mNveEffectsMap = new HashMap<>();
    private final HashMap<String, String> mTblKeyToNveKeyMap = new HashMap<>();
    private volatile boolean mHasInitialized = false;
    private volatile boolean mHasCanceled = false;

    private AdjustmentAlgoImpl(@NonNull PluginContext pluginContext) {
        this.mContext = pluginContext;
    }

    private void doAutoAdjust(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        if (this.mAiInfo == null) {
            cj0.f(TAG, "[doAutoAdjust] fail: AiInfo is null", null);
            return;
        }
        float f22 = 0.0f;
        AitInfo userParameters = AiAdjust.getUserParameters(this.mAiInfo, new AitInfo(), (double) ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_AUTO, Float.valueOf(0.0f))).floatValue());
        NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_BASIC);
        HashMap hashMap = new HashMap();
        String colorSpace = AdjustmentUtil.getColorSpace(iPluginArgumentsAccessor);
        if (nveFx != null) {
            if (Double.isNaN(userParameters.getBrilliance())) {
                f4 = 0.0f;
            } else {
                f4 = (float) userParameters.getBrilliance();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_BRILLIANCE, f4);
            if (Double.isNaN(userParameters.getExposure())) {
                f5 = 0.0f;
            } else {
                f5 = (float) userParameters.getExposure();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_EXPOSURE, f5);
            if (Double.isNaN(userParameters.getHighlight())) {
                f6 = 0.0f;
            } else {
                f6 = (float) userParameters.getHighlight();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_HIGHLIGHT, f6);
            if (Double.isNaN(userParameters.getShadow())) {
                f7 = 0.0f;
            } else {
                f7 = (float) userParameters.getShadow();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_SHADOW, f7);
            if (Double.isNaN(userParameters.getBrightness())) {
                f8 = 0.0f;
            } else {
                f8 = (float) userParameters.getBrightness();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_BRIGHTNESS, f8);
            if (Double.isNaN(userParameters.getContrast())) {
                f9 = 0.0f;
            } else {
                f9 = (float) userParameters.getContrast();
            }
            nveFx.setFloatValue("Contrast", f9);
            if (Double.isNaN(userParameters.getBlackPoint())) {
                f10 = 0.0f;
            } else {
                f10 = (float) userParameters.getBlackPoint();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_BLACKPOINT, f10);
            if (Double.isNaN(userParameters.getSaturation())) {
                f11 = 0.0f;
            } else {
                f11 = (float) userParameters.getSaturation();
            }
            nveFx.setFloatValue("Saturation", f11);
            if (Double.isNaN(userParameters.getVibrance())) {
                f12 = 0.0f;
            } else {
                f12 = (float) userParameters.getVibrance();
            }
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_VIBRANCE, f12);
            nveFx.setMenuVal(Const.NVE_KEY_COLOR_SPACE, colorSpace);
            if (Double.isNaN(userParameters.getBrilliance())) {
                f13 = 0.0f;
            } else {
                f13 = (float) userParameters.getBrilliance();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_BRILLIANCE, Float.valueOf(f13));
            if (Double.isNaN(userParameters.getExposure())) {
                f14 = 0.0f;
            } else {
                f14 = (float) userParameters.getExposure();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_EXPOSURE, Float.valueOf(f14));
            if (Double.isNaN(userParameters.getHighlight())) {
                f15 = 0.0f;
            } else {
                f15 = (float) userParameters.getHighlight();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_HIGHLIGHT, Float.valueOf(f15));
            if (Double.isNaN(userParameters.getShadow())) {
                f16 = 0.0f;
            } else {
                f16 = (float) userParameters.getShadow();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_SHADOW, Float.valueOf(f16));
            if (Double.isNaN(userParameters.getBrightness())) {
                f17 = 0.0f;
            } else {
                f17 = (float) userParameters.getBrightness();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_BRIGHTNESS, Float.valueOf(f17));
            if (Double.isNaN(userParameters.getContrast())) {
                f18 = 0.0f;
            } else {
                f18 = (float) userParameters.getContrast();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_CONTRAST, Float.valueOf(f18));
            if (Double.isNaN(userParameters.getBlackPoint())) {
                f19 = 0.0f;
            } else {
                f19 = (float) userParameters.getBlackPoint();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_BLACKPOINT, Float.valueOf(f19));
            if (Double.isNaN(userParameters.getSaturation())) {
                f20 = 0.0f;
            } else {
                f20 = (float) userParameters.getSaturation();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_SATURATION, Float.valueOf(f20));
            if (Double.isNaN(userParameters.getVibrance())) {
                f21 = 0.0f;
            } else {
                f21 = (float) userParameters.getVibrance();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_VIBRANCE, Float.valueOf(f21));
        }
        NveFx nveFx2 = this.mNveEffectsMap.get("Tint");
        if (nveFx2 != null) {
            if (Double.isNaN(userParameters.getWarmth())) {
                f = 0.0f;
            } else {
                f = (float) userParameters.getWarmth();
            }
            nveFx2.setFloatValue(Const.NVE_KEY_TINT_TEMPERATURE, f);
            if (Double.isNaN(userParameters.getTint())) {
                f2 = 0.0f;
            } else {
                f2 = (float) userParameters.getTint();
            }
            nveFx2.setFloatValue("Tint", f2);
            nveFx2.setMenuVal(Const.NVE_KEY_COLOR_SPACE, colorSpace);
            if (Double.isNaN(userParameters.getWarmth())) {
                f3 = 0.0f;
            } else {
                f3 = (float) userParameters.getWarmth();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_TEMPERATURE, Float.valueOf(f3));
            if (!Double.isNaN(userParameters.getTint())) {
                f22 = (float) userParameters.getTint();
            }
            hashMap.put(Const.KEY_ADJUSTMENT_TINT, Float.valueOf(f22));
        }
        resetNonAutoAdjustEffects(iPluginArgumentsAccessor, nveFx);
        iPluginArgumentsAccessor.setImmediateArg(Const.KEY_ADJUSTMENT_AUTO, hashMap);
    }

    private void doBasicAdjust(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_BASIC);
        if (nveFx != null) {
            String[] strArr = TBL_BASIC_ADJUSTMENT_KEY_LIST;
            for (String str : strArr) {
                String str2 = this.mTblKeyToNveKeyMap.get(str);
                if (str2 != null) {
                    float floatValue = ((Float) iPluginArgumentsAccessor.getArg(str, Float.valueOf(Float.MAX_VALUE))).floatValue();
                    if (floatValue != Float.MAX_VALUE) {
                        nveFx.setFloatValue(str2, floatValue);
                    }
                }
            }
            nveFx.setMenuVal(Const.NVE_KEY_COLOR_SPACE, AdjustmentUtil.getColorSpace(iPluginArgumentsAccessor));
        }
    }

    private void doKeepCache(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean booleanValue = ((Boolean) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_CACHE, Boolean.TRUE)).booleanValue();
        NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_BASIC);
        if (nveFx != null) {
            nveFx.setBooleanValue(Const.NVE_KEY_ADJUSTMENT_CACHE, booleanValue);
        }
        String str = TAG;
        cj0.c(str, "[doKeepCache] keep previous frame cache is: " + booleanValue);
    }

    private void doNormalAdjust(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        doBasicAdjust(iPluginArgumentsAccessor);
        doTintAdjust(iPluginArgumentsAccessor);
        NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_DENOISE);
        Float valueOf = Float.valueOf(Float.MAX_VALUE);
        if (nveFx != null) {
            float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_DENOISE, valueOf)).floatValue();
            if (floatValue != Float.MAX_VALUE) {
                nveFx.setFloatValue("Intensity", floatValue);
            }
        }
        NveFx nveFx2 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_SHARPEN);
        if (nveFx2 != null) {
            float floatValue2 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_SHARPEN, valueOf)).floatValue();
            if (floatValue2 != Float.MAX_VALUE) {
                nveFx2.setFloatValue(Const.NVE_KEY_SHARPEN_AMOUNT, floatValue2);
            }
            float floatValue3 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_RADIUS, Float.valueOf(4.0f))).floatValue();
            if (floatValue3 != 4.0f) {
                nveFx2.setFloatValue("Radius", floatValue3);
            }
        }
        NveFx nveFx3 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_VIGNETTE);
        if (nveFx3 != null) {
            float floatValue4 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_VIGNETTE, valueOf)).floatValue();
            if (floatValue4 != Float.MAX_VALUE) {
                nveFx3.setFloatValue("Intensity", floatValue4);
            }
        }
    }

    private void doPrintLog() {
        if (cj0.i() <= 40) {
            StringBuilder sb = new StringBuilder("[execute] effect info, ");
            NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_BASIC);
            String[] strArr = NVE_BASIC_ADJUSTMENT_KEY_LIST;
            for (String str : strArr) {
                if (nveFx != null) {
                    float floatValue = nveFx.getFloatValue(str);
                    sb.append(str);
                    sb.append(": ");
                    sb.append(floatValue);
                    sb.append(", ");
                }
            }
            NveFx nveFx2 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_VIGNETTE);
            if (nveFx2 != null) {
                float floatValue2 = nveFx2.getFloatValue("Intensity");
                sb.append("Vivid Vignette Intensity: ");
                sb.append(floatValue2);
                sb.append(", ");
            }
            NveFx nveFx3 = this.mNveEffectsMap.get("Tint");
            if (nveFx3 != null) {
                float floatValue3 = nveFx3.getFloatValue(Const.NVE_KEY_TINT_TEMPERATURE);
                sb.append("Temperature: ");
                sb.append(floatValue3);
                sb.append(", Tint: ");
                sb.append(nveFx3.getFloatValue("Tint"));
                sb.append(", ");
            }
            NveFx nveFx4 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_DENOISE);
            if (nveFx4 != null) {
                float floatValue4 = nveFx4.getFloatValue("Intensity");
                sb.append("Denoise Intensity: ");
                sb.append(floatValue4);
                sb.append(", ");
            }
            NveFx nveFx5 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_SHARPEN);
            if (nveFx5 != null) {
                float floatValue5 = nveFx5.getFloatValue("Radius");
                sb.append("Radius: ");
                sb.append(floatValue5);
                sb.append(", Amount: ");
                sb.append(nveFx5.getFloatValue(Const.NVE_KEY_SHARPEN_AMOUNT));
            }
            cj0.c(TAG, sb.toString());
        }
    }

    private void doTintAdjust(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveFx nveFx = this.mNveEffectsMap.get("Tint");
        if (nveFx != null) {
            float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_TEMPERATURE, Float.valueOf(Float.MAX_VALUE))).floatValue();
            if (floatValue != Float.MAX_VALUE) {
                nveFx.setFloatValue(Const.NVE_KEY_TINT_TEMPERATURE, floatValue);
            }
            float floatValue2 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_TINT, Float.valueOf(Float.MAX_VALUE))).floatValue();
            if (floatValue2 != Float.MAX_VALUE) {
                nveFx.setFloatValue("Tint", floatValue2);
            }
            nveFx.setMenuVal(Const.NVE_KEY_COLOR_SPACE, AdjustmentUtil.getColorSpace(iPluginArgumentsAccessor));
        }
    }

    private void doVignetteAdjust(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        NveFx nveFx = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_VIGNETTE);
        if (nveFx != null) {
            float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_VIGNETTE, Float.valueOf(Float.MAX_VALUE))).floatValue();
            if (floatValue != Float.MAX_VALUE) {
                nveFx.setFloatValue("Intensity", floatValue);
            }
        }
    }

    private void initAiInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, NveSourceInfo nveSourceInfo) {
        if (nveSourceInfo == null || nveSourceInfo.getBitmap() == null) {
            cj0.f(TAG, "[initAiInfo] fail: sourceInfo is null", null);
        } else if (this.mAiInfo == null) {
            if (!AdjustmentUtil.checkSourceInfoError(iPluginArgumentsAccessor, nveSourceInfo)) {
                NvsImageContentInfo nvsImageContentInfo = new NvsImageContentInfo();
                int i = 0;
                nvsImageContentInfo.contentType = 0;
                float width = ((float) nveSourceInfo.getBitmap().getWidth()) / ((float) nveSourceInfo.getInSrcWidth());
                float height = ((float) nveSourceInfo.getBitmap().getHeight()) / ((float) nveSourceInfo.getInSrcHeight());
                while (true) {
                    if (i >= nveSourceInfo.getFaceRectList().size()) {
                        break;
                    }
                    NvsImageContentInfo.HumanInfo humanInfo = new NvsImageContentInfo.HumanInfo();
                    NvsImageContentInfo.FaceInfo faceInfo = new NvsImageContentInfo.FaceInfo();
                    if (!(nveSourceInfo.getFaceRectList().get(i) instanceof Rect)) {
                        cj0.f(TAG, "[initAiInfo] fail: face area not rect type", null);
                        break;
                    }
                    Rect rect = nveSourceInfo.getFaceRectList().get(i);
                    faceInfo.bbox = new Rect((int) (((float) rect.left) * width), (int) (((float) rect.top) * height), (int) (((float) rect.right) * width), (int) (((float) rect.bottom) * height));
                    humanInfo.faceInfo = faceInfo;
                    nvsImageContentInfo.humanInfoArray.add(humanInfo);
                    i++;
                }
                this.mAiInfo = AiAdjust.getAutoToneParameter(nveSourceInfo.getInByteArray(), nveSourceInfo.getInRsWidth(), nveSourceInfo.getInRsHeight(), nvsImageContentInfo, new AitInfo());
            } else {
                this.mAiInfo = AiAdjust.getAutoToneParameter(nveSourceInfo.getInByteArray(), nveSourceInfo.getInRsWidth(), nveSourceInfo.getInRsHeight(), null, new AitInfo());
            }
            if (this.mAiInfo == null) {
                cj0.f(TAG, "[initAiInfo] fail: AiInfo is null", null);
            }
        }
    }

    private void initNveEffectsMap() {
        NveRational nveRational = new NveRational(1, 1);
        String[] strArr = NVE_EFFECTS_INDEX_LIST;
        NveFx nveFx = null;
        for (String str : strArr) {
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1790882084:
                    if (str.equals(Const.NVE_INDEX_FX_VIGNETTE)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1077716199:
                    if (str.equals(Const.NVE_INDEX_FX_DENOISE)) {
                        c = 1;
                        break;
                    }
                    break;
                case -576085517:
                    if (str.equals(Const.NVE_INDEX_FX_SHARPEN)) {
                        c = 2;
                        break;
                    }
                    break;
                case 2606875:
                    if (str.equals("Tint")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1028090844:
                    if (str.equals(Const.NVE_INDEX_FX_BASIC)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    nveFx = this.mEditor.addBuiltInEffect(str, nveRational);
                    nveFx.setFloatValue("Intensity", 0.0f);
                    break;
                case 1:
                    nveFx = this.mEditor.addBuiltInEffect(str, nveRational);
                    nveFx.setFloatValue("Intensity", 0.0f);
                    nveFx.setIntValue(Const.NVE_KEY_DENOISE_TYPE, 1);
                    break;
                case 2:
                    nveFx = this.mEditor.addBuiltInEffect(str, nveRational);
                    nveFx.setFloatValue("Radius", 4.0f);
                    nveFx.setFloatValue(Const.NVE_KEY_SHARPEN_AMOUNT, 0.0f);
                    break;
                case 3:
                    nveFx = this.mEditor.addBuiltInEffect(str, nveRational);
                    nveFx.setFloatValue(Const.NVE_KEY_TINT_TEMPERATURE, 0.0f);
                    nveFx.setFloatValue("Tint", 0.0f);
                    break;
                case 4:
                    nveFx = this.mEditor.addBuiltInEffect(str, nveRational);
                    for (String str2 : NVE_BASIC_ADJUSTMENT_KEY_LIST) {
                        nveFx.setFloatValue(str2, 0.0f);
                    }
                    nveFx.setBooleanValue(Const.NVE_KEY_ADJUSTMENT_CACHE, true);
                    nveFx.setBooleanValue(Const.NVE_KEY_ADJUSTMENT_VIDEO_MODE, false);
                    break;
                default:
                    cj0.f(TAG, "initNveEffectsMap fail: invalid index: ".concat(str), null);
                    break;
            }
            this.mNveEffectsMap.put(str, nveFx);
        }
    }

    private void initTblKeyToNveKeyMap() {
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_AUTO, Const.NVE_AUTO_KEY_INFORMATION);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_BRILLIANCE, Const.NVE_KEY_ADJUSTMENT_BRILLIANCE);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_EXPOSURE, Const.NVE_KEY_ADJUSTMENT_EXPOSURE);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_HIGHLIGHT, Const.NVE_KEY_ADJUSTMENT_HIGHLIGHT);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_SHADOW, Const.NVE_KEY_ADJUSTMENT_SHADOW);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_BRIGHTNESS, Const.NVE_KEY_ADJUSTMENT_BRIGHTNESS);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_CONTRAST, "Contrast");
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_BLACKPOINT, Const.NVE_KEY_ADJUSTMENT_BLACKPOINT);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_SATURATION, "Saturation");
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_VIBRANCE, Const.NVE_KEY_ADJUSTMENT_VIBRANCE);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_DEFINITION, Const.NVE_KEY_ADJUSTMENT_DEFINITION);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_TEMPERATURE, Const.NVE_KEY_TINT_TEMPERATURE);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_TINT, "Tint");
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_DENOISE, "Intensity");
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_SHARPEN, Const.NVE_KEY_SHARPEN_AMOUNT);
        this.mTblKeyToNveKeyMap.put(Const.KEY_ADJUSTMENT_VIGNETTE, "Intensity");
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
        nveRenderInput.setPixelFormat(nveSourceInfo.texFormat);
        if (this.mEditor.renderEffects(nveRenderInput, nveSourceInfo.getOutTexId(), 0) != null) {
            return true;
        }
        return false;
    }

    private void resetNonAutoAdjustEffects(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor, NveFx nveFx) {
        NveFx nveFx2 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_DENOISE);
        Float valueOf = Float.valueOf(Float.MAX_VALUE);
        if (nveFx2 != null) {
            float floatValue = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_DENOISE, valueOf)).floatValue();
            if (floatValue != Float.MAX_VALUE) {
                nveFx2.setFloatValue("Intensity", floatValue);
            }
        }
        NveFx nveFx3 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_SHARPEN);
        if (nveFx3 != null) {
            float floatValue2 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_SHARPEN, valueOf)).floatValue();
            if (floatValue2 != Float.MAX_VALUE) {
                nveFx3.setFloatValue(Const.NVE_KEY_SHARPEN_AMOUNT, floatValue2);
            }
            float floatValue3 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_RADIUS, Float.valueOf(4.0f))).floatValue();
            if (floatValue3 != 4.0f) {
                nveFx3.setFloatValue("Radius", floatValue3);
            }
        }
        NveFx nveFx4 = this.mNveEffectsMap.get(Const.NVE_INDEX_FX_VIGNETTE);
        if (nveFx4 != null) {
            float floatValue4 = ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_VIGNETTE, valueOf)).floatValue();
            if (floatValue4 != Float.MAX_VALUE) {
                nveFx4.setFloatValue("Intensity", floatValue4);
            }
        }
        if (nveFx != null) {
            nveFx.setFloatValue(Const.NVE_KEY_ADJUSTMENT_DEFINITION, ((Float) iPluginArgumentsAccessor.getArg(Const.KEY_ADJUSTMENT_DEFINITION, valueOf)).floatValue());
        }
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean cancel(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        this.mHasCanceled = true;
        AdjustmentUtil.setResultInfo(iPluginArgumentsAccessor, 0);
        return true;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0057, code lost:
        if (r0.equals(com.oplus.tbluniformeditor.plugins.adjustment.data.Const.CMD_ADJUSTMENT_AUTO) == false) goto L_0x0051;
     */
    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean execute(@androidx.annotation.NonNull com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor r13) {
        /*
            r12 = this;
            java.lang.String r0 = "global_key_execute_command"
            r1 = 0
            java.lang.Object r0 = r13.getArg(r0, r1)
            java.lang.String r0 = (java.lang.String) r0
            boolean r1 = com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.checkCommandError(r0, r13)
            r2 = 0
            if (r1 == 0) goto L_0x0011
            return r2
        L_0x0011:
            boolean r1 = com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.checkIsIndependent(r13)
            java.lang.String r3 = com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.checkDynamicRangeScheme(r13)
            com.oplus.tbluniformeditor.meicam.bean.NveSourceInfo r4 = com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.checkAndGetSourceFromPipeline(r13, r3, r1)
            r5 = 102(0x66, float:1.43E-43)
            if (r4 != 0) goto L_0x0025
            com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setResultInfo(r13, r5)
            return r2
        L_0x0025:
            r6 = 2
            java.lang.String r7 = "hdr_none"
            r8 = 1
            if (r1 != 0) goto L_0x0034
            boolean r9 = r3.equals(r7)
            if (r9 == 0) goto L_0x0032
            goto L_0x0034
        L_0x0032:
            r9 = r6
            goto L_0x0035
        L_0x0034:
            r9 = r8
        L_0x0035:
            r4.texFormat = r9
            java.lang.String r9 = "cmd_auto"
            boolean r10 = r0.equals(r9)
            if (r10 == 0) goto L_0x0049
            byte[] r10 = r4.getInByteArray()
            if (r10 != 0) goto L_0x0049
            com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setResultInfo(r13, r5)
            return r2
        L_0x0049:
            int r10 = r0.hashCode()
            r11 = -1
            switch(r10) {
                case -1862909044: goto L_0x0065;
                case 459430559: goto L_0x005a;
                case 1646840212: goto L_0x0053;
                default: goto L_0x0051;
            }
        L_0x0051:
            r6 = r11
            goto L_0x006f
        L_0x0053:
            boolean r0 = r0.equals(r9)
            if (r0 != 0) goto L_0x006f
            goto L_0x0051
        L_0x005a:
            java.lang.String r6 = "cmd_vignette"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x0063
            goto L_0x0051
        L_0x0063:
            r6 = r8
            goto L_0x006f
        L_0x0065:
            java.lang.String r6 = "cmd_normal"
            boolean r0 = r0.equals(r6)
            if (r0 != 0) goto L_0x006e
            goto L_0x0051
        L_0x006e:
            r6 = r2
        L_0x006f:
            switch(r6) {
                case 0: goto L_0x0081;
                case 1: goto L_0x007d;
                case 2: goto L_0x0076;
                default: goto L_0x0072;
            }
        L_0x0072:
            com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setResultInfo(r13, r5)
            return r2
        L_0x0076:
            r12.initAiInfo(r13, r4)
            r12.doAutoAdjust(r13)
            goto L_0x0084
        L_0x007d:
            r12.doVignetteAdjust(r13)
            goto L_0x0084
        L_0x0081:
            r12.doNormalAdjust(r13)
        L_0x0084:
            r12.doKeepCache(r13)
            r12.doPrintLog()
            boolean r12 = r12.onRenderEffects(r4)
            if (r12 == 0) goto L_0x00af
            com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setResultInfo(r13, r2)
            if (r1 == 0) goto L_0x00ae
            boolean r12 = r3.equals(r7)
            if (r12 != 0) goto L_0x00ae
            int r12 = r4.getInGainTexId()
            int r13 = r4.getOutGainTexId()
            int r0 = r4.getInGainWidth()
            int r1 = r4.getInGainHeight()
            com.oplus.tbluniformeditor.common.gl.OpenGlUtil.d(r12, r13, r0, r1)
        L_0x00ae:
            return r8
        L_0x00af:
            r12 = 101(0x65, float:1.42E-43)
            com.oplus.tbluniformeditor.plugins.adjustment.utils.AdjustmentUtil.setResultInfo(r13, r12)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.adjustment.function.AdjustmentAlgoImpl.execute(com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor):boolean");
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
        boolean argFromPipelineDuringGetInputInfo = AdjustmentUtil.getArgFromPipelineDuringGetInputInfo(iPluginArgumentsAccessor);
        if (argFromPipelineDuringGetInputInfo) {
            AdjustmentUtil.setArgToPipelineDuringGetInputInfo(iPluginArgumentsAccessor, AdjustmentUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor), AdjustmentUtil.checkIsIndependent(iPluginArgumentsAccessor));
        }
        return argFromPipelineDuringGetInputInfo;
    }

    @Override // com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate
    public boolean getOutputInfo(@NonNull IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        boolean argFromPipelineDuringGetOutputInfo = AdjustmentUtil.getArgFromPipelineDuringGetOutputInfo(iPluginArgumentsAccessor);
        if (!argFromPipelineDuringGetOutputInfo) {
            return argFromPipelineDuringGetOutputInfo;
        }
        return AdjustmentUtil.setArgToPipelineDuringGetOutputInfo(iPluginArgumentsAccessor, AdjustmentUtil.checkDynamicRangeScheme(iPluginArgumentsAccessor), AdjustmentUtil.checkIsIndependent(iPluginArgumentsAccessor));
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
            initTblKeyToNveKeyMap();
            initNveEffectsMap();
            return true;
        }
        cj0.f(TAG, "[onBindGL] fail: NvsEffectSdk is null", null);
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
