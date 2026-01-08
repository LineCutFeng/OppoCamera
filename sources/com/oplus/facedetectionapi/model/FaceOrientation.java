package com.oplus.facedetectionapi.model;

/* loaded from: classes5.dex */
public enum FaceOrientation {
    UP(1),
    LEFT(2),
    DOWN(4),
    RIGHT(8),
    UNKNOWN(15);
    
    final int nativeInt;

    FaceOrientation(int i) {
        this.nativeInt = i;
    }

    public int getValue() {
        return this.nativeInt;
    }
}
