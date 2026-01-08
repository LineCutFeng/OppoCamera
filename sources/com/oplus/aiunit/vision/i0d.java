package com.oplus.aiunit.vision;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MicroVideo.kt */
/* loaded from: classes9.dex */
public final class i0d {

    /* renamed from: a  reason: collision with root package name */
    public String f5307a;
    public long b;
    public long c;
    public long d;
    public Long e;
    public Long f;

    public i0d() {
        this(0);
    }

    @Deprecated(message = "may cause oom", replaceWith = @ReplaceWith(expression = "advice use:OliveDecode.getVideoStream", imports = {}))
    public final ByteArrayInputStream a(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "livePhotoInputStream");
        return new ByteArrayInputStream(bx7.a(inputStream, this.b, (int) this.c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0d)) {
            return false;
        }
        i0d i0d = (i0d) obj;
        if (Intrinsics.areEqual(this.f5307a, i0d.f5307a) && this.b == i0d.b && this.c == i0d.c && this.d == i0d.d && Intrinsics.areEqual(this.e, i0d.e) && Intrinsics.areEqual(this.f, i0d.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f5307a;
        int i3 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = u8b.a(this.d, u8b.a(this.c, u8b.a(this.b, i * 31, 31), 31), 31);
        Long l = this.e;
        if (l == null) {
            i2 = 0;
        } else {
            i2 = l.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        Long l2 = this.f;
        if (l2 != null) {
            i3 = l2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "MicroVideo(\n            mime=" + ((Object) this.f5307a) + ", offset=" + this.b + ", length=" + this.c + ", realLength=" + this.d + ", videoStartUs=" + this.e + ", videoEndUs=" + this.f + "\n            )";
    }

    public i0d(int i) {
        this.f5307a = null;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = null;
        this.f = null;
    }
}
