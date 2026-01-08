package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.env.ApiEnv;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.heytap.httpdns.whilteList.DomainWhiteEntity;
import com.oplus.aiunit.vision.qx9;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.httpdns.IpInfo;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class s0a implements m0a {
    public static volatile sy9<String> l;

    /* renamed from: a  reason: collision with root package name */
    public final uq5 f9709a;
    public final cp5 b;
    public final wh5 c;
    public final tyj d;
    public final Lazy e;
    public final wb7 f;
    public final HttpDnsConfig g;
    public final sp0 h;
    public final w0a i;
    public final o3a j;
    public final ExecutorService k;

    /* compiled from: HttpDnsCore.kt */
    /* loaded from: classes6.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ s0a f9710a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ AddressInfo c;
        public final /* synthetic */ String d;

        public a(s0a s0a, boolean z, AddressInfo addressInfo, String str) {
            this.f9710a = s0a;
            this.b = z;
            this.c = addressInfo;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.c.isAddressAvailable() && !this.b) {
                s0a s0a = this.f9710a;
                j0c j0c = s0a.c.d;
                StringBuilder sb = new StringBuilder("refresh dns dnSet ");
                String str = this.d;
                boolean z = false;
                j0c.f("HttpDnsCore", vdo.a(sb, str, " for has not available ip info"), null, new Object[0]);
                if (s0a.g.isEnableDnUnitSet()) {
                    if (str.length() > 0) {
                        z = true;
                    }
                    if (!z) {
                        return;
                    }
                }
                cp5 cp5 = s0a.b;
                if (cp5 != null) {
                    cp5.e(this.c, false, false, false, ep5.INSTANCE);
                }
            }
        }
    }

    public s0a(qx9 qx9, wb7 wb7, HttpDnsConfig httpDnsConfig, sp0 sp0, w0a w0a, SharedPreferences sharedPreferences, d51 d51, ExecutorService executorService) {
        ThreadPoolExecutor threadPoolExecutor;
        ExecutorService executorService2;
        Intrinsics.checkNotNullParameter(qx9, "heyCenter");
        Intrinsics.checkNotNullParameter(wb7, "envVar");
        Intrinsics.checkNotNullParameter(httpDnsConfig, "httpDnsConfig");
        Intrinsics.checkNotNullParameter(sp0, "allnetDnsConfig");
        Intrinsics.checkNotNullParameter(w0a, "dnsDao");
        Intrinsics.checkNotNullParameter(sharedPreferences, "spConfig");
        this.f = wb7;
        this.g = httpDnsConfig;
        this.h = sp0;
        this.i = w0a;
        this.j = d51;
        this.k = executorService;
        Object b = qx9.b(l8a.class);
        Intrinsics.checkNotNull(b);
        l8a l8a = (l8a) b;
        l1a l1a = (l1a) qx9.b(l1a.class);
        Context context = qx9.g;
        j0c j0c = qx9.h;
        if (executorService != null) {
            threadPoolExecutor = executorService;
        } else {
            qx9.k.getClass();
            threadPoolExecutor = (ThreadPoolExecutor) qx9.i.getValue();
        }
        wh5 wh5 = new wh5(context, j0c, sharedPreferences, l8a, threadPoolExecutor);
        this.c = wh5;
        this.d = new tyj(wb7, httpDnsConfig, wh5, w0a, l1a);
        Lazy lazy = LazyKt.lazy(new n0a(this));
        uq5 uq5 = new uq5(wb7, httpDnsConfig, wh5, w0a, (pp5) lazy.getValue(), l1a);
        this.f9709a = uq5;
        wh5.g.execute(new o0a(this));
        qx9.a(new tq5(uq5, qx9.h));
        if (httpDnsConfig.getEnableHttpDns() || sp0.f10027a) {
            cp5 cp5 = new cp5(wb7, httpDnsConfig, wh5, w0a, (pp5) lazy.getValue(), l1a);
            Intrinsics.checkNotNullParameter(wb7.d, "region");
            j0c j0c2 = qx9.h;
            boolean enableHttpDns = httpDnsConfig.getEnableHttpDns();
            boolean z = sp0.f10027a;
            sp0.getClass();
            qx9.a(new yo5(cp5, j0c2, enableHttpDns, z, null));
            Unit unit = Unit.INSTANCE;
            this.b = cp5;
            new rq5(httpDnsConfig, wh5, w0a);
            new gp5(httpDnsConfig, wh5, w0a);
        }
        if (sp0.f10027a) {
            Context context2 = wh5.c;
            String str = sp0.b;
            String str2 = sp0.c;
            String str3 = sp0.d;
            if (executorService != null) {
                executorService2 = executorService;
            } else {
                qx9.k.getClass();
                executorService2 = (ThreadPoolExecutor) qx9.i.getValue();
            }
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "appId");
            Intrinsics.checkNotNullParameter(str3, "appSecret");
            Intrinsics.checkNotNullParameter(executorService2, "executor");
            Intrinsics.checkNotNullParameter(wh5, "deviceResource");
            if (context2 != null && yp0.j == null) {
                synchronized (yp0.class) {
                    if (yp0.j == null) {
                        ApiEnv apiEnv = ApiEnv.RELEASE;
                        String upperCase = str.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase, "(this as java.lang.String).toUpperCase()");
                        wb7 wb72 = new wb7(apiEnv, upperCase);
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter("", "appIdSuffix");
                        if (w0a.f == null) {
                            synchronized (w0a.class) {
                                if (w0a.f == null) {
                                    Context applicationContext = context2.getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
                                    w0a.f = new w0a(applicationContext, null, "");
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        w0a w0a2 = w0a.f;
                        Intrinsics.checkNotNull(w0a2);
                        yp0.j = new yp0(wb72, w0a2, wh5, new sp0(true, str, str2, str3, 16));
                    }
                }
            }
        }
        p0a p0a = new p0a(this);
        Intrinsics.checkNotNullParameter(p0a, "interceptor");
        qx9.e.add(p0a);
        q0a q0a = new q0a(this);
        Intrinsics.checkNotNullParameter(q0a, "interceptor");
        qx9.f.add(q0a);
        this.e = LazyKt.lazy(new r0a(this));
    }

    @Override // com.oplus.aiunit.vision.m0a
    public final void a(String str, String str2, int i, boolean z, boolean z2, String str3) {
        boolean z3;
        cx7.a(str, MapBundleKey.MapObjKey.OBJ_URL, str2, IpInfo.COLUMN_IP, str3, "error");
        if (i == DnsType.TYPE_HTTP_ALLNET.value()) {
            ir4 ir4 = new ir4();
            ir4.f5610a = z2;
            ir4.b = z;
            ir4.c = str3;
            sp0 sp0 = this.h;
            if (sp0.f10027a) {
                sp0.getClass();
                Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
                Intrinsics.checkNotNullParameter(str2, IpInfo.COLUMN_IP);
                Intrinsics.checkNotNullParameter(ir4, "result");
                yp0 yp0 = yp0.j;
                if (yp0 != null && yp0.e) {
                    if (str.length() == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        ((ExecutorService) yp0.c.getValue()).execute(new zp0(yp0, null, str, str2, ir4));
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.m0a
    public final int b(String str) {
        Integer num;
        Intrinsics.checkNotNullParameter(str, "host");
        HttpDnsConfig httpDnsConfig = this.g;
        boolean enableHttpDns = httpDnsConfig.getEnableHttpDns();
        sp0 sp0 = this.h;
        if (!enableHttpDns && !sp0.f10027a) {
            return 0;
        }
        qx9.k.getClass();
        cpa cpa = (cpa) qx9.c.b(cpa.class);
        if (httpDnsConfig.getEnableHttpDns()) {
            Intrinsics.checkNotNullParameter(str, "host");
            if (this.f9709a.b(str)) {
                return 1;
            }
        }
        if ((cpa != null && cpa.b(str)) || !sp0.f10027a) {
            return 0;
        }
        yp0 yp0 = yp0.j;
        if (yp0 != null) {
            num = Integer.valueOf(yp0.e ? 1 : 0);
        } else {
            num = null;
        }
        return s6o.c(num);
    }

    @Override // com.oplus.aiunit.vision.m0a
    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        uq5 uq5 = this.f9709a;
        uq5.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        List listOf = CollectionsKt.listOf(new DomainWhiteEntity(str, 0, 2, null));
        w0a w0a = uq5.k;
        w0a.getClass();
        Intrinsics.checkNotNullParameter(listOf, "dnList");
        try {
            w0a.a().c(new u0a(listOf));
        } catch (Exception unused) {
            j0c j0c = w0a.d;
            if (j0c != null) {
                j0c.i("HttpDnsDao", "addWhiteList sqlite error", null, new Object[0]);
            }
        }
        h5n b = ((sy9) uq5.b.getValue()).b();
        List<? extends Object> mutableList = CollectionsKt.toMutableList((Collection) b.get("white_domain_cache_key"));
        mutableList.add(new DomainWhiteEntity(str, 0, 2, null));
        b.a("white_domain_cache_key", mutableList);
    }

    @Override // com.oplus.aiunit.vision.m0a
    public final void d(String str, Integer num, String str2, boolean z, String str3) {
        String str4;
        cp5 cp5;
        wh5 wh5;
        AddressInfo addressInfo;
        String str5;
        String str6;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        String str7;
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(str2, "connIp");
        Intrinsics.checkNotNullParameter(str3, "errorMsg");
        Intrinsics.checkNotNullParameter(str, "host");
        if (this.f9709a.b(str)) {
            cp5 cp52 = this.b;
            wh5 wh52 = this.c;
            if (cp52 == null || (addressInfo = cp52.b(str)) == null) {
                int value = DnsType.TYPE_HTTP.value();
                String f = wh52.f.f();
                if (f != null) {
                    str7 = f;
                } else {
                    str7 = "";
                }
                cp5 = cp52;
                str4 = "host";
                str5 = str3;
                addressInfo = new AddressInfo(str, value, str7, 0, null, null, 0, 120, null);
                wh5 = wh52;
            } else {
                cp5 = cp52;
                wh5 = wh52;
                str4 = "host";
                str5 = str3;
            }
            String f2 = wh5.f.f();
            if (cp5 != null) {
                Intrinsics.checkNotNullParameter(str, str4);
                str6 = cp5.f2935a.b(str);
            } else {
                str6 = null;
            }
            if (str6 == null) {
                str6 = "";
            }
            CopyOnWriteArrayList<IpInfo> ipList = addressInfo.getIpList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : ipList) {
                IpInfo ipInfo = (IpInfo) obj;
                CopyOnWriteArrayList<InetAddress> inetAddressList = ipInfo.getInetAddressList();
                if (inetAddressList != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inetAddressList, 10));
                    for (InetAddress inetAddress : inetAddressList) {
                        Intrinsics.checkNotNullExpressionValue(inetAddress, "inetAddress");
                        arrayList.add(inetAddress.getHostAddress());
                    }
                } else {
                    arrayList = null;
                }
                if (!(StringsKt__StringsJVMKt.equals$default(ipInfo.getCarrier(), f2, false, 2, null)) || arrayList == null || !arrayList.contains(str2)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                IpInfo ipInfo2 = (IpInfo) next;
                if (num == null || num.intValue() == ipInfo2.getPort()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList3.add(next);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                IpInfo ipInfo3 = (IpInfo) it2.next();
                j0c j0c = wh5.d;
                if (z) {
                    addressInfo.setLatelyIp(ipInfo3);
                    if (ipInfo3.markSuccess()) {
                        arrayList4.add(ipInfo3);
                        j0c.b(j0c, "HttpDnsCore", "mark ip success:" + ipInfo3, null, 12);
                    }
                } else {
                    ipInfo3.markFailed(1, ram.a(), str5);
                    j0c.f("HttpDnsCore", "mark IP failed:" + ipInfo3, null, new Object[0]);
                    arrayList4.add(ipInfo3);
                }
            }
            w0a w0a = this.i;
            w0a.getClass();
            Intrinsics.checkNotNullParameter(arrayList4, "ipList");
            try {
                w0a.a().c(new y0a(w0a, arrayList4));
            } catch (Exception unused) {
                j0c j0c2 = w0a.d;
                if (j0c2 != null) {
                    j0c2.i("HttpDnsDao", "updateIpInfo sqlite error", null, new Object[0]);
                }
            }
            wh5.g.execute(new a(this, z, addressInfo, str6));
        }
    }

    public final void e() {
        uq5 uq5 = this.f9709a;
        if (((j65) uq5.f.getValue()).get().isEmpty() || uq5.c()) {
            ((vui) uq5.g.getValue()).get();
        }
    }
}
