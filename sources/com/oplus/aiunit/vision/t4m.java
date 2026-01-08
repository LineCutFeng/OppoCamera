package com.oplus.aiunit.vision;

/* compiled from: ThumbScaleUtil.kt */
/* loaded from: classes9.dex */
public final class t4m {

    /* renamed from: a  reason: collision with root package name */
    public final int f10213a;
    public final int b;

    public t4m(int i, int i2) {
        this.f10213a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        t4m t4m;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof t4m) && this.f10213a == (t4m = (t4m) obj).f10213a && this.b == t4m.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f10213a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbResult(width=");
        sb.append(this.f10213a);
        sb.append(", height=");
        return kj1.a(sb, this.b, ')');
    }
}
