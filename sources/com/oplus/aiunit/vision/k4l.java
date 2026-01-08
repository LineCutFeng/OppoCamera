package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalBgColor;
import com.oplus.gallery.framework.abilities.watermark.file.SpringFestivalStyle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class k4l {

    /* renamed from: a  reason: collision with root package name */
    public final SpringFestivalStyle f6150a;
    public final SpringFestivalBgColor b;
    public final String c;

    public k4l() {
        this((SpringFestivalStyle) null, (String) null, 7);
    }

    public final boolean equals(Object obj) {
        k4l k4l;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k4l) && this.f6150a == (k4l = (k4l) obj).f6150a && this.b == k4l.b && Intrinsics.areEqual(this.c, k4l.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        SpringFestivalStyle springFestivalStyle = this.f6150a;
        if (springFestivalStyle == null) {
            i = 0;
        } else {
            i = springFestivalStyle.hashCode();
        }
        int i4 = i * 31;
        SpringFestivalBgColor springFestivalBgColor = this.b;
        if (springFestivalBgColor == null) {
            i2 = 0;
        } else {
            i2 = springFestivalBgColor.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        String str = this.c;
        if (str != null) {
            i3 = str.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpringFestivalParams(style=");
        sb.append(this.f6150a);
        sb.append(", bgColor=");
        sb.append(this.b);
        sb.append(", content=");
        return q15.a(sb, this.c, ')');
    }

    public k4l(SpringFestivalStyle springFestivalStyle, SpringFestivalBgColor springFestivalBgColor, String str) {
        this.f6150a = springFestivalStyle;
        this.b = springFestivalBgColor;
        this.c = str;
    }

    public /* synthetic */ k4l(SpringFestivalStyle springFestivalStyle, String str, int i) {
        this((i & 1) != 0 ? SpringFestivalStyle.GREETING : springFestivalStyle, (i & 2) != 0 ? SpringFestivalBgColor.RED : null, (i & 4) != 0 ? null : str);
    }
}
