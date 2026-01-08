package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: WrapperInterceptor.kt */
/* loaded from: classes6.dex */
public final class a6o implements e7a {

    /* renamed from: a  reason: collision with root package name */
    public final j0c f1807a;

    public a6o(j0c j0c) {
        this.f1807a = j0c;
    }

    @Override // com.oplus.aiunit.vision.e7a
    public final op5 b(vfi vfi) {
        List<IpInfo> list;
        Intrinsics.checkNotNullParameter(vfi, "chain");
        op5 a2 = vfi.a(vfi.c);
        boolean isEmpty = a2.a().isEmpty();
        j0c j0c = this.f1807a;
        if (isEmpty) {
            if (j0c != null) {
                j0c.b(j0c, "WrapperInterceptor", "no available ip list, use default dns result", null, 12);
            }
            Intrinsics.checkNotNullParameter(a2, "result");
            np5 np5 = a2.f8151a;
            Intrinsics.checkNotNullParameter(np5, "source");
            op5 op5 = a2.b;
            op5 op52 = a2.c;
            Object obj = a2.g;
            Intrinsics.checkNotNullParameter("has no available ipList , use default dns result", "code");
            op5 op53 = a2.b;
            if (op53 != null) {
                list = op53.a();
            } else {
                list = new ArrayList<>();
            }
            Intrinsics.checkNotNullParameter(list, "inetAddressList");
            if (np5 != null) {
                return new op5(np5, op5, op52, list, 103, "has no available ipList , use default dns result", obj, 0);
            }
            throw new IllegalStateException("domainUnit == null");
        }
        if (j0c != null) {
            j0c.b(j0c, "WrapperInterceptor", "result ip list is " + a2.a(), null, 12);
        }
        return a2;
    }
}
