package com.oplus.aiunit.vision;

/* compiled from: SaveDialogInfo.kt */
/* loaded from: classes10.dex */
public final class oaj {

    /* renamed from: a  reason: collision with root package name */
    public final int f7961a;
    public final int b;
    public final boolean c = false;

    public oaj(int i, int i2) {
        this.f7961a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        oaj oaj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof oaj) && this.f7961a == (oaj = (oaj) obj).f7961a && this.b == oaj.b && this.c == oaj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f7961a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveDialogInfo(titleId=");
        sb.append(this.f7961a);
        sb.append(", messageId=");
        sb.append(this.b);
        sb.append(", isNeedCheckBox=");
        return lg2.c(sb, this.c, ')');
    }
}
