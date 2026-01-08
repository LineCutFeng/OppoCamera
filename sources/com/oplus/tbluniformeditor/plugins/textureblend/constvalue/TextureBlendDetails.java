package com.oplus.tbluniformeditor.plugins.textureblend.constvalue;

/* loaded from: classes3.dex */
public class TextureBlendDetails {
    private int mOverlayTex;
    private int mSourceTex;
    private int mTextureH;
    private int mTextureW;
    private float mMixRatio = 1.0f;
    private boolean mIsPreMultiply = false;
    private boolean mIsSourceSingleChannel = false;

    public TextureBlendDetails(int i, int i2, int i3, int i4) {
        this.mSourceTex = i;
        this.mOverlayTex = i2;
        this.mTextureW = i3;
        this.mTextureH = i4;
    }

    public float getMixRatio() {
        return this.mMixRatio;
    }

    public int getOverlayTex() {
        return this.mOverlayTex;
    }

    public int getSourceTex() {
        return this.mSourceTex;
    }

    public int getTextureH() {
        return this.mTextureH;
    }

    public int getTextureW() {
        return this.mTextureW;
    }

    public boolean isPreMultiply() {
        return this.mIsPreMultiply;
    }

    public boolean isSourceSingleChannel() {
        return this.mIsSourceSingleChannel;
    }

    public void setMixRatio(float f) {
        this.mMixRatio = f;
    }

    public void setOverlayTex(int i) {
        this.mOverlayTex = i;
    }

    public void setPreMultiply(boolean z) {
        this.mIsPreMultiply = z;
    }

    public void setSourceSingleChannel(boolean z) {
        this.mIsSourceSingleChannel = z;
    }

    public void setSourceTex(int i) {
        this.mSourceTex = i;
    }

    public void setTextureH(int i) {
        this.mTextureH = i;
    }

    public void setTextureW(int i) {
        this.mTextureW = i;
    }
}
