package com.oplus.tbluniformeditor.plugins.aibesttake.data;

/* loaded from: classes12.dex */
public class SourceInfo {
    private final int mInputSourceHeight;
    private final int mInputSourceWidth;
    private final int mInputTextureId;
    private final int mOutputSourceHeight;
    private final int mOutputSourceWidth;
    private final int mOutputTextureId;

    public SourceInfo(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mInputTextureId = i;
        this.mOutputTextureId = i4;
        this.mInputSourceWidth = i2;
        this.mInputSourceHeight = i3;
        this.mOutputSourceWidth = i5;
        this.mOutputSourceHeight = i6;
    }

    public int getInputSourceHeight() {
        return this.mInputSourceHeight;
    }

    public int getInputSourceWidth() {
        return this.mInputSourceWidth;
    }

    public int getInputTextureId() {
        return this.mInputTextureId;
    }

    public int getOutputSourceHeight() {
        return this.mOutputSourceHeight;
    }

    public int getOutputSourceWidth() {
        return this.mOutputSourceWidth;
    }

    public int getOutputTextureId() {
        return this.mOutputTextureId;
    }
}
