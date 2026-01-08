package com.oplus.gallery.olivesdk.view;

/* JADX WARN: Init of enum ALL can be incorrect */
/* loaded from: classes9.dex */
public enum AnimateFlag {
    NONE(0),
    SCALE(1),
    ALPHA(2),
    ALL(r0.value | r1.value);
    
    private final int value;

    AnimateFlag(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public final boolean include(int i) {
        int i2 = this.value;
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }
}
