package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: PipelineContext.kt */
/* loaded from: classes9.dex */
public final class xah<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final zsb<KEY, DATA> f12033a;
    public IntRange b = IntRange.Companion.getEMPTY();
    public xah<KEY, DATA> c;
    public m55<KEY, DATA> d;

    public xah(zsb<KEY, DATA> zsb) {
        Intrinsics.checkNotNullParameter(zsb, "loadRequest");
        this.f12033a = zsb;
    }

    public final String a() {
        String str;
        StringBuilder sb = new StringBuilder("Ctx(request:");
        sb.append(this.f12033a.b());
        sb.append(",loadingRange:");
        sb.append(this.b);
        sb.append(",result:");
        m55<KEY, DATA> m55 = this.d;
        if (m55 != null) {
            str = m55.a();
        } else {
            str = null;
        }
        return q15.a(sb, str, ')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof xah) && Intrinsics.areEqual(this.f12033a, ((xah) obj).f12033a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f12033a.hashCode();
    }

    public final String toString() {
        return "PipelineContext(loadRequest='" + this.f12033a + ", loadingRange=" + this.b + "')";
    }
}
