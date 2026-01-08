package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingStatus.kt */
/* loaded from: classes10.dex */
public final class qde {

    /* renamed from: a  reason: collision with root package name */
    public final int f8934a;
    public final String b;

    public /* synthetic */ qde(int i) {
        this(i, "");
    }

    public final boolean equals(Object obj) {
        qde qde;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qde) && this.f8934a == (qde = (qde) obj).f8934a && Intrinsics.areEqual(this.b, qde.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f8934a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OperatingAction(id=");
        sb.append(this.f8934a);
        sb.append(", invoker=");
        return q15.a(sb, this.b, ')');
    }

    public qde(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "invoker");
        this.f8934a = i;
        this.b = str;
    }
}
