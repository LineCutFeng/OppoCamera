package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GuardResult.kt */
/* loaded from: classes7.dex */
public final class pg9<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f8494a;
    public final T b;

    public pg9(int i, T t) {
        this.f8494a = i;
        this.b = t;
    }

    public final boolean equals(Object obj) {
        pg9 pg9;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pg9) && this.f8494a == (pg9 = (pg9) obj).f8494a && Intrinsics.areEqual(this.b, pg9.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f8494a) * 31;
        T t = this.b;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GuardResult(resultCode=");
        sb.append(this.f8494a);
        sb.append(", result=");
        return hsd.a(sb, this.b, ')');
    }
}
