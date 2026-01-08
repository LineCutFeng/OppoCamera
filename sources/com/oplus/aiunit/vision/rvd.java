package com.oplus.aiunit.vision;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.httpdns.webkit.extension.util.DnsEnv;
import com.heytap.httpdns.webkit.extension.util.DnsLogLevel;
import com.oplus.aiunit.vision.qq4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.Dns;

/* compiled from: OkHttpDns.kt */
/* loaded from: classes11.dex */
public final class rvd implements Dns {

    /* renamed from: a  reason: collision with root package name */
    public d1a f9647a;

    /* compiled from: OkHttpDns.kt */
    /* loaded from: classes11.dex */
    public static final class a implements dx2 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ rvd f9648a;

        public a(rvd rvd) {
            this.f9648a = rvd;
        }

        @Override // com.oplus.aiunit.vision.dx2
        public final void a(boolean z, d1a d1a, String str) {
            this.f9648a.f9647a = d1a;
            i0c i0c = tmm.f10424a;
            i0c.b(i0c, "OkHttpDns", "HttpDnsNearX init is success:" + z + ", error:" + str, null, 12);
        }
    }

    /* compiled from: OkHttpDns.kt */
    /* loaded from: classes11.dex */
    public static final class b implements zba {

        /* compiled from: OkHttpDns.kt */
        /* loaded from: classes11.dex */
        public static final class a implements Function0<byte[]> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ snm f9649a;

            public a(snm snm) {
                this.f9649a = snm;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final byte[] invoke() {
                return this.f9649a.d;
            }
        }

        /* compiled from: OkHttpDns.kt */
        /* renamed from: com.oplus.aiunit.vision.rvd$b$b  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C0445b implements Function0<Long> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ snm f9650a;

            public C0445b(snm snm) {
                this.f9650a = snm;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                return Long.valueOf(this.f9650a.e);
            }
        }

        @Override // com.oplus.aiunit.vision.zba
        public final h1a a(g1a g1a) {
            Intrinsics.checkParameterIsNotNull(g1a, SearchProtocol.ARG_REQUEST);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            Intrinsics.checkParameterIsNotNull("GET", "value");
            if (Intrinsics.areEqual("GET", "POST") || Intrinsics.areEqual("GET", "GET")) {
                Object obj = g1a.f4372a;
                for (Map.Entry<String, Object> entry : ((yja) obj).d.entrySet()) {
                    String key = entry.getKey();
                    String obj2 = entry.getValue().toString();
                    Intrinsics.checkParameterIsNotNull(key, "key");
                    Intrinsics.checkParameterIsNotNull(obj2, "value");
                    linkedHashMap3.put(key, obj2);
                }
                yja yja = (yja) obj;
                for (Map.Entry<String, String> entry2 : yja.b.entrySet()) {
                    String key2 = entry2.getKey();
                    String value = entry2.getValue();
                    Intrinsics.checkParameterIsNotNull(key2, "key");
                    Intrinsics.checkParameterIsNotNull(value, "value");
                    linkedHashMap.put(key2, value);
                }
                Map<String, String> map = yja.c;
                Intrinsics.checkParameterIsNotNull(map, "params");
                linkedHashMap2.putAll(map);
                String str = yja.f12577a;
                Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_URL);
                rnm rnm = new rnm(str, linkedHashMap, linkedHashMap2, linkedHashMap3, null, "GET", null);
                Intrinsics.checkParameterIsNotNull(rnm, "trackRequest");
                snm c = new qvd(-1, rnm).c();
                return new h1a(c.f10010a, c.b, c.c, new a(c), new C0445b(c), new LinkedHashMap());
            }
            throw new IllegalArgumentException("You should set requestMethod 'POST' or 'GET'");
        }
    }

    /* compiled from: OkHttpDns.kt */
    /* loaded from: classes11.dex */
    public static final class c implements r8a {
        @Override // com.oplus.aiunit.vision.r8a
        public final void d(String str, String str2, Throwable th) {
            Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkParameterIsNotNull(str2, "format");
            i0c.b(tmm.f10424a, str, str2, th, 8);
        }

        @Override // com.oplus.aiunit.vision.r8a
        public final void e(String str, String str2, Throwable th) {
            Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkParameterIsNotNull(str2, "format");
            i0c.d(tmm.f10424a, str, str2, th, 8);
        }

        @Override // com.oplus.aiunit.vision.r8a
        public final void i(String str, String str2, Throwable th) {
            Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkParameterIsNotNull(str2, "format");
            i0c.h(tmm.f10424a, str, str2, th, 8);
        }

        @Override // com.oplus.aiunit.vision.r8a
        public final void v(String str, String str2, Throwable th) {
            Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkParameterIsNotNull(str2, "format");
            tmm.f10424a.k(str, str2, th, new Object[0]);
        }

        @Override // com.oplus.aiunit.vision.r8a
        public final void w(String str, String str2, Throwable th) {
            Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
            Intrinsics.checkParameterIsNotNull(str2, "format");
            i0c.m(tmm.f10424a, str, str2, th, 8);
        }
    }

    public rvd() {
        DnsEnv dnsEnv;
        DnsLogLevel dnsLogLevel;
        c cVar = new c();
        try {
            qq4.a aVar = new qq4.a();
            aVar.b = new b();
            aVar.f9108a = h79.c();
            if (svd.f10099a[h79.g.ordinal()] != 1) {
                dnsEnv = DnsEnv.RELEASE;
            } else {
                dnsEnv = DnsEnv.TEST;
            }
            aVar.c = dnsEnv;
            if (svd.b[h79.g.ordinal()] != 1) {
                dnsLogLevel = DnsLogLevel.LEVEL_NONE;
            } else {
                dnsLogLevel = DnsLogLevel.LEVEL_VERBOSE;
            }
            aVar.d = dnsLogLevel;
            aVar.e = cVar;
            qq4 qq4 = new qq4(aVar);
            Context b2 = h79.b();
            a aVar2 = new a(this);
            qx9.k.getClass();
            ((ThreadPoolExecutor) qx9.i.getValue()).execute(new c1a(b2, qq4, aVar2));
        } catch (Exception e) {
            i0c.m(tmm.f10424a, "OkHttpDns", sn4.a("httpdns initialize failed..", e), e, 8);
        }
    }

    public static InetAddress a(lp5 lp5, String str) {
        boolean z;
        try {
            String str2 = lp5.f6862a;
            boolean z2 = false;
            if (str2 == null) {
                z = false;
            } else {
                z = j9b.f5811a.matcher(new Regex("\\s").replace(str2, "")).matches();
            }
            String str3 = lp5.f6862a;
            if (z) {
                return InetAddress.getByAddress(str, w07.q(str3));
            }
            if (str3 != null) {
                z2 = j9b.b.matcher(str3).matches();
            }
            if (z2) {
                return InetAddress.getByName(str3);
            }
            return null;
        } catch (UnknownHostException unused) {
            i0c.d(tmm.f10424a, "OkHttpDns", "create inetAddress fail " + lp5.f6862a, null, 12);
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006b  */
    @Override // okhttp3.Dns
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.net.InetAddress> lookup(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0)
            com.oplus.aiunit.vision.d1a r4 = r4.f9647a     // Catch: Exception -> 0x003d
            if (r4 == 0) goto L_0x004d
            java.util.List r4 = r4.a(r5)     // Catch: Exception -> 0x003d
            java.lang.String r0 = "httpDns!!.lookup(hostname)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r0)     // Catch: Exception -> 0x003d
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: Exception -> 0x003d
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: Exception -> 0x003d
            r0.<init>()     // Catch: Exception -> 0x003d
            java.util.Iterator r4 = r4.iterator()     // Catch: Exception -> 0x003d
        L_0x001d:
            boolean r1 = r4.hasNext()     // Catch: Exception -> 0x003d
            if (r1 == 0) goto L_0x0038
            java.lang.Object r1 = r4.next()     // Catch: Exception -> 0x003d
            com.oplus.aiunit.vision.lp5 r1 = (com.oplus.aiunit.vision.lp5) r1     // Catch: Exception -> 0x003d
            java.lang.String r2 = "it"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r2)     // Catch: Exception -> 0x003d
            java.net.InetAddress r1 = a(r1, r5)     // Catch: Exception -> 0x003d
            if (r1 == 0) goto L_0x001d
            r0.add(r1)     // Catch: Exception -> 0x003d
            goto L_0x001d
        L_0x0038:
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: Exception -> 0x003d
            goto L_0x004e
        L_0x003d:
            r4 = move-exception
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r1 = "httpdns lookup failed.."
            java.lang.String r1 = com.oplus.aiunit.vision.sn4.a(r1, r4)
            r2 = 8
            java.lang.String r3 = "OkHttpDns"
            com.oplus.aiunit.vision.i0c.m(r0, r3, r1, r4, r2)
        L_0x004d:
            r4 = 0
        L_0x004e:
            r0 = r4
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x005c
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x005a
            goto L_0x005c
        L_0x005a:
            r0 = 0
            goto L_0x005d
        L_0x005c:
            r0 = 1
        L_0x005d:
            if (r0 == 0) goto L_0x006b
            okhttp3.Dns r4 = okhttp3.Dns.SYSTEM
            java.util.List r4 = r4.lookup(r5)
            java.lang.String r5 = "Dns.SYSTEM.lookup(hostname)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r5)
            goto L_0x0070
        L_0x006b:
            if (r4 != 0) goto L_0x0070
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L_0x0070:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rvd.lookup(java.lang.String):java.util.List");
    }
}
