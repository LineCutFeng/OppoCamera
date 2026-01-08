package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkEditingVM.kt */
/* loaded from: classes10.dex */
public final class jqi {

    /* renamed from: a  reason: collision with root package name */
    public final int f6005a;
    public final Function0<Unit> b;

    public jqi(int i, qpe qpe) {
        Intrinsics.checkNotNullParameter(qpe, "onFinish");
        this.f6005a = i;
        this.b = qpe;
    }

    public final boolean equals(Object obj) {
        jqi jqi;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jqi) && this.f6005a == (jqi = (jqi) obj).f6005a && Intrinsics.areEqual(this.b, jqi.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f6005a) * 31);
    }

    public final String toString() {
        return "RemoveWatermarkArg(strategyID=" + this.f6005a + ", onFinish=" + this.b + ')';
    }
}
