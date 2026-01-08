package com.oplus.tbluniformeditor.plugins.beauty.data;

import android.graphics.Bitmap;

/* loaded from: classes2.dex */
public class ArcSourceInfo {
    private int mInTexId = -1;
    private int mOutTexId = -1;
    private int mInSrcWidth = 0;
    private int mInSrcHeight = 0;
    private int mInThumbWidth = 0;
    private int mInThumbHeight = 0;
    private Bitmap mThumbBitmap = null;
    private Bitmap mInputBitmap = null;
    private Bitmap mOutputBitmap = null;

    public int getInSrcHeight() {
        return this.mInSrcHeight;
    }

    public int getInSrcWidth() {
        return this.mInSrcWidth;
    }

    public int getInTexId() {
        return this.mInTexId;
    }

    public int getInThumbHeight() {
        return this.mInThumbHeight;
    }

    public int getInThumbWidth() {
        return this.mInThumbWidth;
    }

    public Bitmap getInputBitmap() {
        return this.mInputBitmap;
    }

    public int getOutTexId() {
        return this.mOutTexId;
    }

    public Bitmap getOutputBitmap() {
        return this.mOutputBitmap;
    }

    public Bitmap getThumbBitmap() {
        return this.mThumbBitmap;
    }

    public void setInSrcHeight(int i) {
        this.mInSrcHeight = i;
    }

    public void setInSrcWidth(int i) {
        this.mInSrcWidth = i;
    }

    public void setInTexId(int i) {
        this.mInTexId = i;
    }

    public void setInThumbHeight(int i) {
        this.mInThumbHeight = i;
    }

    public void setInThumbWidth(int i) {
        this.mInThumbWidth = i;
    }

    public void setInputBitmap(Bitmap bitmap) {
        this.mInputBitmap = bitmap;
    }

    public void setOutTexId(int i) {
        this.mOutTexId = i;
    }

    public void setOutputBitmap(Bitmap bitmap) {
        this.mOutputBitmap = bitmap;
    }

    public void setThumbBitmap(Bitmap bitmap) {
        this.mThumbBitmap = bitmap;
    }
}
