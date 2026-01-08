package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.PrivacyWatermarkStyle;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class c4i {

    /* renamed from: a  reason: collision with root package name */
    public final PrivacyWatermarkStyle f2642a;
    public final String b;
    public final String c;

    public c4i(PrivacyWatermarkStyle privacyWatermarkStyle, String str, String str2) {
        Intrinsics.checkNotNullParameter(privacyWatermarkStyle, TtmlNode.TAG_STYLE);
        this.f2642a = privacyWatermarkStyle;
        this.b = str;
        this.c = str2;
    }

    public static c4i a(c4i c4i, PrivacyWatermarkStyle privacyWatermarkStyle, String str, String str2, int i) {
        if ((i & 1) != 0) {
            privacyWatermarkStyle = c4i.f2642a;
        }
        if ((i & 2) != 0) {
            str = c4i.b;
        }
        if ((i & 4) != 0) {
            str2 = c4i.c;
        }
        Intrinsics.checkNotNullParameter(privacyWatermarkStyle, TtmlNode.TAG_STYLE);
        return new c4i(privacyWatermarkStyle, str, str2);
    }

    public final boolean equals(Object obj) {
        c4i c4i;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c4i) && this.f2642a == (c4i = (c4i) obj).f2642a && Intrinsics.areEqual(this.b, c4i.b) && Intrinsics.areEqual(this.c, c4i.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f2642a.hashCode() * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyWatermarkParams(style=");
        sb.append(this.f2642a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", customInfo=");
        return q15.a(sb, this.c, ')');
    }

    public c4i() {
        this(PrivacyWatermarkStyle.REGISTER, "", "");
    }
}
