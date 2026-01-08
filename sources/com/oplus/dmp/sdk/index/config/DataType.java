package com.oplus.dmp.sdk.index.config;

import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;

/* loaded from: classes5.dex */
public enum DataType {
    DATA_TYPE_BYTE("byte"),
    DATA_TYPE_SHORT("short"),
    DATA_TYPE_INT("int"),
    DATA_TYPE_LONG(PluginConfig.XML_TAG_LONG),
    DATA_TYPE_BOOL("boolean"),
    DATA_TYPE_FLOAT("float"),
    DATA_TYPE_DOUBLE(PluginConfig.XML_TAG_DOUBLE),
    DATA_TYPE_STRING("string"),
    DATA_TYPE_ENUM_STRING("optString"),
    DATA_TYPE_BYTES("blob");
    
    private final String mName;

    DataType(String str) {
        this.mName = str;
    }

    public static DataType fromValue(String str) {
        DataType[] values = values();
        for (DataType dataType : values) {
            if (dataType.getName().equals(str)) {
                return dataType;
            }
        }
        return null;
    }

    public String getName() {
        return this.mName;
    }
}
