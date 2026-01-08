package com.oplus.aiunit.vision;

/* compiled from: CustomPictureManagerViewData.kt */
/* loaded from: classes11.dex */
public final class k15 {

    /* renamed from: a  reason: collision with root package name */
    public final int f6120a;
    public final int b;
    public final int c;

    public k15(int i, int i2, int i3) {
        this.f6120a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        k15 k15;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k15) && this.f6120a == (k15 = (k15) obj).f6120a && this.b == k15.b && this.c == k15.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f6120a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomPictureManagerViewData(mode=");
        sb.append(this.f6120a);
        sb.append(", recommendCount=");
        sb.append(this.b);
        sb.append(", customCount=");
        return kj1.a(sb, this.c, ')');
    }
}
