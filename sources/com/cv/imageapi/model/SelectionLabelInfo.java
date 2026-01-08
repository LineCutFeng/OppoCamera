package com.cv.imageapi.model;

/* loaded from: classes5.dex */
public class SelectionLabelInfo {
    public boolean isBlackLabel;
    public boolean isMiddleLabel;
    public int labelID;
    public int topLabelID;

    public SelectionLabelInfo(int i, int i2, boolean z, boolean z2) {
        this.labelID = i;
        this.topLabelID = i2;
        this.isMiddleLabel = z;
        this.isBlackLabel = z2;
    }
}
