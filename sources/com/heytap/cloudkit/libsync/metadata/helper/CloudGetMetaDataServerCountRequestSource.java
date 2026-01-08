package com.heytap.cloudkit.libsync.metadata.helper;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public enum CloudGetMetaDataServerCountRequestSource {
    HAS_DATA("hasData");
    
    private String type;

    CloudGetMetaDataServerCountRequestSource(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return vdo.a(new StringBuilder("CloudGetMetaDataServerCountRequestSource{type='"), this.type, "'}");
    }
}
