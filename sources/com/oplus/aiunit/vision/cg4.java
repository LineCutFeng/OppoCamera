package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y61;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageRatioData.kt */
/* loaded from: classes8.dex */
public final class cg4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2782a;
    public final boolean b;
    public final y61.a c;
    public final pg4 d;

    public /* synthetic */ cg4() {
        throw null;
    }

    public cg4(int i, boolean z, y61.a aVar, pg4 pg4) {
        Intrinsics.checkNotNullParameter(aVar, "aspectRatio");
        Intrinsics.checkNotNullParameter(pg4, "solutionImageSize");
        this.f2782a = i;
        this.b = z;
        this.c = aVar;
        this.d = pg4;
    }

    public final boolean equals(Object obj) {
        cg4 cg4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof cg4) && this.f2782a == (cg4 = (cg4) obj).f2782a && this.b == cg4.b && Intrinsics.areEqual(this.c, cg4.c) && Intrinsics.areEqual(this.d, cg4.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.b, Integer.hashCode(this.f2782a) * 31, 31);
        return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        return "CollageRatioData(iconRes=" + this.f2782a + ", isSelected=" + this.b + ", aspectRatio=" + this.c + ", solutionImageSize=" + this.d + ')';
    }
}
