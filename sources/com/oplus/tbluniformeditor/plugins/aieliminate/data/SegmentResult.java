package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class SegmentResult {
    private final Bitmap mask;
    private final byte[] maskArray;
    private final SegmentationMetadata maskMetadata;

    public SegmentResult(Bitmap bitmap, byte[] bArr, SegmentationMetadata segmentationMetadata) {
        this.mask = bitmap;
        this.maskArray = bArr;
        this.maskMetadata = segmentationMetadata;
    }

    public int getLayersCapacity() {
        int i = 0;
        if (this.maskMetadata.getLayers().isEmpty()) {
            return 0;
        }
        for (SegmentationLayer segmentationLayer : this.maskMetadata.getLayers()) {
            if (segmentationLayer.getMaskFlag() > i) {
                i = segmentationLayer.getMaskFlag();
            }
        }
        return i + 1;
    }

    public Bitmap getMask() {
        return this.mask;
    }

    public byte[] getMaskArray() {
        return this.maskArray;
    }

    public SegmentationMetadata getMaskMetadata() {
        return this.maskMetadata;
    }
}
