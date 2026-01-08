package com.oplus.aiunit.vision;

/* compiled from: AbsScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class qza {

    /* renamed from: a  reason: collision with root package name */
    public final int f9220a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;

    public qza(int i, int i2, int i3, int i4) {
        boolean z;
        this.f9220a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        if (i3 - i <= 0 || i4 - i2 <= 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public final float a() {
        int i = this.f9220a;
        return (((float) (this.c - i)) / 2.0f) + ((float) i);
    }

    public final float b() {
        int i = this.b;
        return (((float) (this.d - i)) / 2.0f) + ((float) i);
    }

    public final boolean equals(Object obj) {
        qza qza;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qza) && this.f9220a == (qza = (qza) obj).f9220a && this.b == qza.b && this.c == qza.c && this.d == qza.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f9220a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableRect(left=");
        sb.append(this.f9220a);
        sb.append(", top=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", bottom=");
        return kj1.a(sb, this.d, ')');
    }
}
