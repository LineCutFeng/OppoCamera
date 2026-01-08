package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Result.kt */
/* loaded from: classes9.dex */
public final class td5 {
    public static final td5 d = new td5(-1, -1, new Bundle());

    /* renamed from: a  reason: collision with root package name */
    public final long f10294a;
    public final int b;
    public final Bundle c;

    public td5(long j, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "extras");
        this.f10294a = j;
        this.b = i;
        this.c = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td5)) {
            return false;
        }
        td5 td5 = (td5) obj;
        if (this.f10294a == td5.f10294a && this.b == td5.b && Intrinsics.areEqual(this.c, td5.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, Long.hashCode(this.f10294a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Detail(version=");
        sb.append(this.f10294a);
        sb.append(", totalCount=");
        sb.append(this.b);
        sb.append(", extras=");
        return kjd.a(sb, this.c, ')');
    }
}
