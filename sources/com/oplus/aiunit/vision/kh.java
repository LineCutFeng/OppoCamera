package com.oplus.aiunit.vision;

/* compiled from: IAIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class kh {

    /* renamed from: a  reason: collision with root package name */
    public final int f6307a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public kh(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f6307a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
    }

    public final boolean equals(Object obj) {
        kh khVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof kh) && this.f6307a == (khVar = (kh) obj).f6307a && this.b == khVar.b && this.c == khVar.c && this.d == khVar.d && this.e == khVar.e && this.f == khVar.f && this.g == khVar.g && this.h == khVar.h && this.i == khVar.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f6307a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIUnitDownloadWord(titleResId=");
        sb.append(this.f6307a);
        sb.append(", updateDescResId=");
        sb.append(this.b);
        sb.append(", installDescResId=");
        sb.append(this.c);
        sb.append(", downloadRetryResId=");
        sb.append(this.d);
        sb.append(", installRetryResId=");
        sb.append(this.e);
        sb.append(", updatingResId=");
        sb.append(this.f);
        sb.append(", downloadingResId=");
        sb.append(this.g);
        sb.append(", updateFinishResId=");
        sb.append(this.h);
        sb.append(", downloadFinishResId=");
        return kj1.a(sb, this.i, ')');
    }
}
