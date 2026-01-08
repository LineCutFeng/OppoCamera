package com.meicam.sdk;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public class NvsRendererIdSpan extends NvsCaptionSpan {
    private String rendererId;

    public NvsRendererIdSpan(int i, int i2) {
        super(NvsCaptionSpan.SPAN_TYPE_RENDER_ID, i, i2);
    }

    public String getRendererId() {
        return this.rendererId;
    }

    public void setRendererId(String str) {
        this.rendererId = str;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsRendererIdSpan{rendererId='");
        return vdo.a(sb, this.rendererId, "'}");
    }

    public NvsRendererIdSpan(int i, int i2, String str) {
        super(NvsCaptionSpan.SPAN_TYPE_RENDER_ID, i, i2);
        this.rendererId = str;
    }
}
