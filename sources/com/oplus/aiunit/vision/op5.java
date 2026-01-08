package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsResponse.kt */
/* loaded from: classes6.dex */
public final class op5 {

    /* renamed from: a  reason: collision with root package name */
    public final np5 f8151a;
    public final op5 b;
    public final op5 c;
    public final List<IpInfo> d;
    public final int e;
    public final String f;
    public final Object g;

    public op5(np5 np5, op5 op5, op5 op52, List<IpInfo> list, int i, String str, Object obj, int i2) {
        this.f8151a = np5;
        this.b = op5;
        this.c = op52;
        this.d = list;
        this.e = i;
        this.f = str;
        this.g = obj;
        if (i2 == 1) {
            this.b = this;
        } else if (i2 == 3) {
            this.c = this;
        }
    }

    public final List<IpInfo> a() {
        List<IpInfo> list = this.d;
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ code:");
        sb.append(this.e);
        sb.append(", message: ");
        sb.append(this.f);
        sb.append(",  list: <");
        sb.append(this.d);
        sb.append(">,dnsResult: ");
        Object obj = this.b;
        Object obj2 = "self";
        if (Intrinsics.areEqual(obj, this)) {
            obj = obj2;
        }
        sb.append(obj);
        sb.append(", ipResult: ");
        op5 op5 = this.c;
        if (!Intrinsics.areEqual(op5, this)) {
            obj2 = op5;
        }
        return gx2.a(sb, obj2, " }");
    }
}
