package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveVideoInfo.kt */
/* loaded from: classes10.dex */
public final class s6e {

    /* renamed from: a  reason: collision with root package name */
    public final long f9776a;
    public final Size b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final ColorSpace g;
    public final ColorSpace h;

    public s6e() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s6e)) {
            return false;
        }
        s6e s6e = (s6e) obj;
        if (this.f9776a == s6e.f9776a && Intrinsics.areEqual(this.b, s6e.b) && this.c == s6e.c && this.d == s6e.d && this.e == s6e.e && this.f == s6e.f && Intrinsics.areEqual(this.g, s6e.g) && Intrinsics.areEqual(this.h, s6e.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int a2 = l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, (hashCode + (Long.hashCode(this.f9776a) * 31)) * 31, 31), 31), 31), 31);
        return this.h.hashCode() + ((this.g.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "OliveVideoInfo(duration=" + this.f9776a + ", size=" + this.b + ", rotation=" + this.c + ", componentBitCount=" + this.d + ", videoCodecType=" + this.e + ", hdrType=" + this.f + ", videoColorSpace=" + this.g + ", displayColorSpace=" + this.h + ')';
    }

    public s6e(long j, Size size, int i, int i2, int i3, int i4, ColorSpace colorSpace, ColorSpace colorSpace2) {
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(colorSpace, "videoColorSpace");
        Intrinsics.checkNotNullParameter(colorSpace2, "displayColorSpace");
        this.f9776a = j;
        this.b = size;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = colorSpace;
        this.h = colorSpace2;
    }

    public /* synthetic */ s6e(int i) {
        this(0, new Size(0, 0), 0, 0, 0, 0, yk4.j(), yk4.j());
    }
}
