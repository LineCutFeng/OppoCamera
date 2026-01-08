package com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient;

import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.SegmentData;

/* loaded from: classes12.dex */
public interface IInpaintClient {
    void destroy();

    Bitmap expandBitmap(Bitmap bitmap);

    void init();

    void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, int i2, Boolean bool);

    void stopAsync();
}
