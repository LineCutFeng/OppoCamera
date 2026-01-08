package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSolutionState.kt */
/* loaded from: classes8.dex */
public final class qg4 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8979a;
    public final szk b;
    public final pg4 c;
    public final pg4 d;
    public final pg4 e;

    public qg4(boolean z, szk szk, pg4 pg4, pg4 pg42, pg4 pg43) {
        Intrinsics.checkNotNullParameter(szk, "solution");
        Intrinsics.checkNotNullParameter(pg4, "solutionContainerBgSizeRes");
        Intrinsics.checkNotNullParameter(pg42, "solutionContainerSelectedBgSizeRes");
        Intrinsics.checkNotNullParameter(pg43, "solutionIconSizeRes");
        this.f8979a = z;
        this.b = szk;
        this.c = pg4;
        this.d = pg42;
        this.e = pg43;
    }

    public final boolean equals(Object obj) {
        qg4 qg4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qg4) && this.f8979a == (qg4 = (qg4) obj).f8979a && Intrinsics.areEqual(this.b, qg4.b) && Intrinsics.areEqual(this.c, qg4.c) && Intrinsics.areEqual(this.d, qg4.d) && Intrinsics.areEqual(this.e, qg4.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (Boolean.hashCode(this.f8979a) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CollageSolutionState(isSelected=" + this.f8979a + ", solution=" + this.b + ", solutionContainerBgSizeRes=" + this.c + ", solutionContainerSelectedBgSizeRes=" + this.d + ", solutionIconSizeRes=" + this.e + ')';
    }
}
