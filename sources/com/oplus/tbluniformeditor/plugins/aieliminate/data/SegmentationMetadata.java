package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import com.oplus.aiunit.eraser.data.SegmentData;
import java.util.List;

/* loaded from: classes12.dex */
public class SegmentationMetadata {
    private final SegmentData labels;
    private final List<SegmentationLayer> layers;

    public SegmentationMetadata(List<SegmentationLayer> list, SegmentData segmentData) {
        this.layers = list;
        this.labels = segmentData;
    }

    public SegmentData getLabels() {
        return this.labels;
    }

    public List<SegmentationLayer> getLayers() {
        return this.layers;
    }
}
