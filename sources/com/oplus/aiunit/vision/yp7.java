package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class yp7 {

    /* renamed from: a  reason: collision with root package name */
    public final long f12656a;
    public final String b;
    public final Long c;
    public final Long d;

    public yp7(long j, String str, Long l, Long l2) {
        this.f12656a = j;
        this.b = str;
        this.c = l;
        this.d = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp7)) {
            return false;
        }
        yp7 yp7 = (yp7) obj;
        if (this.f12656a == yp7.f12656a && Intrinsics.areEqual(this.b, yp7.b) && Intrinsics.areEqual(this.c, yp7.c) && Intrinsics.areEqual(this.d, yp7.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = Long.hashCode(this.f12656a) * 31;
        int i3 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        Long l = this.c;
        if (l == null) {
            i2 = 0;
        } else {
            i2 = l.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Long l2 = this.d;
        if (l2 != null) {
            i3 = l2.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "FastCShotImageInfo(mediaId=" + this.f12656a + ", filePath=" + this.b + ", tagFlags=" + this.c + ", dateTaken=" + this.d + ')';
    }
}
