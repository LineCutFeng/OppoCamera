package com.oplus.ocs.camera.ipuapi.process.watermark.result;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.lt1;
import com.oplus.ocs.ipu.watermark.beans.WatermarkBitmapHold;

/* loaded from: classes11.dex */
public class WatermarkProcessResult extends lt1 {
    private Bitmap mResultBitmap;
    private Bitmap mResultWatermarkBufferBitmap;
    private WatermarkBitmapHold mWatermarkBitmapHold;

    public Bitmap getResultBitmap() {
        return this.mResultBitmap;
    }

    public Bitmap getResultWatermarkBufferBitmap() {
        return this.mResultWatermarkBufferBitmap;
    }

    public WatermarkBitmapHold getWatermarkBitmapHold() {
        return this.mWatermarkBitmapHold;
    }

    public void setResultBitmap(Bitmap bitmap) {
        this.mResultBitmap = bitmap;
    }

    public void setResultWatermarkBufferBitmap(Bitmap bitmap) {
        this.mResultWatermarkBufferBitmap = bitmap;
    }

    public void setWatermarkBitmapHold(WatermarkBitmapHold watermarkBitmapHold) {
        this.mWatermarkBitmapHold = watermarkBitmapHold;
    }
}
