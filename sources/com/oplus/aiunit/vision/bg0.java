package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortViewData.kt */
/* loaded from: classes8.dex */
public final class bg0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2347a;
    public final String b;
    public final int c;
    public int d;

    public bg0() {
        this(null, 0, 15);
    }

    public final boolean equals(Object obj) {
        bg0 bg0;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bg0) && this.f2347a == (bg0 = (bg0) obj).f2347a && Intrinsics.areEqual(this.b, bg0.b) && this.c == bg0.c && this.d == bg0.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f2347a) * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.d) + l65.a(this.c, (hashCode + i) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AlbumGroupSortInfo(groupId=");
        sb.append(this.f2347a);
        sb.append(", groupName=");
        sb.append(this.b);
        sb.append(", groupSort=");
        sb.append(this.c);
        sb.append(", groupDisplay=");
        return kj1.a(sb, this.d, ')');
    }

    public bg0(int i, String str, int i2, int i3) {
        this.f2347a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
    }

    public /* synthetic */ bg0(String str, int i, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : str, 0, 0);
    }
}
