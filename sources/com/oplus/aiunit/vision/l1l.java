package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.gallery.framework.abilities.data.Dimension;
import com.oplus.gallery.framework.abilities.data.Order;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Params.kt */
/* loaded from: classes9.dex */
public final class l1l {

    /* renamed from: a  reason: collision with root package name */
    public final Order f6586a;
    public final Dimension b;

    public l1l(Order order, Dimension dimension) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(dimension, TypedValues.Custom.S_DIMENSION);
        this.f6586a = order;
        this.b = dimension;
    }

    public final boolean equals(Object obj) {
        l1l l1l;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof l1l) && this.f6586a == (l1l = (l1l) obj).f6586a && this.b == l1l.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f6586a.hashCode() * 31);
    }

    public final String toString() {
        return "SortRule(order=" + this.f6586a + ", dimension=" + this.b + ')';
    }
}
