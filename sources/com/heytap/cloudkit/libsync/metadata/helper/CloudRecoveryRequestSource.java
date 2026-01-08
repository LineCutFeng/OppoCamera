package com.heytap.cloudkit.libsync.metadata.helper;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public enum CloudRecoveryRequestSource {
    PUSH("push"),
    MANUAL("manual"),
    START_APP("startApp"),
    NEED_FETCH("needFetch"),
    PUSH_FULL_RECOVERY("pushFullRecovery"),
    OTHERS("others");
    
    private String type;

    CloudRecoveryRequestSource(String str) {
        this.type = str;
    }

    public String getType() {
        return this.type;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return vdo.a(new StringBuilder("CloudRecoveryRequestSource{type='"), this.type, "'}");
    }
}
