package com.oplus.tbluniformeditor.plugins.aihd.function;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public class AihdSourceInfo {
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
