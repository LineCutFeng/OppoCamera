package com.oplus.aiunit.vision;

/* compiled from: PrivacyInfoDetailData.kt */
/* loaded from: classes10.dex */
public final class cxh {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3036a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public cxh() {
        this(31);
    }

    public final boolean equals(Object obj) {
        cxh cxh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cxh) && this.f3036a == (cxh = (cxh) obj).f3036a && this.b == cxh.b && this.c == cxh.c && this.d == cxh.d && this.e == cxh.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f3036a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacyInfoInformationContentDetailData(showMyFeedback=");
        sb.append(this.f3036a);
        sb.append(", showInformationShareNotice=");
        sb.append(this.b);
        sb.append(", showInformationShareWithFunction=");
        sb.append(this.c);
        sb.append(", showInformationShareWithLocation=");
        sb.append(this.d);
        sb.append(", showMainTimelineTabButtonMyPhoto=");
        return lg2.c(sb, this.e, ')');
    }

    public cxh(int i) {
        boolean z = false;
        boolean z2 = (i & 1) != 0;
        boolean z3 = (i & 2) != 0;
        boolean z4 = (i & 4) != 0;
        boolean z5 = (i & 8) != 0;
        z = (i & 16) != 0 ? true : z;
        this.f3036a = z2;
        this.b = z3;
        this.c = z4;
        this.d = z5;
        this.e = z;
    }
}
