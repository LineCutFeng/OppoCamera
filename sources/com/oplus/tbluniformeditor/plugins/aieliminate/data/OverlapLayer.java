package com.oplus.tbluniformeditor.plugins.aieliminate.data;

/* loaded from: classes12.dex */
public class OverlapLayer {
    private final int overlapArea;
    private final float overlapAreaRatio;
    private final SegmentationLayer segmentationLayer;

    public OverlapLayer(SegmentationLayer segmentationLayer, int i, float f) {
        this.segmentationLayer = segmentationLayer;
        this.overlapArea = i;
        this.overlapAreaRatio = f;
    }

    public int getOverlapArea() {
        return this.overlapArea;
    }

    public float getOverlapAreaRatio() {
        return this.overlapAreaRatio;
    }

    public SegmentationLayer getSegmentationLayer() {
        return this.segmentationLayer;
    }
}
