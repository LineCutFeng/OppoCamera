package com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.meowai.client.InpaintClient;

/* loaded from: classes12.dex */
public class MeowaiInpaintClient implements IInpaintClient {
    private InpaintClient mClient;

    public MeowaiInpaintClient(Context context) {
        this.mClient = new InpaintClient(context);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient
    public void destroy() {
        this.mClient.destroy();
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient
    public Bitmap expandBitmap(Bitmap bitmap) {
        return this.mClient.expandBitmap(bitmap);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient
    public void init() {
        this.mClient.init();
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient
    public void processStageAsync(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, SegmentData segmentData, int i, PaintingCallback paintingCallback, Bitmap bitmap4, int i2, Boolean bool) {
        this.mClient.processStageAsync(bitmap, bitmap2, bitmap3, segmentData, i, paintingCallback, bitmap4, Integer.valueOf(i2), bool.booleanValue());
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient
    public void stopAsync() {
        this.mClient.stopAsync();
    }
}
