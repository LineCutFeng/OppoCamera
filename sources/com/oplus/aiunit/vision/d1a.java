package com.oplus.aiunit.vision;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: HttpDnsNearX.java */
/* loaded from: classes6.dex */
public final class d1a {

    /* renamed from: a  reason: collision with root package name */
    public final ip5 f3081a;

    public d1a(qx9 qx9) {
        this.f3081a = new ip5(qx9);
        new pu9(qx9);
        new rmi(qx9);
        new vyi(qx9);
    }

    public final List<lp5> a(String str) {
        long j;
        ip5 ip5 = this.f3081a;
        ip5.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str, "host");
        jp5 jp5 = new jp5(ip5);
        qx9 qx9 = ip5.b;
        qx9.getClass();
        Intrinsics.checkNotNullParameter(str, "hostName");
        Intrinsics.checkNotNullParameter(jp5, "localDns");
        List<IpInfo> c = qx9.c(str, null, false, null, jp5);
        boolean isEmpty = c.isEmpty();
        Lazy lazy = ip5.f5585a;
        if (isEmpty) {
            ((j0c) lazy.getValue()).f("DnsNearX", "http dns lookup is empty", null, new Object[0]);
            return CollectionsKt.emptyList();
        }
        ((j0c) lazy.getValue()).f("DnsNearX", dic.a(c, new StringBuilder("http dns lookup size: ")), null, new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (IpInfo ipInfo : c) {
            if (hel.e(ipInfo.getIp())) {
                j = ipInfo.getTtl();
            } else {
                j = 0;
            }
            CopyOnWriteArrayList<InetAddress> inetAddressList = ipInfo.getInetAddressList();
            if (inetAddressList != null) {
                for (InetAddress inetAddress : inetAddressList) {
                    Intrinsics.checkNotNullExpressionValue(inetAddress, "it");
                    String hostAddress = inetAddress.getHostAddress();
                    if (hostAddress != null) {
                        arrayList.add(new lp5(ipInfo.getWeight(), ipInfo.getPort(), j, hostAddress));
                    }
                }
            }
        }
        return arrayList;
    }
}
