package com.oplus.aiunit.vision;

/* compiled from: CardCaseCountSet.kt */
/* loaded from: classes8.dex */
public final class y53 {

    /* renamed from: a  reason: collision with root package name */
    public final int f12409a;
    public final int b;
    public final int c;
    public final int d;

    public y53(int i, int i2, int i3, int i4) {
        this.f12409a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        y53 y53;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y53) && this.f12409a == (y53 = (y53) obj).f12409a && this.b == y53.b && this.c == y53.c && this.d == y53.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f12409a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CardCaseCountSet(certificatesCount=");
        sb.append(this.f12409a);
        sb.append(", bankCardCount=");
        sb.append(this.b);
        sb.append(", billCount=");
        sb.append(this.c);
        sb.append(", healthCareCount=");
        return kj1.a(sb, this.d, ')');
    }
}
