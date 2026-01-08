package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocaleUtils.kt */
/* loaded from: classes9.dex */
public final class mw4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7353a = 156;
    public final String b = "中国";
    public final String c = "CN";

    public mw4() {
        Intrinsics.checkNotNullParameter("中国", "countryName");
        Intrinsics.checkNotNullParameter("CN", AreaHostServiceKt.COUNTRY_CODE);
    }

    public final boolean equals(Object obj) {
        mw4 mw4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mw4) && this.f7353a == (mw4 = (mw4) obj).f7353a && Intrinsics.areEqual(this.b, mw4.b) && Intrinsics.areEqual(this.c, mw4.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + nl.b(this.b, Integer.hashCode(this.f7353a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Country(id=");
        sb.append(this.f7353a);
        sb.append(", countryName=");
        sb.append(this.b);
        sb.append(", countryCode=");
        return q15.a(sb, this.c, ')');
    }
}
