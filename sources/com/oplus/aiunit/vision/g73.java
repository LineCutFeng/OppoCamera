package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.a;
import com.oplus.gallery.timelinepage.slotcarouse.SourceType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarouselSource.kt */
/* loaded from: classes10.dex */
public final class g73 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4445a;
    public final int b;
    public final a.e c;
    public final int d;
    public final SourceType e;
    public final qlc f;
    public final long g;
    public final boolean h;

    public g73(int i, int i2, a.e eVar, int i3, SourceType sourceType, qlc qlc, long j, boolean z) {
        Intrinsics.checkNotNullParameter(eVar, "timeThumbnailTask");
        Intrinsics.checkNotNullParameter(sourceType, "type");
        this.f4445a = i;
        this.b = i2;
        this.c = eVar;
        this.d = i3;
        this.e = sourceType;
        this.f = qlc;
        this.g = j;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        g73 g73;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof g73) && this.f4445a == (g73 = (g73) obj).f4445a && this.b == g73.b && Intrinsics.areEqual(this.c, g73.c) && this.d == g73.d && this.e == g73.e && Intrinsics.areEqual(this.f, g73.f) && this.g == g73.g && this.h == g73.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f4445a) * 31, 31);
        int hashCode = (this.e.hashCode() + l65.a(this.d, (this.c.hashCode() + a2) * 31, 31)) * 31;
        qlc qlc = this.f;
        if (qlc == null) {
            i = 0;
        } else {
            i = qlc.hashCode();
        }
        return Boolean.hashCode(this.h) + u8b.a(this.g, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CarouselSource[id:");
        sb.append(this.f4445a);
        sb.append(" cardIndex:");
        sb.append(this.b);
        sb.append(" type:");
        sb.append(this.e);
        sb.append(" playTimeMs:");
        sb.append(this.g);
        sb.append(" withAnimation:");
        return lg2.c(sb, this.h, ']');
    }
}
