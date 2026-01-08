package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HdrVM.kt */
/* loaded from: classes10.dex */
public final class mo9 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7261a;
    public final Function1<Boolean, Unit> b;

    public mo9(int i, rpe rpe) {
        Intrinsics.checkNotNullParameter(rpe, "function");
        this.f7261a = i;
        this.b = rpe;
    }

    public final boolean equals(Object obj) {
        mo9 mo9;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mo9) && this.f7261a == (mo9 = (mo9) obj).f7261a && Intrinsics.areEqual(this.b, mo9.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f7261a) * 31);
    }

    public final String toString() {
        return "HdrCheckArg(strategyID=" + this.f7261a + ", function=" + this.b + ')';
    }
}
