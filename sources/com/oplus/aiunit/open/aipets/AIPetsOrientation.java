package com.oplus.aiunit.open.aipets;

/* loaded from: classes7.dex */
public enum AIPetsOrientation {
    UP(1),
    LEFT(2),
    DOWN(4),
    RIGHT(8),
    UNKNOWN(15);
    
    private final int value;

    AIPetsOrientation(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
