package com.heytap.cloudkit.libsync.bean;

/* loaded from: classes6.dex */
public enum CloudDeviceType {
    PHONE(1),
    PAD(2),
    LARGE_FOLD(3),
    SMALL_FOLD(4);
    
    private final int type;

    CloudDeviceType(int i) {
        this.type = i;
    }

    public static CloudDeviceType getDeviceType(int i) {
        CloudDeviceType[] values = values();
        for (CloudDeviceType cloudDeviceType : values) {
            if (i == cloudDeviceType.type) {
                return cloudDeviceType;
            }
        }
        return PHONE;
    }

    public int getType() {
        return this.type;
    }
}
