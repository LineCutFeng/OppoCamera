package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageResult.kt */
/* loaded from: classes9.dex */
public final class pxa<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f8733a;
    public final LoadStatus b;

    public pxa() {
        throw null;
    }

    public pxa(T t, boolean z) {
        LoadStatus loadStatus = z ? LoadStatus.LOW_RESOLUTION : LoadStatus.SUCCESS;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.f8733a = t;
        this.b = loadStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pxa)) {
            return false;
        }
        pxa pxa = (pxa) obj;
        if (Intrinsics.areEqual(this.f8733a, pxa.f8733a) && this.b == pxa.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        T t = this.f8733a;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        return this.b.hashCode() + (i * 31);
    }

    public final String toString() {
        return "ImageResult(result=" + this.f8733a + ", loadStatus=" + this.b + ')';
    }
}
