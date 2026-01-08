package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsCombineInterceptor.kt */
/* loaded from: classes6.dex */
public final class yo5 implements e7a {

    /* renamed from: a  reason: collision with root package name */
    public final cp5 f12641a;
    public final j0c b;
    public final boolean c;
    public final boolean d;

    public yo5(cp5 cp5, j0c j0c, boolean z, boolean z2, xp0 xp0) {
        Intrinsics.checkNotNullParameter(cp5, "dnsCombineLogic");
        this.f12641a = cp5;
        this.b = j0c;
        this.c = z;
        this.d = z2;
    }

    @Override // com.oplus.aiunit.vision.e7a
    public final op5 b(vfi vfi) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        tp0 tp0;
        List<IpInfo> a2;
        Pair pair;
        Intrinsics.checkNotNullParameter(vfi, "chain");
        np5 np5 = vfi.c;
        np5.getClass();
        Intrinsics.checkNotNullParameter("CODE_FORCE_LOCAL", "key");
        Object obj = np5.f7694a.get("CODE_FORCE_LOCAL");
        if (obj == null || !(obj instanceof Boolean)) {
            z = false;
        } else {
            z = ((Boolean) obj).booleanValue();
        }
        List list = null;
        if (!z) {
            cp5 cp5 = this.f12641a;
            Intrinsics.checkNotNullParameter(np5, "source");
            Intrinsics.checkNotNullParameter(cp5, "dnsCombineLogic");
            cp5.g.getClass();
            np5.c.getClass();
            np5.c.getClass();
            Intrinsics.checkNotNullParameter("CODE_HOST_NOT_IN_WHITE_LIST", "key");
            Object obj2 = np5.f7694a.get("CODE_HOST_NOT_IN_WHITE_LIST");
            if (obj2 == null || !(obj2 instanceof Boolean)) {
                z2 = false;
            } else {
                z2 = ((Boolean) obj2).booleanValue();
            }
            if (this.c && z2) {
                j0c j0c = this.b;
                if (j0c != null) {
                    j0c.f("DnsCombineInterceptor", "enter domain unit and ipList", null, new Object[0]);
                }
                cp5 cp52 = this.f12641a;
                kp5 kp5 = np5.c;
                cp52.getClass();
                Intrinsics.checkNotNullParameter(kp5, "dnsIndex");
                String str = kp5.f6415a;
                Intrinsics.checkNotNullParameter(str, "host");
                String b = cp52.f2935a.b(str);
                String str2 = kp5.f6415a;
                if (b != null) {
                    cp52.c().f("DnsUnionLogic", "dns unit cache hit " + cp52 + " for " + str2 + ", start lookup from cache", null, new Object[0]);
                    Triple<Integer, List<IpInfo>, Function0<Unit>> a3 = cp52.a(kp5, b);
                    int intValue = a3.component1().intValue();
                    List<IpInfo> component2 = a3.component2();
                    Function0<Unit> component3 = a3.component3();
                    if (intValue == 1) {
                        j0c.b(cp52.c(), "DnsUnionLogic", "ip list refresh now", null, 12);
                        boolean unused = cp52.f(kp5.f6415a, false, true, true, dp5.INSTANCE);
                        component2 = cp52.a(kp5, b).getSecond();
                    } else if (intValue == 2) {
                        j0c.b(cp52.c(), "DnsUnionLogic", "ip list async refresh", null, 12);
                        cp52.f(kp5.f6415a, true, false, false, component3);
                    }
                    pair = new Pair(b, component2);
                } else {
                    boolean unused2 = cp52.f(str2, false, true, true, dp5.INSTANCE);
                    cp52.c().f("DnsUnionLogic", "pull dns unit and ip list sync", null, new Object[0]);
                    Intrinsics.checkNotNullParameter(str2, "host");
                    String b2 = cp52.f2935a.b(str2);
                    if (b2 == null) {
                        b2 = "";
                    }
                    pair = new Pair(b2, cp52.a(kp5, b2).component2());
                }
                String str3 = (String) pair.component1();
                list = (List) pair.component2();
                if (str3 != null) {
                    Intrinsics.checkNotNullParameter("DOMAIN_UNIT_SET", "key");
                    Intrinsics.checkNotNullParameter(str3, "value");
                    np5.f7694a.put("DOMAIN_UNIT_SET", str3);
                }
            } else if (this.d) {
                j0c j0c2 = this.b;
                if (j0c2 != null) {
                    j0c2.f("DnsCombineInterceptor", "dns unit ignore,for not in white list enter all net dns", null, new Object[0]);
                }
                String str4 = np5.c.f6415a;
                String str5 = np5.d;
                boolean z5 = !np5.e;
                Intrinsics.checkNotNullParameter(str4, "host");
                Intrinsics.checkNotNullParameter(str5, MapBundleKey.MapObjKey.OBJ_URL);
                yp0 yp0 = yp0.j;
                if (yp0 != null && yp0.e) {
                    if (str4.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        yp0.a().i("AllnetHttpDnsLogic", lda.b("ignore empty host. url:", str5), null, new Object[0]);
                    } else if (hel.e(str4)) {
                        yp0.a().i("AllnetHttpDnsLogic", gc7.a("ignore ip. host(", str4, ')'), null, new Object[0]);
                    } else {
                        if (yp0.d.containsKey(str4)) {
                            tp0 tp02 = yp0.d.get(str4);
                            Intrinsics.checkNotNull(tp02);
                            tp0 = tp02;
                            j0c.b(yp0.a(), "AllnetHttpDnsLogic", gc7.a("get exist sub(", str4, ')'), null, 12);
                        } else {
                            tp0 = new tp0(str4, yp0.f, yp0.h, yp0.g);
                            yp0.d.put(str4, tp0);
                            j0c.b(yp0.a(), "AllnetHttpDnsLogic", gc7.a("create sub(", str4, ')'), null, 12);
                        }
                        sp0 sp0 = yp0.i;
                        String str6 = sp0.c;
                        String str7 = sp0.d;
                        tp0.getClass();
                        Intrinsics.checkNotNullParameter(str5, MapBundleKey.MapObjKey.OBJ_URL);
                        Intrinsics.checkNotNullParameter(str6, "appId");
                        Intrinsics.checkNotNullParameter(str7, "appSecret");
                        synchronized (tp0.f10451a) {
                            try {
                                tp0.b++;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        try {
                            synchronized (tp0) {
                                j0c.b(tp0.b(), "AllnetDnsSub", "getDnsListImpl. start lookup url:" + str5 + ", onlyCache:" + z5, null, 12);
                                a2 = tp0.a(str5, str6, str7, z5);
                                j0c.b(tp0.b(), "AllnetDnsSub", "getDnsListImpl. lookup over. url:" + str5 + ", onlyCache:" + z5, null, 12);
                            }
                            synchronized (tp0.f10451a) {
                                tp0.b--;
                            }
                            if (!tp0.c()) {
                                tp0.d.clear();
                                yp0.d.remove(str4);
                                j0c.b(yp0.a(), "AllnetHttpDnsLogic", if3.a("sub (", str4, ") cache release"), null, 12);
                            } else {
                                j0c.b(yp0.a(), "AllnetHttpDnsLogic", if3.a("sub(", str4, ") still in the cache"), null, 12);
                            }
                            if (a2 != null) {
                                for (IpInfo ipInfo : a2) {
                                    try {
                                        if (hel.d(ipInfo.getIp())) {
                                            InetAddress byAddress = InetAddress.getByAddress(ipInfo.getHost(), hel.h(ipInfo.getIp()));
                                            ipInfo.setInetAddress(byAddress);
                                            ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.listOf(byAddress)));
                                        } else if (hel.f(ipInfo.getIp())) {
                                            InetAddress byName = InetAddress.getByName(ipInfo.getIp());
                                            ipInfo.setInetAddress(byName);
                                            ipInfo.setInetAddressList(new CopyOnWriteArrayList<>(CollectionsKt.listOf(byName)));
                                        }
                                    } catch (UnknownHostException unused3) {
                                        j0c.d(yp0.a(), "AllnetHttpDnsLogic", "create inetAddress fail " + ipInfo.getIp(), null, 12);
                                    }
                                }
                                if (s6o.c(Integer.valueOf(a2.size())) > 0) {
                                    yp0.a().f("AllnetHttpDnsLogic", "lookup ext dns " + a2, null, new Object[0]);
                                }
                                list = a2;
                            }
                        } catch (Throwable th2) {
                            synchronized (tp0.f10451a) {
                                try {
                                    tp0.b--;
                                    throw th2;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                    }
                }
            } else {
                j0c j0c3 = this.b;
                if (j0c3 != null) {
                    j0c3.f("DnsCombineInterceptor", "dns unit ignore,for not in white list and allNetHttpDnsEnable=" + this.d + " inWhite=" + z2, null, new Object[0]);
                }
                list = CollectionsKt.emptyList();
            }
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return vfi.a(np5);
            }
            np5 np52 = vfi.c;
            Intrinsics.checkNotNullParameter(np52, "source");
            List mutableList = CollectionsKt.toMutableList((Collection) list2);
            Intrinsics.checkNotNullParameter(mutableList, "inetAddressList");
            if (np52 != null) {
                return new op5(np52, null, null, mutableList, 100, "", null, 1);
            }
            throw new IllegalStateException("domainUnit == null");
        }
        j0c j0c4 = this.b;
        if (j0c4 != null) {
            j0c4.f("DnsCombineInterceptor", "domain force local dns", null, new Object[0]);
        }
        return vfi.a(np5);
    }
}
