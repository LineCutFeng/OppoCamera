package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.uln;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAdapterConfigProvider.kt */
/* loaded from: classes10.dex */
public final class dbb<T extends uln> {

    /* renamed from: a  reason: collision with root package name */
    public final Class<?> f3182a;
    public final gy1<T, ?> b;

    public dbb(Class<?> cls, gy1<T, ?> gy1) {
        Intrinsics.checkNotNullParameter(cls, "itemJavaClass");
        Intrinsics.checkNotNullParameter(gy1, "viewDataBinding");
        this.f3182a = cls;
        this.b = gy1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbb)) {
            return false;
        }
        dbb dbb = (dbb) obj;
        if (Intrinsics.areEqual(this.f3182a, dbb.f3182a) && Intrinsics.areEqual(this.b, dbb.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f3182a.hashCode() * 31);
    }

    public final String toString() {
        return "ItemConfig(itemJavaClass=" + this.f3182a + ", viewDataBinding=" + this.b + ')';
    }
}
