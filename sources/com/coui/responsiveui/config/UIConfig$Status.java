package com.coui.responsiveui.config;

/* loaded from: classes5.dex */
public enum UIConfig$Status {
    FOLD("fd"),
    UNFOLDING("fding"),
    UNFOLD("ufd"),
    UNKNOWN("unknown");
    
    private String mName;

    UIConfig$Status(String str) {
        this.mName = str;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return this.mName;
    }
}
