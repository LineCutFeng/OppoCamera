package com.heytap.synergy.sdk.bean;

/* loaded from: classes6.dex */
public enum DisplayState {
    ENUM_UNKNOWN,
    ENUM_DISPLAY_CONNECTED,
    ENUM_DISPLAY_DISCONNECTED;
    
    public static final String DISPLAY_CONNECTED = "DisplayConnected";
    public static final String DISPLAY_DISCONNECTED = "DISPLAY_DISCONNECTED";

    public static DisplayState create(String str) {
        if (str.equalsIgnoreCase("DisplayConnected")) {
            return ENUM_DISPLAY_CONNECTED;
        }
        if (str.equalsIgnoreCase("DISPLAY_DISCONNECTED")) {
            return ENUM_DISPLAY_DISCONNECTED;
        }
        return ENUM_UNKNOWN;
    }

    public static DisplayState fromInt(int i) {
        if (i == 0) {
            return ENUM_UNKNOWN;
        }
        if (i == 1) {
            return ENUM_DISPLAY_CONNECTED;
        }
        if (i != 2) {
            return ENUM_UNKNOWN;
        }
        return ENUM_DISPLAY_DISCONNECTED;
    }
}
