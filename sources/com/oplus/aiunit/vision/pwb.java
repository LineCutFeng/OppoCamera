package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParametricProjectDataHelper.kt */
/* loaded from: classes8.dex */
public final class pwb {

    /* renamed from: a  reason: collision with root package name */
    public final String f8720a;
    public final long b;

    public pwb(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f8720a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pwb)) {
            return false;
        }
        pwb pwb = (pwb) obj;
        if (Intrinsics.areEqual(this.f8720a, pwb.f8720a) && this.b == pwb.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f8720a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocalMediaInfo(filePath=");
        sb.append(this.f8720a);
        sb.append(", tagFlags=");
        return mu7.a(sb, this.b, ')');
    }
}
