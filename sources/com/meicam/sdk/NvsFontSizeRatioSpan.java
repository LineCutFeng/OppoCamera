package com.meicam.sdk;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes6.dex */
public class NvsFontSizeRatioSpan extends NvsCaptionSpan {
    private float fontSizeRatio;

    public NvsFontSizeRatioSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_SIZE_RATIO, i, i2);
    }

    public float getFontSizeRatio() {
        return this.fontSizeRatio;
    }

    public void setFontSizeRatio(float f) {
        this.fontSizeRatio = f;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsFontSizeRatioSpan{fontSizeRatio=");
        return tue.b(sb, this.fontSizeRatio, '}');
    }

    public NvsFontSizeRatioSpan(int i, int i2, float f) {
        super(NvsCaptionSpan.SPAN_TYPE_FONT_SIZE_RATIO, i, i2);
        this.fontSizeRatio = f;
    }
}
