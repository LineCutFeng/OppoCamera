package com.meicam.sdk;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public class NvsFontFamilySpan extends NvsCaptionSpan {
    private String fontFamily;

    public NvsFontFamilySpan(int i, int i2) {
        super("fontFamily", i, i2);
    }

    public String getFontFamily() {
        return this.fontFamily;
    }

    public void setFontFamily(String str) {
        this.fontFamily = str;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsFontFamilySpan{fontFamily='");
        return vdo.a(sb, this.fontFamily, "'}");
    }

    public NvsFontFamilySpan(int i, int i2, String str) {
        super("fontFamily", i, i2);
        this.fontFamily = str;
    }
}
