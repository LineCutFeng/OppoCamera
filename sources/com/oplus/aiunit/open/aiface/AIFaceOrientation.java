package com.oplus.aiunit.open.aiface;

/* loaded from: classes7.dex */
public enum AIFaceOrientation {
    UP(1),
    LEFT(2),
    DOWN(4),
    RIGHT(8),
    UNKNOWN(15);
    
    private final int value;

    AIFaceOrientation(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
