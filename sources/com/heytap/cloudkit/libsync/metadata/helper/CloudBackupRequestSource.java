package com.heytap.cloudkit.libsync.metadata.helper;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public enum CloudBackupRequestSource {
    DATA_CHANGE("dataChange"),
    MANUAL("manual"),
    OTHERS("others");
    
    private String type;

    CloudBackupRequestSource(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return vdo.a(new StringBuilder("CloudBackupRequestSource{type='"), this.type, "'}");
    }
}
