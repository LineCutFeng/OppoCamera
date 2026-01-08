package com.meicam.sdk;

import com.oplus.aiunit.vision.lg2;

/* loaded from: classes6.dex */
public class NvsStrikeOutSpan extends NvsCaptionSpan {
    private boolean isStrikeOut;

    public NvsStrikeOutSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_STRIKEOUT, i, i2);
    }

    public boolean isStrikeOut() {
        return this.isStrikeOut;
    }

    public void setStrikeOut(boolean z) {
        this.isStrikeOut = z;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsStrikeOutSpan{isStrikeOut=");
        return lg2.c(sb, this.isStrikeOut, '}');
    }

    public NvsStrikeOutSpan(int i, int i2, boolean z) {
        super(NvsCaptionSpan.SPAN_TYPE_STRIKEOUT, i, i2);
        this.isStrikeOut = z;
    }
}
