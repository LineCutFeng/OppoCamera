package com.oplus.tbluniformeditor.plugins.aigraffiti;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class AIGraffitiSourceInfo {
    private Bitmap mDstBitmap;
    private Bitmap mSrcBitmap;

    public Bitmap getDstBitmap() {
        return this.mDstBitmap;
    }

    public Bitmap getSrcBitmap() {
        return this.mSrcBitmap;
    }

    public void setDstBitmap(Bitmap bitmap) {
        this.mDstBitmap = bitmap;
    }

    public void setSrcBitmap(Bitmap bitmap) {
        this.mSrcBitmap = bitmap;
    }
}
