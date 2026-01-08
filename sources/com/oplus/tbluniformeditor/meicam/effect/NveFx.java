package com.oplus.tbluniformeditor.meicam.effect;

import com.meicam.effect.sdk.NvsEffect;
import com.meicam.sdk.NvsMaskRegionInfo;
import com.oplus.tbluniformeditor.meicam.bean.NveRational;
import com.oplus.tbluniformeditor.meicam.bean.mask.NveMaskRegionInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public class NveFx {
    private static final int DEFAULT_DEN = 16;
    private static final int DEFAULT_NUM = 9;
    private NvsEffect mEffect;
    private String mEffectIndex;
    private boolean mIsBuiltIn;
    private NveRational mNveRational;
    private String mUuid;
    private boolean mIsEnable = true;
    private Map<String, NveFxParam> mParamsMap = new HashMap();
    private float mFilterIntensity = -1.0f;

    public NveFx(String str, boolean z, NveRational nveRational) {
        this.mIsBuiltIn = true;
        this.mEffectIndex = str;
        this.mIsBuiltIn = z;
        this.mNveRational = nveRational;
    }

    public void bindToEffect() {
        for (Map.Entry<String, NveFxParam> entry : this.mParamsMap.entrySet()) {
            String key = entry.getKey();
            NveFxParam value = entry.getValue();
            String type = value.getType();
            type.getClass();
            char c = 65535;
            switch (type.hashCode()) {
                case -891985903:
                    if (type.equals("string")) {
                        c = 0;
                        break;
                    }
                    break;
                case 104431:
                    if (type.equals("int")) {
                        c = 1;
                        break;
                    }
                    break;
                case 64711720:
                    if (type.equals("boolean")) {
                        c = 2;
                        break;
                    }
                    break;
                case 97526364:
                    if (type.equals("float")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    setNvsStringValue(key, (String) value.getValue());
                    break;
                case 1:
                    setNvsIntValue(key, ((Integer) value.getValue()).intValue());
                    break;
                case 2:
                    setNvsBooleanValue(key, ((Boolean) value.getValue()).booleanValue());
                    break;
                case 3:
                    if (!(value.getValue() instanceof Double)) {
                        if (value.getValue() instanceof Float) {
                            setNvsFloatValue(key, ((Float) value.getValue()).floatValue());
                            break;
                        } else {
                            break;
                        }
                    } else {
                        setNvsFloatValue(key, ((Double) value.getValue()).floatValue());
                        break;
                    }
            }
        }
    }

    public boolean getBooleanValue(String str, boolean z) {
        NveFxParam nveFxParam = this.mParamsMap.get(str);
        if (nveFxParam == null || !(nveFxParam.getValue() instanceof Boolean)) {
            return false;
        }
        return ((Boolean) nveFxParam.getValue()).booleanValue();
    }

    public NvsEffect getEffect() {
        return this.mEffect;
    }

    public String getEffectIndex() {
        return this.mEffectIndex;
    }

    public float getFilterIntensity() {
        return this.mFilterIntensity;
    }

    public float getFloatValue(String str) {
        NveFxParam nveFxParam = this.mParamsMap.get(str);
        if (nveFxParam == null || !(nveFxParam.getValue() instanceof Float)) {
            return -1.0f;
        }
        return ((Float) nveFxParam.getValue()).floatValue();
    }

    public int getIntValue(String str) {
        NveFxParam nveFxParam = this.mParamsMap.get(str);
        if (nveFxParam == null || !(nveFxParam.getValue() instanceof Integer)) {
            return -1;
        }
        return ((Integer) nveFxParam.getValue()).intValue();
    }

    public boolean getNvsBooleanValue(String str) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            return nvsEffect.getBooleanVal(str);
        }
        return false;
    }

    public float getNvsFloatValue(String str) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            return (float) nvsEffect.getFloatVal(str);
        }
        return -1.0f;
    }

    public int getNvsIntValue(String str) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            return nvsEffect.getIntVal(str);
        }
        return -1;
    }

    public String getNvsStringValue(String str) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            return nvsEffect.getStringVal(str);
        }
        return "";
    }

    public NveRational getRational() {
        NveRational nveRational = this.mNveRational;
        if (nveRational == null) {
            return new NveRational(9, 16);
        }
        return nveRational;
    }

    public String getStringValue(String str) {
        NveFxParam nveFxParam = this.mParamsMap.get(str);
        if (nveFxParam == null || !(nveFxParam.getValue() instanceof String)) {
            return "";
        }
        return (String) nveFxParam.getValue();
    }

    public String getUuid() {
        return this.mUuid;
    }

    public boolean isBuiltIn() {
        return this.mIsBuiltIn;
    }

    public boolean isEnable() {
        return this.mIsEnable;
    }

    public void setArbDataValue(String str, NveMaskRegionInfo nveMaskRegionInfo) {
        NvsMaskRegionInfo nvsMaskRegionInfo;
        this.mParamsMap.put(str, new NveFxParam(NveFxParam.NVE_PARAM_TYPE_OBJECT, str, nveMaskRegionInfo));
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            if (nveMaskRegionInfo == null) {
                nvsMaskRegionInfo = null;
            } else {
                nvsMaskRegionInfo = nveMaskRegionInfo.getNvsMaskRegionInfo();
            }
            nvsEffect.setArbDataVal(str, nvsMaskRegionInfo);
        }
    }

    public void setBooleanValue(String str, boolean z) {
        this.mParamsMap.put(str, new NveFxParam("boolean", str, Boolean.valueOf(z)));
        setNvsBooleanValue(str, z);
    }

    public void setBuiltIn(boolean z) {
        this.mIsBuiltIn = z;
    }

    public void setEffect(NvsEffect nvsEffect) {
        this.mEffect = nvsEffect;
    }

    public void setEffectIndex(String str) {
        this.mEffectIndex = str;
    }

    public void setEnable(boolean z) {
        this.mIsEnable = z;
    }

    public void setFilterIntensity(float f) {
        this.mFilterIntensity = f;
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setFilterIntensity(f);
        }
    }

    public void setFloatValue(String str, float f) {
        this.mParamsMap.put(str, new NveFxParam("float", str, Float.valueOf(f)));
        setNvsFloatValue(str, f);
    }

    public void setIntValue(String str, int i) {
        this.mParamsMap.put(str, new NveFxParam("int", str, Integer.valueOf(i)));
        setNvsIntValue(str, i);
    }

    public void setMenuVal(String str, String str2) {
        this.mParamsMap.put(str, new NveFxParam(NveFxParam.NVE_PARAM_TYPE_MENU, str, str2));
        setNvsMenuVal(str, str2);
    }

    public void setNvsBooleanValue(String str, boolean z) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setBooleanVal(str, z);
        }
    }

    public void setNvsFloatValue(String str, float f) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setFloatVal(str, (double) f);
        }
    }

    public void setNvsIntValue(String str, int i) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setIntVal(str, i);
        }
    }

    public void setNvsMenuVal(String str, String str2) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setMenuVal(str, str2);
        }
    }

    public void setNvsStringValue(String str, String str2) {
        NvsEffect nvsEffect = this.mEffect;
        if (nvsEffect != null) {
            nvsEffect.setStringVal(str, str2);
        }
    }

    public void setRational(NveRational nveRational) {
        this.mNveRational = nveRational;
    }

    public void setStringValue(String str, String str2) {
        this.mParamsMap.put(str, new NveFxParam("string", str, str2));
        setNvsStringValue(str, str2);
    }

    public void setUuid(String str) {
        this.mUuid = str;
    }
}
