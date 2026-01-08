package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: AlbumDataCache.kt */
/* loaded from: classes8.dex */
public final class gu2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4753a;
    public final String b;
    public boolean c;
    public IntRange d;
    public List<qlc> e;
    public int f;
    public int g;
    public int h;

    public gu2() {
        this(0, null, 255);
    }

    public final boolean equals(Object obj) {
        gu2 gu2;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof gu2) && this.f4753a == (gu2 = (gu2) obj).f4753a && Intrinsics.areEqual(this.b, gu2.b) && this.c == gu2.c && Intrinsics.areEqual(this.d, gu2.d) && Intrinsics.areEqual(this.e, gu2.e) && this.f == gu2.f && this.g == gu2.g && this.h == gu2.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.c, nl.b(this.b, Integer.hashCode(this.f4753a) * 31, 31), 31);
        return Integer.hashCode(this.h) + l65.a(this.g, l65.a(this.f, ra3.a(this.e, (this.d.hashCode() + a2) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheEntry(hashCode=");
        sb.append(hashCode());
        sb.append(", capacity=");
        sb.append(this.f4753a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", dataInitialized=");
        sb.append(this.c);
        sb.append(", range=");
        sb.append(this.d);
        sb.append(", items=");
        nd5.a(this.e, sb, ", totalCount=");
        sb.append(this.f);
        sb.append(", imageCount=");
        sb.append(this.g);
        sb.append(", videoCount=");
        return kj1.a(sb, this.h, ')');
    }

    public gu2(int i, String str, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        str = (i2 & 2) != 0 ? "" : str;
        ArrayList arrayList = null;
        IntRange empty = (i2 & 8) != 0 ? IntRange.Companion.getEMPTY() : null;
        arrayList = (i2 & 16) != 0 ? new ArrayList() : arrayList;
        int i3 = -1;
        int i4 = (i2 & 32) != 0 ? -1 : 0;
        int i5 = (i2 & 64) != 0 ? -1 : 0;
        i3 = (i2 & 128) == 0 ? 0 : i3;
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(empty, "range");
        Intrinsics.checkNotNullParameter(arrayList, "items");
        this.f4753a = i;
        this.b = str;
        this.c = false;
        this.d = empty;
        this.e = arrayList;
        this.f = i4;
        this.g = i5;
        this.h = i3;
    }
}
