package com.heytap.cloudkit.libsync.service;

/* loaded from: classes6.dex */
public enum CloudDownloadSubType {
    CLOUD_ID(0),
    URL(1);
    
    private final int type;

    CloudDownloadSubType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
