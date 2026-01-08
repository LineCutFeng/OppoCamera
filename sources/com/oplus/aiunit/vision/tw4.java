package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;

/* compiled from: CoverMediaEntry.kt */
/* loaded from: classes8.dex */
public final class tw4 extends jlc {
    @JvmField
    public int h;

    @Override // com.oplus.aiunit.vision.jlc, java.lang.Object
    public final String toString() {
        StringBuilder sb = new StringBuilder("CoverMediaEntry{mMediaId=");
        sb.append(this.f5943a);
        sb.append("mGalleryId=");
        sb.append(this.b);
        sb.append(", mMediaType=");
        sb.append(this.c);
        sb.append(", mDateTaken=");
        sb.append(this.d);
        sb.append(", mYear='");
        sb.append(this.f);
        sb.append("', mMonth='");
        sb.append(this.g);
        sb.append("', mCount=");
        return kj1.a(sb, this.h, '}');
    }
}
