package com.meicam.sdk;

import com.oplus.aiunit.vision.tue;

/* loaded from: classes6.dex */
public class NvsBodyOpacitySpan extends NvsCaptionSpan {
    private float opacity;

    public NvsBodyOpacitySpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_BODY_OPACITY, i, i2);
    }

    public float getOpacity() {
        return this.opacity;
    }

    public void setOpacity(float f) {
        this.opacity = f;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsBodyOpacitySpan{opacity=");
        return tue.b(sb, this.opacity, '}');
    }

    public NvsBodyOpacitySpan(int i, int i2, float f) {
        super(NvsCaptionSpan.SPAN_TYPE_BODY_OPACITY, i, i2);
        this.opacity = f;
    }
}
