package com.meicam.sdk;

import com.oplus.aiunit.vision.lg2;

/* loaded from: classes6.dex */
public class NvsUnderlineSpan extends NvsCaptionSpan {
    private boolean isUnderline;

    public NvsUnderlineSpan(int i, int i2) {
        super("underline", i, i2);
    }

    public boolean isUnderline() {
        return this.isUnderline;
    }

    public void setUnderline(boolean z) {
        this.isUnderline = z;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsUnderlineSpan{isUnderline=");
        return lg2.c(sb, this.isUnderline, '}');
    }

    public NvsUnderlineSpan(int i, int i2, boolean z) {
        super("underline", i, i2);
        this.isUnderline = z;
    }
}
