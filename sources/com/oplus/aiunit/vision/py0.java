package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationControl.kt */
/* loaded from: classes10.dex */
public final class py0 {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super tx0, Unit> f8738a;
    public Function1<? super tx0, Unit> b;
    public Function1<? super tx0, Unit> c;
    public final Function3<? super tx0, ? super Float, ? super Float, Unit> d;

    public py0() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py0)) {
            return false;
        }
        py0 py0 = (py0) obj;
        if (Intrinsics.areEqual(this.f8738a, py0.f8738a) && Intrinsics.areEqual(this.b, py0.b) && Intrinsics.areEqual(this.c, py0.c) && Intrinsics.areEqual(this.d, py0.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f8738a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AnimationUpdateCallbacks(onAnimationStart=" + this.f8738a + ", onAnimationUpdated=" + this.b + ", onAnimationEnd=" + this.c + ", onScrollBlocked=" + this.d + ')';
    }

    public py0(Object obj) {
        ly0 ly0 = ly0.INSTANCE;
        my0 my0 = my0.INSTANCE;
        ny0 ny0 = ny0.INSTANCE;
        oy0 oy0 = oy0.INSTANCE;
        Intrinsics.checkNotNullParameter(ly0, "onAnimationStart");
        Intrinsics.checkNotNullParameter(my0, "onAnimationUpdated");
        Intrinsics.checkNotNullParameter(ny0, "onAnimationEnd");
        Intrinsics.checkNotNullParameter(oy0, "onScrollBlocked");
        this.f8738a = ly0;
        this.b = my0;
        this.c = ny0;
        this.d = oy0;
    }
}
