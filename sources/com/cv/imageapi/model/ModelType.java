package com.cv.imageapi.model;

/* loaded from: classes5.dex */
public enum ModelType {
    GALLERY(0),
    IQA(1),
    SA(2);
    
    final int value;

    ModelType(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
