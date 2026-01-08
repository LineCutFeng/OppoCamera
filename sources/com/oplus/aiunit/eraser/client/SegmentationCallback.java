package com.oplus.aiunit.eraser.client;

import com.oplus.aiunit.eraser.data.SegmentationResult;

/* loaded from: classes6.dex */
public interface SegmentationCallback {
    void onComplete(SegmentationResult segmentationResult);

    void onProgress(int i);
}
