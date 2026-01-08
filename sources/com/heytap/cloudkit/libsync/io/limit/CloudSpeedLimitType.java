package com.heytap.cloudkit.libsync.io.limit;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public enum CloudSpeedLimitType {
    APP("app"),
    SERVER("server");
    
    public final String type;

    CloudSpeedLimitType(String str) {
        this.type = str;
    }
}
