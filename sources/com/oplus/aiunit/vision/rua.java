package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PopoutEntities.kt */
/* loaded from: classes8.dex */
public final class rua implements uih {

    /* renamed from: a  reason: collision with root package name */
    public final nua f9631a;

    public rua(nua nua) {
        Intrinsics.checkNotNullParameter(nua, "mattingProduct");
        this.f9631a = nua;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final lgn a() {
        return xhh.b;
    }

    @Override // com.oplus.aiunit.vision.uih
    public final nua b() {
        return this.f9631a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rua) && Intrinsics.areEqual(this.f9631a, ((rua) obj).f9631a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9631a.hashCode();
    }

    public final String toString() {
        return "ImageOutput(mattingProduct=" + this.f9631a + ')';
    }

    public rua() {
        this(new nua(0));
    }
}
