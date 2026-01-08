package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.graphics.Bitmap;

/* loaded from: classes4.dex */
public class SourceInfo {
    private Bitmap mCaptureBitmap;
    private Bitmap mDstBitmap;
    private Bitmap mDstGainBitmap;
    private Bitmap mSrcBitmap;
    private Bitmap mSrcGainBitmap;

    public Bitmap getCaptureBitmap() {
        return this.mCaptureBitmap;
    }

    public Bitmap getDstBitmap() {
        return this.mDstBitmap;
    }

    public Bitmap getDstGainBitmap() {
        return this.mDstGainBitmap;
    }

    public Bitmap getSrcBitmap() {
        return this.mSrcBitmap;
    }

    public Bitmap getSrcGainBitmap() {
        return this.mSrcGainBitmap;
    }

    public void setCaptureBitmap(Bitmap bitmap) {
        this.mCaptureBitmap = bitmap;
    }

    public void setDstBitmap(Bitmap bitmap) {
        this.mDstBitmap = bitmap;
    }

    public void setDstGainBitmap(Bitmap bitmap) {
        this.mDstGainBitmap = bitmap;
    }

    public void setSrcBitmap(Bitmap bitmap) {
        this.mSrcBitmap = bitmap;
    }

    public void setSrcGainBitmap(Bitmap bitmap) {
        this.mSrcGainBitmap = bitmap;
    }
}
