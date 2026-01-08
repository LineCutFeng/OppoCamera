package com.oplus.tbluniformeditor.plugins.aieliminate.data;

/* loaded from: classes12.dex */
public class SegmentationLayer {
    private final int maskArea;
    private final int maskFlag;
    private final String tag;

    public SegmentationLayer(int i, int i2, String str) {
        this.maskArea = i;
        this.maskFlag = i2;
        this.tag = str;
    }

    public int getMaskArea() {
        return this.maskArea;
    }

    public int getMaskFlag() {
        return this.maskFlag;
    }

    public String getTag() {
        return this.tag;
    }

    public boolean isBackground() {
        if (this.maskFlag == 0) {
            return true;
        }
        return false;
    }

    public boolean isOutdoor() {
        return this.tag.startsWith("sky");
    }

    public boolean isPasserby() {
        return this.tag.startsWith("passerby");
    }

    public boolean isPerson() {
        return this.tag.startsWith("person");
    }
}
