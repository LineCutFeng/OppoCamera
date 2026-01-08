package com.oplus.tbluniformeditor.plugins.imagereplace.data;

/* loaded from: classes3.dex */
public class SourceInfo {
    private final int mInputTextureId;
    private final int mOutputTextureHeight;
    private final int mOutputTextureId;
    private final int mOutputTextureWidth;
    private int mInputGainId = -1;
    private int mOutputGainId = -1;
    private int mOutputGainWidth = -1;
    private int mOutputGainHeight = -1;

    public SourceInfo(int i, int i2, int i3, int i4) {
        this.mInputTextureId = i;
        this.mOutputTextureId = i2;
        this.mOutputTextureWidth = i3;
        this.mOutputTextureHeight = i4;
    }

    public int getInputGainId() {
        return this.mInputGainId;
    }

    public int getInputSource() {
        return this.mInputTextureId;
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
        return this.mOutputTextureHeight;
    }

    public int getOutputSourceWidth() {
        return this.mOutputTextureWidth;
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
