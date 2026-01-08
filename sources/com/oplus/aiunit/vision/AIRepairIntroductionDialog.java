package com.oplus.aiunit.vision;

/* renamed from: com.oplus.aiunit.vision.if  reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class AIRepairIntroductionDialog {

    /* renamed from: a  reason: collision with root package name */
    public final int f5464a;
    public final int b;
    public final int c;
    public final int d;
    public boolean e;

    public AIRepairIntroductionDialog() {
        this(0, 0, 0, 0, false);
    }

    public final boolean equals(Object obj) {
        AIRepairIntroductionDialog ifVar;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AIRepairIntroductionDialog) && this.f5464a == (ifVar = (AIRepairIntroductionDialog) obj).f5464a && this.b == ifVar.b && this.c == ifVar.c && this.d == ifVar.d && this.e == ifVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f5464a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIRepairIntroductionViewData(iconResID=");
        sb.append(this.f5464a);
        sb.append(", titleResID=");
        sb.append(this.b);
        sb.append(", descriptionResID=");
        sb.append(this.c);
        sb.append(", rawResId=");
        sb.append(this.d);
        sb.append(", needPlayAnim=");
        return lg2.c(sb, this.e, ')');
    }

    public AIRepairIntroductionDialog(int i, int i2, int i3, int i4, boolean z) {
        this.f5464a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = z;
    }
}
