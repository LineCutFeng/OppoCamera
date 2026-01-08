package com.oplus.aiunit.vision;

/* compiled from: SelectionCountData.kt */
/* loaded from: classes10.dex */
public final class jsj {

    /* renamed from: a  reason: collision with root package name */
    public final int f6027a;
    public final int b;
    public final int c;

    public jsj(int i, int i2, int i3) {
        this.f6027a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        jsj jsj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jsj) && this.f6027a == (jsj = (jsj) obj).f6027a && this.b == jsj.b && this.c == jsj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f6027a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionCountData(selectedCount=");
        sb.append(this.f6027a);
        sb.append(", videoCount=");
        sb.append(this.b);
        sb.append(", photoCount=");
        return kj1.a(sb, this.c, ')');
    }
}
