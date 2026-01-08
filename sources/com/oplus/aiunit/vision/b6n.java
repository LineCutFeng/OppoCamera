package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.base.Operation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseDataDiffer.kt */
/* loaded from: classes8.dex */
public final class b6n {

    /* renamed from: a  reason: collision with root package name */
    public final Operation f2232a;
    public final int b;
    public final int c;
    public final int d;

    public b6n(Operation operation, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.f2232a = operation;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        b6n b6n;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b6n) && this.f2232a == (b6n = (b6n) obj).f2232a && this.b == b6n.b && this.c == b6n.c && this.d == b6n.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, this.f2232a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateEvent(operation=");
        sb.append(this.f2232a);
        sb.append(", fromIndex=");
        sb.append(this.b);
        sb.append(", toIndex=");
        sb.append(this.c);
        sb.append(", count=");
        return kj1.a(sb, this.d, ')');
    }
}
