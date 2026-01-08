package com.oplus.aiunit.vision;

import com.heytap.common.bean.DnsType;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Dns;
import okhttp3.Route;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsStub.kt */
/* loaded from: classes6.dex */
public final class zp5 implements Dns {
    public int b;
    public boolean c;
    public final qx9 e;
    public final Dns f;

    /* renamed from: a  reason: collision with root package name */
    public int f13089a = 80;
    public String d = "";

    /* compiled from: DnsStub.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function1<String, List<? extends IpInfo>> {
        final /* synthetic */ String $hostname;
        final /* synthetic */ zp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(zp5 zp5, String str) {
            super(1);
            this.this$0 = zp5;
            this.$hostname = str;
        }

        public final List<IpInfo> invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "host");
            List<InetAddress> lookup = this.this$0.f.lookup(str);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lookup, 10));
            for (InetAddress inetAddress : lookup) {
                arrayList.add(new IpInfo(this.$hostname, DnsType.TYPE_LOCAL.value(), 0, null, null, 0, 0, null, 0, 0, null, 0, inetAddress, new CopyOnWriteArrayList(CollectionsKt.listOf(inetAddress)), 0, 20476, null));
            }
            return arrayList;
        }
    }

    public zp5(qx9 qx9, Dns dns) {
        Intrinsics.checkNotNullParameter(dns, "dns");
        this.e = qx9;
        this.f = dns;
    }

    public final void a(Route route, ir4 ir4) {
        String str;
        m0a m0a;
        String str2;
        String hostAddress;
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(ir4, "result");
        String httpUrl = route.address().url().toString();
        InetAddress address = route.socketAddress().getAddress();
        if (address == null || (hostAddress = address.getHostAddress()) == null) {
            str = "";
        } else {
            str = hostAddress;
        }
        int dnsType = route.getDnsType();
        qx9 qx9 = this.e;
        if (qx9 != null && (m0a = (m0a) qx9.b(m0a.class)) != null) {
            boolean z = ir4.b;
            boolean z2 = ir4.f5610a;
            String str3 = ir4.c;
            if (str3 != null) {
                str2 = str3;
            } else {
                str2 = "";
            }
            m0a.a(httpUrl, str, dnsType, z, z2, str2);
        }
    }

    @Override // okhttp3.Dns
    public final List<InetAddress> lookup(String str) {
        int i;
        Intrinsics.checkNotNullParameter(str, "hostname");
        qx9 qx9 = this.e;
        if (qx9 == null) {
            return CollectionsKt.toMutableList((Collection) this.f.lookup(str));
        }
        List<IpInfo> c = qx9.c(str, Integer.valueOf(this.f13089a), this.c, this.d, new a(this, str));
        if (c.isEmpty()) {
            j0c.d(qx9.h, "DnsStub", "hey dns lookup is empty", null, 12);
            return new ArrayList();
        }
        IpInfo ipInfo = (IpInfo) CollectionsKt.firstOrNull((List<? extends Object>) c);
        if (ipInfo != null) {
            i = ipInfo.getDnsType();
        } else {
            i = DnsType.TYPE_LOCAL.value();
        }
        this.b = i;
        ArrayList arrayList = new ArrayList();
        for (IpInfo ipInfo2 : c) {
            CopyOnWriteArrayList<InetAddress> inetAddressList = ipInfo2.getInetAddressList();
            if (inetAddressList != null) {
                for (InetAddress inetAddress : inetAddressList) {
                    Intrinsics.checkNotNullExpressionValue(inetAddress, "it");
                    arrayList.add(inetAddress);
                }
            }
        }
        return arrayList;
    }
}
