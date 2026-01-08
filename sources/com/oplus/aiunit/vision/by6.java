package com.oplus.aiunit.vision;

/* compiled from: EffectRange.kt */
/* loaded from: classes11.dex */
public final class by6 {

    /* renamed from: a  reason: collision with root package name */
    public long f2583a;
    public long b;

    public by6(long j, long j2) {
        this.f2583a = j;
        this.b = j2;
    }

    public final boolean a() {
        long j = this.b;
        if (j - this.f2583a < 100000 || j < 0) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EffectRange(inPoint = ");
        sb.append(this.f2583a);
        sb.append(", outPoint = ");
        return mu7.a(sb, this.b, ')');
    }
}
