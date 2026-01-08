package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.Rational;
import android.util.Size;
import com.meicam.sdk.NvsStreamingContext;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvInfo.kt */
/* loaded from: classes10.dex */
public final class fgn {

    /* renamed from: a  reason: collision with root package name */
    public final long f4127a;
    public final Size b;
    public final int c;
    public final Rational d;
    public final int e;
    public final int f;
    public final int g;
    public final ColorSpace h;
    public final ColorSpace i;
    public final Rational j;

    public fgn(long j, Size size, int i, Rational rational, int i2, int i3, int i4, ColorSpace colorSpace, ColorSpace colorSpace2, Rational rational2) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(rational, NvsStreamingContext.COMPILE_FPS);
        Intrinsics.checkNotNullParameter(colorSpace, "videoColorSpace");
        Intrinsics.checkNotNullParameter(colorSpace2, "displayColorSpace");
        Intrinsics.checkNotNullParameter(rational2, "pixelAspectRatio");
        this.f4127a = j;
        this.b = size;
        this.c = i;
        this.d = rational;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = colorSpace;
        this.i = colorSpace2;
        this.j = rational2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fgn)) {
            return false;
        }
        fgn fgn = (fgn) obj;
        if (this.f4127a == fgn.f4127a && Intrinsics.areEqual(this.b, fgn.b) && this.c == fgn.c && Intrinsics.areEqual(this.d, fgn.d) && this.e == fgn.e && this.f == fgn.f && this.g == fgn.g && Intrinsics.areEqual(this.h, fgn.h) && Intrinsics.areEqual(this.i, fgn.i) && Intrinsics.areEqual(this.j, fgn.j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int a2 = l65.a(this.c, (hashCode + (Long.hashCode(this.f4127a) * 31)) * 31, 31);
        int a3 = l65.a(this.g, l65.a(this.f, l65.a(this.e, (this.d.hashCode() + a2) * 31, 31), 31), 31);
        int hashCode2 = this.i.hashCode();
        return this.j.hashCode() + ((hashCode2 + ((this.h.hashCode() + a3) * 31)) * 31);
    }

    public final String toString() {
        return "VideoInfo(durationUs=" + this.f4127a + ", size=" + this.b + ", rotation=" + this.c + ", fps=" + this.d + ", componentBitCount=" + this.e + ", videoCodecType=" + this.f + ", hdrType=" + this.g + ", videoColorSpace=" + this.h + ", displayColorSpace=" + this.i + ", pixelAspectRatio=" + this.j + ')';
    }

    public fgn() {
        this(0, new Size(0, 0), 0, new Rational(0, 0), 0, 0, 0, yk4.j(), yk4.j(), new Rational(0, 0));
    }
}
