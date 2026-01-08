package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class lg5 {

    /* renamed from: a  reason: collision with root package name */
    public final int f6753a;
    public final boolean b;
    public final Function1<ng5, Unit> c;

    public /* synthetic */ lg5() {
        throw null;
    }

    public lg5(int i, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(function1, "function");
        this.f6753a = i;
        this.b = z;
        this.c = function1;
    }

    public final void a(LinkedHashMap linkedHashMap, ng5 ng5) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "map");
        Intrinsics.checkNotNullParameter(ng5, "result");
        this.c.invoke(ng5);
        linkedHashMap.remove(Integer.valueOf(this.f6753a));
    }

    public final boolean equals(Object obj) {
        lg5 lg5;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof lg5) && this.f6753a == (lg5 = (lg5) obj).f6753a && this.b == lg5.b && Intrinsics.areEqual(this.c, lg5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + rd5.a(this.b, Integer.hashCode(this.f6753a) * 31, 31);
    }

    public final String toString() {
        return "DetectingArg(strategyID=" + this.f6753a + ", isClickEnter=" + this.b + ", function=" + this.c + ')';
    }
}
