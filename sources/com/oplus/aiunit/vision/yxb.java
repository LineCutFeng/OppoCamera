package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocaleUtils.kt */
/* loaded from: classes9.dex */
public final class yxb {

    /* renamed from: a  reason: collision with root package name */
    public final String f12759a = "CN";
    public final Pair<Integer, Integer> b;
    public final String c;
    public final String d;

    public yxb(Pair pair, String str, String str2) {
        Intrinsics.checkNotNullParameter("CN", AreaHostServiceKt.COUNTRY_CODE);
        Intrinsics.checkNotNullParameter(pair, "idPart");
        Intrinsics.checkNotNullParameter(str, "adminArea");
        Intrinsics.checkNotNullParameter(str2, "locality");
        this.b = pair;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yxb)) {
            return false;
        }
        yxb yxb = (yxb) obj;
        if (Intrinsics.areEqual(this.f12759a, yxb.f12759a) && Intrinsics.areEqual(this.b, yxb.b) && Intrinsics.areEqual(this.c, yxb.c) && Intrinsics.areEqual(this.d, yxb.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.d.hashCode() + nl.b(this.c, (hashCode + (this.f12759a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Locality(countryCode=");
        sb.append(this.f12759a);
        sb.append(", idPart=");
        sb.append(this.b);
        sb.append(", adminArea=");
        sb.append(this.c);
        sb.append(", locality=");
        return q15.a(sb, this.d, ')');
    }
}
