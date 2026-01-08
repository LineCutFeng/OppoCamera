package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CutVideoTask.kt */
/* loaded from: classes11.dex */
public final class wcj {

    /* renamed from: a  reason: collision with root package name */
    public final long f11652a;
    public final long b;
    public final float c;
    public int d;
    public final Size e;
    public final long f;
    public String g;
    public String h;
    public final int i;
    public Long j;
    public Long k;

    public wcj(long j, long j2, float f, int i, Size size, long j3, String str, String str2, int i2, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(size, "videoSize");
        Intrinsics.checkNotNullParameter(str, "location");
        Intrinsics.checkNotNullParameter(str2, "oPlusUserData");
        this.f11652a = j;
        this.b = j2;
        this.c = f;
        this.d = i;
        this.e = size;
        this.f = j3;
        this.g = str;
        this.h = str2;
        this.i = i2;
        this.j = l;
        this.k = l2;
    }

    public final float a() {
        return this.c;
    }

    public final Size b() {
        return this.e;
    }

    public final void c(Long l) {
        this.j = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wcj)) {
            return false;
        }
        wcj wcj = (wcj) obj;
        if (this.f11652a == wcj.f11652a && this.b == wcj.b && Float.compare(this.c, wcj.c) == 0 && this.d == wcj.d && Intrinsics.areEqual(this.e, wcj.e) && this.f == wcj.f && Intrinsics.areEqual(this.g, wcj.g) && Intrinsics.areEqual(this.h, wcj.h) && this.i == wcj.i && Intrinsics.areEqual(this.j, wcj.j) && Intrinsics.areEqual(this.k, wcj.k)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.i, nl.b(this.h, nl.b(this.g, u8b.a(this.f, (this.e.hashCode() + l65.a(this.d, ym4.a(this.c, u8b.a(this.b, Long.hashCode(this.f11652a) * 31, 31), 31), 31)) * 31, 31), 31), 31), 31);
        Long l = this.j;
        int i2 = 0;
        if (l == null) {
            i = 0;
        } else {
            i = l.hashCode();
        }
        int i3 = (a2 + i) * 31;
        Long l2 = this.k;
        if (l2 != null) {
            i2 = l2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "SaveVideoData(startTime=" + this.f11652a + ", endTime=" + this.b + ", fps=" + this.c + ", videoType=" + this.d + ", videoSize=" + this.e + ", createTimeStamp=" + this.f + ", location=" + this.g + ", oPlusUserData=" + this.h + ", bitrateGrade=" + this.i + ", customBitRate=" + this.j + ", oliveFeatureFlag=" + this.k + ')';
    }

    public /* synthetic */ wcj(long j, long j2, float f, int i, Size size, long j3, Long l, int i2) {
        this((i2 & 1) != 0 ? 0 : j, (i2 & 2) != 0 ? 0 : j2, f, i, (i2 & 16) != 0 ? new Size(0, 0) : size, (i2 & 32) != 0 ? 0 : j3, (i2 & 64) != 0 ? "" : null, (i2 & 128) != 0 ? "" : null, (i2 & 256) != 0 ? 2 : 0, null, (i2 & 1024) != 0 ? null : l);
    }
}
