package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesSearchInfo.kt */
/* loaded from: classes7.dex */
public final class av0 {

    /* renamed from: a  reason: collision with root package name */
    public zlj f2098a;
    public y8l b;
    public p8l c;
    public long d;
    public String e;

    public av0() {
        this(0);
    }

    public final String toString() {
        zlj zlj = this.f2098a;
        y8l y8l = this.b;
        p8l p8l = this.c;
        String d = yzb.d(this.d);
        String str = this.e;
        StringBuilder sb = new StringBuilder("AndesSearchInfo(searchStep=");
        sb.append(zlj);
        sb.append(", stepStatus=");
        sb.append(y8l);
        sb.append(", statusInner=");
        sb.append(p8l);
        sb.append(", ");
        sb.append(d);
        sb.append(", info='");
        return vdo.a(sb, str, "')");
    }

    public av0(int i) {
        cld cld = cld.c;
        b9l b9l = b9l.c;
        q8l q8l = q8l.c;
        Intrinsics.checkNotNullParameter(cld, "searchStep");
        Intrinsics.checkNotNullParameter(b9l, "stepStatus");
        Intrinsics.checkNotNullParameter(q8l, "statusInner");
        Intrinsics.checkNotNullParameter("", "info");
        this.f2098a = cld;
        this.b = b9l;
        this.c = q8l;
        this.d = -1;
        this.e = "";
    }
}
