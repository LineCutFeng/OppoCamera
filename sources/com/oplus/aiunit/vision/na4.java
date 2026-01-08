package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.solutions.SolutionType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageFloatMenuItem.kt */
/* loaded from: classes8.dex */
public final class na4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7507a;
    public final qyc b;
    public final qlc c;
    public final SolutionType d;
    public final boolean e;
    public final int f;
    public final pa4 g;
    public final boolean h;
    public final boolean i;

    public na4(int i, qyc qyc, qlc qlc, SolutionType solutionType, boolean z, int i2, pa4 pa4, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(solutionType, "solutionType");
        Intrinsics.checkNotNullParameter(pa4, "downloadState");
        this.f7507a = i;
        this.b = qyc;
        this.c = qlc;
        this.d = solutionType;
        this.e = z;
        this.f = i2;
        this.g = pa4;
        this.h = z2;
        this.i = z3;
    }

    public final boolean equals(Object obj) {
        na4 na4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof na4) && this.f7507a == (na4 = (na4) obj).f7507a && Intrinsics.areEqual(this.b, na4.b) && Intrinsics.areEqual(this.c, na4.c) && this.d == na4.d && this.e == na4.e && this.f == na4.f && Intrinsics.areEqual(this.g, na4.g) && this.h == na4.h && this.i == na4.i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f7507a) * 31;
        int i2 = 0;
        qyc qyc = this.b;
        if (qyc == null) {
            i = 0;
        } else {
            i = qyc.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        qlc qlc = this.c;
        if (qlc != null) {
            i2 = qlc.hashCode();
        }
        return Boolean.hashCode(this.i) + rd5.a(this.h, (this.g.hashCode() + l65.a(this.f, rd5.a(this.e, (this.d.hashCode() + ((i3 + i2) * 31)) * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollageFloatMenuContext(selectedLayoutSlot=");
        sb.append(this.f7507a);
        sb.append(", metadata=");
        sb.append(this.b);
        sb.append(", mediaItem=");
        sb.append(this.c);
        sb.append(", solutionType=");
        sb.append(this.d);
        sb.append(", isPopout=");
        sb.append(this.e);
        sb.append(", popoutLivePhotoAssetSize=");
        sb.append(this.f);
        sb.append(", downloadState=");
        sb.append(this.g);
        sb.append(", isMotionPhoto=");
        sb.append(this.h);
        sb.append(", isMotionCollage=");
        return lg2.c(sb, this.i, ')');
    }
}
