package com.meicam.sdk;

import com.oplus.aiunit.vision.lg2;

/* loaded from: classes6.dex */
public class NvsItalicSpan extends NvsCaptionSpan {
    private boolean isItalic;

    public NvsItalicSpan(int i, int i2) {
        super("italic", i, i2);
    }

    public boolean isItalic() {
        return this.isItalic;
    }

    public void setItalic(boolean z) {
        this.isItalic = z;
    }

    @Override // com.meicam.sdk.NvsCaptionSpan
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" NvsItalicSpan{isItalic=");
        return lg2.c(sb, this.isItalic, '}');
    }

    public NvsItalicSpan(int i, int i2, boolean z) {
        super("italic", i, i2);
        this.isItalic = z;
    }
}
