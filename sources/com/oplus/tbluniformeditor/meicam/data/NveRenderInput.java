package com.oplus.tbluniformeditor.meicam.data;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.meicam.bean.NveSize;

/* loaded from: classes12.dex */
public class NveRenderInput extends NveRenderConfig {
    private Bitmap mBitmap;
    private boolean mIsMirror;
    private int mOrientation;
    private int mPixelFormat;
    private int mRenderMode;
    private int mRotation;
    private NveSize mSize;
    private int mTextureId = -1;
    private int mTextureOrientation;
    private int mTextureType;

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getPixelFormat() {
        return this.mPixelFormat;
    }

    public int getRenderMode() {
        return this.mRenderMode;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public NveSize getSize() {
        if (this.mSize == null) {
            this.mSize = new NveSize();
        }
        return this.mSize;
    }

    public int getTextureId() {
        return this.mTextureId;
    }

    public int getTextureOrientation() {
        return this.mTextureOrientation;
    }

    public int getTextureType() {
        return this.mTextureType;
    }

    public boolean isMirror() {
        return this.mIsMirror;
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    public void setMirror(boolean z) {
        this.mIsMirror = z;
    }

    public void setOrientation(int i) {
        this.mOrientation = i;
    }

    public void setPixelFormat(int i) {
        this.mPixelFormat = i;
    }

    public void setRenderMode(int i) {
        this.mRenderMode = i;
    }

    public void setRotation(int i) {
        this.mRotation = i;
    }

    public void setSize(NveSize nveSize) {
        this.mSize = nveSize;
    }

    public void setTextureId(int i) {
        this.mTextureId = i;
    }

    public void setTextureOrientation(int i) {
        this.mTextureOrientation = i;
    }

    public void setTextureType(int i) {
        this.mTextureType = i;
    }
}
