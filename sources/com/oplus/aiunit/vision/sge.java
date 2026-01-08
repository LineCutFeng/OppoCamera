package com.oplus.aiunit.vision;

import com.oplus.miragewindow.OplusCastScreenState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusCastScreenStateWrapper.kt */
/* loaded from: classes9.dex */
public final class sge {

    /* renamed from: a  reason: collision with root package name */
    public final OplusCastScreenState f9921a;
    public final int b;

    public sge(OplusCastScreenState oplusCastScreenState) {
        Intrinsics.checkNotNullParameter(oplusCastScreenState, "castScreenState");
        this.f9921a = oplusCastScreenState;
        this.b = oplusCastScreenState.castState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof sge) && Intrinsics.areEqual(this.f9921a, ((sge) obj).f9921a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9921a.hashCode();
    }

    public final String toString() {
        return "OplusCastScreenStateWrapper(castScreenState=" + this.f9921a + ')';
    }
}
