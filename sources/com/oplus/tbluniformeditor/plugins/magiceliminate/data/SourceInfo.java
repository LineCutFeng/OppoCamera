package com.oplus.tbluniformeditor.plugins.magiceliminate.data;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public class SourceInfo {
    private final Bitmap mInputBitmap;
    private final Bitmap mOutputBitmap;

    public SourceInfo(Bitmap bitmap, Bitmap bitmap2) {
        this.mInputBitmap = bitmap;
        this.mOutputBitmap = bitmap2;
    }

    public Bitmap getInputBitmap() {
        return this.mInputBitmap;
    }

    public Bitmap getOutputBitmap() {
        return this.mOutputBitmap;
    }
}
