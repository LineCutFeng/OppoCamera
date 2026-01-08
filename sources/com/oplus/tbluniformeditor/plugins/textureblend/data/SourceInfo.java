package com.oplus.tbluniformeditor.plugins.textureblend.data;

/* loaded from: classes3.dex */
public class SourceInfo {
    private final int mInputSourceHeight;
    private final int mInputSourceWidth;
    private final int mInputTextureId;
    private final int mOutputSourceHeight;
    private final int mOutputSourceWidth;
    private final int mOutputTextureId;
    private int mInputGainId = -1;
    private int mOutputGainId = -1;
    private int mOutputGainWidth = -1;
    private int mOutputGainHeight = -1;

    public SourceInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mInputTextureId = i;
        this.mOutputTextureId = i4;
        this.mInputSourceWidth = i2;
        this.mInputSourceHeight = i3;
        this.mOutputSourceWidth = i5;
        this.mOutputSourceHeight = i6;
    }

    public int getInputGainId() {
        return this.mInputGainId;
    }

    public int getInputSource() {
        return this.mInputTextureId;
    }

    public int getInputSourceHeight() {
        return this.mInputSourceHeight;
    }

    public int getInputSourceWidth() {
        return this.mInputSourceWidth;
    }

    public int getOutputGainHeight() {
        return this.mOutputGainHeight;
    }

    public int getOutputGainId() {
        return this.mOutputGainId;
    }

    public int getOutputGainWidth() {
        return this.mOutputGainWidth;
    }

    public int getOutputSource() {
        return this.mOutputTextureId;
    }

    public int getOutputSourceHeight() {
        return this.mOutputSourceHeight;
    }

    public int getOutputSourceWidth() {
        return this.mOutputSourceWidth;
    }

    public void setInputGainId(int i) {
        this.mInputGainId = i;
    }

    public void setOutputGainHeight(int i) {
        this.mOutputGainHeight = i;
    }

    public void setOutputGainId(int i) {
        this.mOutputGainId = i;
    }

    public void setOutputGainWidth(int i) {
        this.mOutputGainWidth = i;
    }
}
