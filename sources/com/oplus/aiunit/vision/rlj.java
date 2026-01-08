package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchResultGridItemEntry.kt */
/* loaded from: classes10.dex */
public final class rlj {

    /* renamed from: a  reason: collision with root package name */
    public final int f9530a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public final long f;
    public final int g;
    public final boolean h;
    public final boolean i;
    public final int j;
    public final long k;

    public rlj(int i, int i2, int i3, long j, String str, long j2, int i4, boolean z, boolean z2, int i5, long j3) {
        Intrinsics.checkNotNullParameter(str, "durationText");
        this.f9530a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = str;
        this.f = j2;
        this.g = i4;
        this.h = z;
        this.i = z2;
        this.j = i5;
        this.k = j3;
    }

    public final boolean equals(Object obj) {
        rlj rlj;
        if ((obj instanceof rlj) && this.f9530a == (rlj = (rlj) obj).f9530a && this.b == rlj.b && this.c == rlj.c && this.d == rlj.d && Intrinsics.areEqual(this.e, rlj.e) && this.f == rlj.f && this.g == rlj.g && this.h == rlj.h && this.i == rlj.i && this.k == rlj.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.d;
        return (((((((int) (((long) nl.b(this.e, (((((((this.f9530a + 31) * 31) + this.b) * 31) + this.c) * 31) + ((int) (j ^ (j >>> 32)))) * 31, 31)) + this.f)) * 31) + this.g) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultGridItemEntry(id=");
        sb.append(this.f9530a);
        sb.append(", mediaId=");
        sb.append(this.b);
        sb.append(", idType=");
        sb.append(this.c);
        sb.append(", dateTaken=");
        sb.append(this.d);
        sb.append(", durationText=");
        sb.append(this.e);
        sb.append(", iconType=");
        sb.append(this.f);
        sb.append(", rotation=");
        sb.append(this.g);
        sb.append(", isFavorite=");
        sb.append(this.h);
        sb.append(", isDRM=");
        sb.append(this.i);
        sb.append(", localFileStatus=");
        sb.append(this.j);
        sb.append(", fileSize=");
        return mu7.a(sb, this.k, ')');
    }
}
