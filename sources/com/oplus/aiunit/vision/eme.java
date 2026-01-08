package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputData.kt */
/* loaded from: classes11.dex */
public final class eme<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f3756a;
    public final String b;
    public final T c;

    public /* synthetic */ eme(int i, String str) {
        this(i, str, null);
    }

    public final boolean equals(Object obj) {
        eme eme;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof eme) && this.f3756a == (eme = (eme) obj).f3756a && Intrinsics.areEqual(this.b, eme.b) && Intrinsics.areEqual(this.c, eme.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f3756a) * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        T t = this.c;
        if (t != null) {
            i2 = t.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputData(resultCode=");
        sb.append(this.f3756a);
        sb.append(", resultMsg=");
        sb.append(this.b);
        sb.append(", resultData=");
        return hsd.a(sb, this.c, ')');
    }

    public eme(int i, String str, T t) {
        this.f3756a = i;
        this.b = str;
        this.c = t;
    }
}
