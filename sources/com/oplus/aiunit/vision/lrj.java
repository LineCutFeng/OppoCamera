package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotMenuActionExportCShotRule.kt */
/* loaded from: classes8.dex */
public final class lrj {

    /* renamed from: a  reason: collision with root package name */
    public final int f6889a;
    public final String b;
    public final long c;

    public lrj(int i, String str, long j) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f6889a = i;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        lrj lrj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof lrj) && this.f6889a == (lrj = (lrj) obj).f6889a && Intrinsics.areEqual(this.b, lrj.b) && this.c == lrj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + nl.b(this.b, Integer.hashCode(this.f6889a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectedItem(mediaID=");
        sb.append(this.f6889a);
        sb.append(", filePath=");
        sb.append(this.b);
        sb.append(", tagFlags=");
        return mu7.a(sb, this.c, ')');
    }
}
