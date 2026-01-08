package com.oplus.tbluniformeditor.meicam.bean;

import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsVideoResolution;
import com.oplus.aiunit.vision.kj1;

/* loaded from: classes12.dex */
public class NveResolution {
    private int mBitDepth;
    private int mImageHeight;
    private NveRational mImageRational;
    private int mImageWidth;

    public NveResolution copy() {
        NveResolution nveResolution = new NveResolution();
        nveResolution.mBitDepth = this.mBitDepth;
        nveResolution.mImageWidth = this.mImageWidth;
        nveResolution.mImageHeight = this.mImageHeight;
        nveResolution.mImageRational = new NveRational(this.mImageRational.getNum(), this.mImageRational.getDen());
        return nveResolution;
    }

    public int getBitDepth() {
        return this.mBitDepth;
    }

    public int getHeight() {
        return this.mImageHeight;
    }

    public NveRational getImageRational() {
        return this.mImageRational;
    }

    public NvsVideoResolution getNvsVideoResolution() {
        NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
        nvsVideoResolution.bitDepth = this.mBitDepth;
        nvsVideoResolution.imageHeight = this.mImageHeight;
        nvsVideoResolution.imageWidth = this.mImageWidth;
        nvsVideoResolution.imagePAR = new NvsRational(this.mImageRational.getNum(), this.mImageRational.getDen());
        return nvsVideoResolution;
    }

    public int getWidth() {
        return this.mImageWidth;
    }

    public void setBitDepth(int i) {
        this.mBitDepth = i;
    }

    public void setHeight(int i) {
        this.mImageHeight = i;
    }

    public void setImageRational(NveRational nveRational) {
        this.mImageRational = nveRational;
    }

    public void setWidth(int i) {
        this.mImageWidth = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NveResolution{mImageWidth=");
        sb.append(this.mImageWidth);
        sb.append(", mImageHeight=");
        sb.append(this.mImageHeight);
        sb.append(", mImageRational=");
        sb.append(this.mImageRational);
        sb.append(", mBitDepth=");
        return kj1.a(sb, this.mBitDepth, '}');
    }
}
