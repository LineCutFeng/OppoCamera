package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComponentVM.kt */
/* loaded from: classes10.dex */
public final class un4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f10893a;
    public final Function1<Boolean, Unit> b;

    public un4(int i, fpe fpe) {
        Intrinsics.checkNotNullParameter(fpe, "function");
        this.f10893a = i;
        this.b = fpe;
    }

    public final boolean equals(Object obj) {
        un4 un4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof un4) && this.f10893a == (un4 = (un4) obj).f10893a && Intrinsics.areEqual(this.b, un4.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f10893a) * 31);
    }

    public final String toString() {
        return "ComponentCheckArg(strategyID=" + this.f10893a + ", function=" + this.b + ')';
    }
}
