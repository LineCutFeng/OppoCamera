package com.heytap.cloudkit.libsync.service;

/* loaded from: classes6.dex */
public enum CloudUrlRangeType {
    NOT(0),
    YES(1);
    
    private final int type;

    CloudUrlRangeType(int i) {
        this.type = i;
    }

    public int getType() {
        return this.type;
    }
}
