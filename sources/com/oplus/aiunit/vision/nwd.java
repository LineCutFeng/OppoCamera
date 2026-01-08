package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditVM.kt */
/* loaded from: classes10.dex */
public final class nwd {

    /* renamed from: a  reason: collision with root package name */
    public final int f7812a;
    public final Function1<Boolean, Unit> b;

    public nwd(int i, spe spe) {
        Intrinsics.checkNotNullParameter(spe, "function");
        this.f7812a = i;
        this.b = spe;
    }

    public final boolean equals(Object obj) {
        nwd nwd;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof nwd) && this.f7812a == (nwd = (nwd) obj).f7812a && Intrinsics.areEqual(this.b, nwd.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f7812a) * 31);
    }

    public final String toString() {
        return "OliveCheckArg(strategyID=" + this.f7812a + ", function=" + this.b + ')';
    }
}
