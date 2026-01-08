package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoInfo.kt */
/* loaded from: classes11.dex */
public final class egn {

    /* renamed from: a  reason: collision with root package name */
    public final String f3678a;
    public final String b;
    public final int c;
    public final float d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final long j;
    public boolean k = true;
    public final boolean l;

    public egn(String str, String str2, int i, float f, int i2, int i3, float f2, int i4, int i5, long j, boolean z) {
        Intrinsics.checkNotNullParameter(str, "path");
        this.f3678a = str;
        this.b = str2;
        this.c = i;
        this.d = f;
        this.e = i2;
        this.f = i3;
        this.g = f2;
        this.h = i4;
        this.i = i5;
        this.j = j;
        this.l = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egn)) {
            return false;
        }
        egn egn = (egn) obj;
        if (Intrinsics.areEqual(this.f3678a, egn.f3678a) && Intrinsics.areEqual(this.b, egn.b) && this.c == egn.c && Float.compare(this.d, egn.d) == 0 && this.e == egn.e && this.f == egn.f && Float.compare(this.g, egn.g) == 0 && this.h == egn.h && this.i == egn.i && this.j == egn.j && this.k == egn.k && this.l == egn.l) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f3678a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Boolean.hashCode(this.l) + rd5.a(this.k, u8b.a(this.j, l65.a(this.i, l65.a(this.h, ym4.a(this.g, l65.a(this.f, l65.a(this.e, ym4.a(this.d, l65.a(this.c, (hashCode + i) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoInfo(path:");
        sb.append(this.f3678a);
        sb.append(",videoType:");
        sb.append(this.c);
        sb.append(",fps:");
        sb.append(this.d);
        sb.append(",width:");
        sb.append(this.e);
        sb.append(",height:");
        return kj1.a(sb, this.f, ')');
    }
}
