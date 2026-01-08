package com.oplus.tbluniformeditor.meicam.data;

import com.oplus.tbluniformeditor.meicam.bean.NveSize;

/* loaded from: classes12.dex */
public class NveRenderOutput extends NveRenderConfig {
    private int mOutputCode;
    private NveSize mSize;
    private int mTextureId = -1;

    public int getOutputCode() {
        return this.mOutputCode;
    }

    public NveSize getSize() {
        return this.mSize;
    }

    public int getTextureId() {
        return this.mTextureId;
    }

    public void setOutputCode(int i) {
        this.mOutputCode = i;
    }

    public void setSize(NveSize nveSize) {
        this.mSize = nveSize;
    }

    public void setTextureId(int i) {
        this.mTextureId = i;
    }
}
