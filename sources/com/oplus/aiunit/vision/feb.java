package com.oplus.aiunit.vision;

/* compiled from: KeepAliveUtil.kt */
/* loaded from: classes10.dex */
public final class feb {

    /* renamed from: a  reason: collision with root package name */
    public final int f4097a;
    public final int b;

    public feb(int i, int i2) {
        this.f4097a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        feb feb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof feb) && this.f4097a == (feb = (feb) obj).f4097a && this.b == feb.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f4097a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeepAliveConfig(jobId=");
        sb.append(this.f4097a);
        sb.append(", intervalMs=");
        return kj1.a(sb, this.b, ')');
    }
}
