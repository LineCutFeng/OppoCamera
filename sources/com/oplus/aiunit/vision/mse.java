package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class mse {

    /* renamed from: a  reason: collision with root package name */
    public final String f7316a;
    public final boolean b;
    public final pse c;
    public final boolean d;

    public mse(String str, boolean z, pse pse, int i) {
        boolean z2;
        pse = (i & 4) != 0 ? null : pse;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(str, "operatingStr");
        this.f7316a = str;
        this.b = z;
        this.c = pse;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mse)) {
            return false;
        }
        mse mse = (mse) obj;
        if (Intrinsics.areEqual(this.f7316a, mse.f7316a) && this.b == mse.b && Intrinsics.areEqual(this.c, mse.c) && this.d == mse.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.b, this.f7316a.hashCode() * 31, 31);
        pse pse = this.c;
        if (pse == null) {
            i = 0;
        } else {
            i = pse.hashCode();
        }
        return Boolean.hashCode(this.d) + ((a2 + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParametricDataSource(operatingStr=");
        sb.append(this.f7316a);
        sb.append(", isParametric=");
        sb.append(this.b);
        sb.append(", pathEntity=");
        sb.append(this.c);
        sb.append(", isSupportParametric=");
        return lg2.c(sb, this.d, ')');
    }
}
