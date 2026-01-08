package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPosition;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkTextSize;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class nwn {

    /* renamed from: a  reason: collision with root package name */
    public final WatermarkPattern f7819a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final WatermarkTextSize e;
    public final WatermarkPosition f;
    public final RectF g;
    public final int h;
    public final double i;
    public final double j;
    public final boolean k;

    public nwn() {
        this((WatermarkPattern) null, false, false, false, (WatermarkTextSize) null, (WatermarkPosition) null, (RectF) null, 0, 0.0d, 0.0d, 2047);
    }

    public static nwn a(nwn nwn, WatermarkPattern watermarkPattern, boolean z, boolean z2, boolean z3, WatermarkTextSize watermarkTextSize, WatermarkPosition watermarkPosition, RectF rectF, int i, double d, double d2, int i2) {
        WatermarkPattern watermarkPattern2 = (i2 & 1) != 0 ? nwn.f7819a : watermarkPattern;
        boolean z4 = (i2 & 2) != 0 ? nwn.b : z;
        boolean z5 = (i2 & 4) != 0 ? nwn.c : z2;
        boolean z6 = (i2 & 8) != 0 ? nwn.d : z3;
        WatermarkTextSize watermarkTextSize2 = (i2 & 16) != 0 ? nwn.e : watermarkTextSize;
        WatermarkPosition watermarkPosition2 = (i2 & 32) != 0 ? nwn.f : watermarkPosition;
        RectF rectF2 = (i2 & 64) != 0 ? nwn.g : rectF;
        int i3 = (i2 & 128) != 0 ? nwn.h : i;
        double d3 = (i2 & 256) != 0 ? nwn.i : d;
        double d4 = (i2 & 512) != 0 ? nwn.j : d2;
        boolean z7 = (i2 & 1024) != 0 ? nwn.k : false;
        Intrinsics.checkNotNullParameter(watermarkPattern2, "pattern");
        Intrinsics.checkNotNullParameter(watermarkTextSize2, "textSize");
        Intrinsics.checkNotNullParameter(watermarkPosition2, "position");
        Intrinsics.checkNotNullParameter(rectF2, "displayRect");
        return new nwn(watermarkPattern2, z4, z5, z6, watermarkTextSize2, watermarkPosition2, rectF2, i3, d3, d4, z7);
    }

    public final WatermarkPattern b() {
        return this.f7819a;
    }

    public final boolean equals(Object obj) {
        nwn nwn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nwn) && this.f7819a == (nwn = (nwn) obj).f7819a && this.b == nwn.b && this.c == nwn.c && this.d == nwn.d && this.e == nwn.e && this.f == nwn.f && Intrinsics.areEqual(this.g, nwn.g) && this.h == nwn.h && Double.compare(this.i, nwn.i) == 0 && Double.compare(this.j, nwn.j) == 0 && this.k == nwn.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, this.f7819a.hashCode() * 31, 31), 31), 31);
        int hashCode = this.f.hashCode();
        int hashCode2 = this.g.hashCode();
        return Boolean.hashCode(this.k) + k3f.a(this.j, k3f.a(this.i, l65.a(this.h, (hashCode2 + ((hashCode + ((this.e.hashCode() + a2) * 31)) * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkParams(pattern=");
        sb.append(this.f7819a);
        sb.append(", showDevice=");
        sb.append(this.b);
        sb.append(", showLocation=");
        sb.append(this.c);
        sb.append(", showTime=");
        sb.append(this.d);
        sb.append(", textSize=");
        sb.append(this.e);
        sb.append(", position=");
        sb.append(this.f);
        sb.append(", displayRect=");
        sb.append(this.g);
        sb.append(", rotation=");
        sb.append(this.h);
        sb.append(", latitude=");
        sb.append(this.i);
        sb.append(", longitude=");
        sb.append(this.j);
        sb.append(", isGrayImage=");
        return lg2.c(sb, this.k, ')');
    }

    public nwn(WatermarkPattern watermarkPattern, boolean z, boolean z2, boolean z3, WatermarkTextSize watermarkTextSize, WatermarkPosition watermarkPosition, RectF rectF, int i, double d, double d2, boolean z4) {
        Intrinsics.checkNotNullParameter(watermarkPattern, "pattern");
        Intrinsics.checkNotNullParameter(watermarkTextSize, "textSize");
        Intrinsics.checkNotNullParameter(watermarkPosition, "position");
        Intrinsics.checkNotNullParameter(rectF, "displayRect");
        this.f7819a = watermarkPattern;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = watermarkTextSize;
        this.f = watermarkPosition;
        this.g = rectF;
        this.h = i;
        this.i = d;
        this.j = d2;
        this.k = z4;
    }

    public /* synthetic */ nwn(WatermarkPattern watermarkPattern, boolean z, boolean z2, boolean z3, WatermarkTextSize watermarkTextSize, WatermarkPosition watermarkPosition, RectF rectF, int i, double d, double d2, int i2) {
        this((i2 & 1) != 0 ? WatermarkPattern.PATTERN_NORMAL : watermarkPattern, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? false : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? WatermarkTextSize.SMALL : watermarkTextSize, (i2 & 32) != 0 ? WatermarkPosition.BOTTOM : watermarkPosition, (i2 & 64) != 0 ? new RectF(0.0f, 0.0f, 0.0f, 0.0f) : rectF, (i2 & 128) == 0 ? i : 0, (i2 & 256) != 0 ? 0.0d : d, (i2 & 512) == 0 ? d2 : 0.0d, false);
    }
}
