package com.meicam.sdk;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes6.dex */
public class NvsOutlineWidthSpan extends NvsCaptionSpan {
    private float outlineWidth;

    public NvsOutlineWidthSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_WIDTH, i, i2);
    }

    public float getOutlineWidth() {
        return this.outlineWidth;
    }

    public void setOutlineWidth(float f) {
        this.outlineWidth = f;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsOutlineWidthSpan{outlineWidth=");
        return tue.b(sb, this.outlineWidth, '}');
    }

    public NvsOutlineWidthSpan(int i, int i2, float f) {
        super(NvsCaptionSpan.SPAN_TYPE_OUTLINE_WIDTH, i, i2);
        this.outlineWidth = f;
    }
}
