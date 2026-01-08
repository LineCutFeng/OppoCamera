package com.oplus.linker.sdk.bean;

/* loaded from: classes11.dex */
public enum DisplayState {
    Unknown,
    DisplayConnected,
    DisplayDisConnected;
    
    public static final String DISPLAY_CONNECTED = "DisplayConnected";
    public static final String DISPLAY_DISCONNECTED = "DISPLAY_DISCONNECTED";

    public static DisplayState create(String str) {
        if (str.equalsIgnoreCase("DisplayConnected")) {
            return DisplayConnected;
        }
        if (str.equalsIgnoreCase("DISPLAY_DISCONNECTED")) {
            return DisplayDisConnected;
        }
        return Unknown;
    }

    public static DisplayState fromInt(int i) {
        if (i == 0) {
            return Unknown;
        }
        if (i == 1) {
            return DisplayConnected;
        }
        if (i != 2) {
            return Unknown;
        }
        return DisplayDisConnected;
    }
}
