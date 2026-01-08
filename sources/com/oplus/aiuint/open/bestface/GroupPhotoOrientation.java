package com.oplus.aiuint.open.bestface;

/* compiled from: GroupPhotoOrientation.kt */
/* loaded from: classes6.dex */
public enum GroupPhotoOrientation {
    UP(1),
    LEFT(2),
    DOWN(4),
    RIGHT(8),
    UNKNOWN(15);
    
    private final int value;

    GroupPhotoOrientation(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
