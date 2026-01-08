package com.oplus.tbluniformeditor.meicam.effect;

/* loaded from: classes12.dex */
public class NveFxParam {
    public static final String NVE_PARAM_TYPE_BOOLEAN = "boolean";
    public static final String NVE_PARAM_TYPE_FLOAT = "float";
    public static final String NVE_PARAM_TYPE_INT = "int";
    public static final String NVE_PARAM_TYPE_MENU = "menu";
    public static final String NVE_PARAM_TYPE_OBJECT = "object";
    public static final String NVE_PARAM_TYPE_STRING = "string";
    private String mKey;
    private String mType;
    private Object mValue;

    public NveFxParam(String str, String str2, Object obj) {
        this.mType = str;
        this.mKey = str2;
        this.mValue = obj;
    }

    public String getKey() {
        return this.mKey;
    }

    public String getType() {
        return this.mType;
    }

    public Object getValue() {
        return this.mValue;
    }

    public void setKey(String str) {
        this.mKey = str;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setValue(Object obj) {
        this.mValue = obj;
    }
}
