package com.oplus.aiunit.vision;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.heytap.httpdns.whilteList.DomainWhiteEntity;
import com.oplus.aiunit.vision.qx9;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DomainWhiteLogic.kt */
/* loaded from: classes6.dex */
public final class uq5 {
    public static volatile sy9<DomainWhiteEntity> n;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f10937a = LazyKt.lazy(new c(this));
    public final Lazy b = LazyKt.lazy(new a(this));
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final Lazy d = LazyKt.lazy(d.INSTANCE);
    public final Lazy e = LazyKt.lazy(new f(this));
    public final Lazy f = LazyKt.lazy(new b(this));
    public final Lazy g = LazyKt.lazy(new e(this));
    public final wb7 h;
    public final HttpDnsConfig i;
    public final wh5 j;
    public final w0a k;
    public final pp5 l;
    public final l1a m;

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<sy9<DomainWhiteEntity>> {
        final /* synthetic */ uq5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(uq5 uq5) {
            super(0);
            this.this$0 = uq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sy9<DomainWhiteEntity> invoke() {
            ExecutorService executorService = this.this$0.j.g;
            Intrinsics.checkNotNullParameter(executorService, "executor");
            if (uq5.n == null) {
                synchronized (uq5.class) {
                    if (uq5.n == null) {
                        Intrinsics.checkNotNullParameter(executorService, "executor");
                        Intrinsics.checkNotNullParameter(executorService, "executor");
                        uq5.n = new i5n(executorService);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            sy9<DomainWhiteEntity> sy9 = uq5.n;
            Intrinsics.checkNotNull(sy9);
            return sy9;
        }
    }

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<j65<DomainWhiteEntity>> {
        final /* synthetic */ uq5 this$0;

        /* compiled from: DomainWhiteLogic.kt */
        /* loaded from: classes6.dex */
        public static final class a extends Lambda implements Function0<List<? extends DomainWhiteEntity>> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            /* Return type fixed from 'java.util.List<com.heytap.httpdns.whilteList.DomainWhiteEntity>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends DomainWhiteEntity> invoke() {
                return this.this$0.this$0.k.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(uq5 uq5) {
            super(0);
            this.this$0 = uq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j65<DomainWhiteEntity> invoke() {
            k65 d = ((sy9) this.this$0.b.getValue()).d(new a(this));
            d.getClass();
            Intrinsics.checkNotNullParameter("white_domain_cache_key", "key");
            d.f6171a = "white_domain_cache_key";
            return d;
        }
    }

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<j0c> {
        final /* synthetic */ uq5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(uq5 uq5) {
            super(0);
            this.this$0 = uq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.j.d;
        }
    }

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            qx9.k.getClass();
            l3a l3a = (l3a) qx9.c.b(l3a.class);
            String c = l3a != null ? l3a.c() : null;
            return c != null ? c : "";
        }
    }

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<vui<DomainWhiteEntity>> {
        final /* synthetic */ uq5 this$0;

        /* compiled from: DomainWhiteLogic.kt */
        /* loaded from: classes6.dex */
        public static final class a extends Lambda implements Function0<List<? extends DomainWhiteEntity>> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            /* Return type fixed from 'java.util.List<com.heytap.httpdns.whilteList.DomainWhiteEntity>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends DomainWhiteEntity> invoke() {
                List<DomainWhiteEntity> list;
                if (this.this$0.this$0.c.compareAndSet(false, true)) {
                    this.this$0.this$0.a().i("WhiteDnsLogic", "send white list request.", null, new Object[0]);
                    uq5 uq5 = this.this$0.this$0;
                    pp5 pp5 = uq5.l;
                    if (pp5 == null || (list = (List) pp5.a((yp5) uq5.e.getValue())) == null) {
                        list = CollectionsKt.emptyList();
                    } else if (true ^ list.isEmpty()) {
                        this.this$0.this$0.k.f(list);
                        uq5 uq52 = this.this$0.this$0;
                        synchronized (uq52) {
                            uq52.j.e.edit().putLong("dn_list_pull_time", ram.a()).apply();
                        }
                        j0c a2 = this.this$0.this$0.a();
                        StringBuilder sb = new StringBuilder("get white list from net ,size is ");
                        sb.append(list.size());
                        sb.append(",update time ");
                        String format = new SimpleDateFormat("yy-MM-dd HH:mm:ss-SSS").format(new Date());
                        Intrinsics.checkNotNullExpressionValue(format, "format.format(date)");
                        sb.append(format);
                        j0c.b(a2, "WhiteDnsLogic", sb.toString(), null, 12);
                    }
                    this.this$0.this$0.c.set(false);
                    return list;
                }
                this.this$0.this$0.a().i("WhiteDnsLogic", "has already request white ..", null, new Object[0]);
                return CollectionsKt.emptyList();
            }
        }

        /* compiled from: DomainWhiteLogic.kt */
        /* loaded from: classes6.dex */
        public static final class b extends Lambda implements Function0<Boolean> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            /* Return type fixed from 'boolean' to match base method */
            /* JADX WARN: Type inference failed for: r0v3, types: [boolean, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return this.this$0.this$0.c();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(uq5 uq5) {
            super(0);
            this.this$0 = uq5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final vui<DomainWhiteEntity> invoke() {
            wui c = ((sy9) this.this$0.b.getValue()).c(new a(this));
            c.b(new b(this));
            c.c();
            return c;
        }
    }

    /* compiled from: DomainWhiteLogic.kt */
    /* loaded from: classes6.dex */
    public static final class f extends Lambda implements Function0<yp5<List<? extends DomainWhiteEntity>>> {
        final /* synthetic */ uq5 this$0;

        /* compiled from: DomainWhiteLogic.kt */
        /* loaded from: classes6.dex */
        public static final class a extends Lambda implements Function1<xyj, List<? extends DomainWhiteEntity>> {
            final /* synthetic */ yp5 $this_run;
            final /* synthetic */ f this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(yp5 yp5, f fVar) {
                super(1);
                this.$this_run = yp5;
                this.this$0 = fVar;
            }

            public final List<DomainWhiteEntity> invoke(xyj xyj) {
                String str;
                List list;
                ArrayList arrayList = null;
                if (xyj == null || !xyj.b) {
                    uq5 uq5 = this.this$0.this$0;
                    String str2 = this.$this_run.c;
                    String str3 = xyj != null ? xyj.d : null;
                    l1a l1a = uq5.m;
                    if (l1a != null) {
                        l1a.d(false, str2, "", uq5.h.d, uq5.j.f.d(), uq5.i.aug(), str3);
                    }
                } else {
                    uq5 uq52 = this.this$0.this$0;
                    String str4 = this.$this_run.c;
                    String str5 = xyj.d;
                    l1a l1a2 = uq52.m;
                    if (l1a2 != null) {
                        l1a2.d(true, str4, "", uq52.h.d, uq52.j.f.d(), uq52.i.aug(), str5);
                    }
                }
                if (!(xyj == null || (str = xyj.c) == null || (list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (!StringsKt.isBlank((String) obj)) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new DomainWhiteEntity((String) it.next(), 0, 2, null));
                    }
                }
                return arrayList;
            }
        }

        /* compiled from: DomainWhiteLogic.kt */
        /* loaded from: classes6.dex */
        public static final class b extends Lambda implements Function1<List<? extends DomainWhiteEntity>, Boolean> {
            public static final b INSTANCE = new b();

            public b() {
                super(1);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(List<? extends DomainWhiteEntity> list) {
                return Boolean.valueOf(invoke((List<DomainWhiteEntity>) list));
            }

            public final boolean invoke(List<DomainWhiteEntity> list) {
                List<DomainWhiteEntity> list2 = list;
                return true ^ (list2 == null || list2.isEmpty());
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(uq5 uq5) {
            super(0);
            this.this$0 = uq5;
        }

        /* Return type fixed from 'com.oplus.aiunit.vision.yp5<java.util.List<com.heytap.httpdns.whilteList.DomainWhiteEntity>>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final yp5<List<? extends DomainWhiteEntity>> invoke() {
            yp5<List<? extends DomainWhiteEntity>> yp5 = new yp5<>("/getDNList", true, MapsKt.mutableMapOf(new Pair("TAP-APP", (String) this.this$0.d.getValue())), false, 24);
            b bVar = b.INSTANCE;
            Intrinsics.checkNotNullParameter(bVar, TrackHelper.KEY_ACTION_NAME);
            yp5.b = bVar;
            a aVar = new a(yp5, this);
            Intrinsics.checkNotNullParameter(aVar, TrackHelper.KEY_ACTION_NAME);
            yp5.f12655a = aVar;
            return yp5;
        }
    }

    public uq5(wb7 wb7, HttpDnsConfig httpDnsConfig, wh5 wh5, w0a w0a, pp5 pp5, l1a l1a) {
        Intrinsics.checkNotNullParameter(wb7, "dnsEnv");
        Intrinsics.checkNotNullParameter(httpDnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "databaseHelper");
        this.h = wb7;
        this.i = httpDnsConfig;
        this.j = wh5;
        this.k = w0a;
        this.l = pp5;
        this.m = l1a;
    }

    public final j0c a() {
        return (j0c) this.f10937a.getValue();
    }

    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        long j = this.j.e.getLong("dn_list_pull_time", 0);
        Iterable<DomainWhiteEntity> iterable = ((j65) this.f.getValue()).get();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (DomainWhiteEntity domainWhiteEntity : iterable) {
            arrayList.add(domainWhiteEntity.getHost());
        }
        boolean contains = arrayList.contains(str);
        Lazy lazy = this.g;
        if (contains) {
            j0c a2 = a();
            j0c.b(a2, "WhiteDnsLogic", "host:" + str + " hit cache ,last update time is " + j, null, 12);
            if (j == 0) {
                ((vui) lazy.getValue()).a();
            }
            return true;
        }
        if (j == 0 || arrayList.isEmpty()) {
            j0c a3 = a();
            StringBuilder a4 = yxh.a("host:", str, " not hit cache，local size is ");
            a4.append(arrayList.size());
            a4.append(",last update time is ");
            a4.append(j);
            a4.append(" and will send request ");
            j0c.b(a3, "WhiteDnsLogic", a4.toString(), null, 12);
            ((vui) lazy.getValue()).a();
        } else {
            j0c a5 = a();
            j0c.b(a5, "WhiteDnsLogic", "host:" + str + " cache not hit ,last update time is " + j, null, 12);
        }
        return false;
    }

    public final synchronized boolean c() {
        boolean z;
        if (ram.a() - this.j.e.getLong("dn_list_pull_time", 0) >= 604800000) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final boolean d() {
        List<DomainWhiteEntity> list;
        boolean z = true;
        if (!this.c.compareAndSet(false, true)) {
            return false;
        }
        Boolean bool = null;
        j0c.b(a(), "WhiteDnsLogic", "resend white list request.", null, 12);
        pp5 pp5 = this.l;
        if (!(pp5 == null || (list = (List) pp5.a((yp5) this.e.getValue())) == null)) {
            j0c a2 = a();
            StringBuilder sb = new StringBuilder("refresh white list from net ,size is ");
            nd5.a(list, sb, ",update time ");
            Lazy lazy = ram.f9351a;
            String format = new SimpleDateFormat("yy-MM-dd HH:mm:ss-SSS").format(new Date());
            Intrinsics.checkNotNullExpressionValue(format, "format.format(date)");
            sb.append(format);
            j0c.b(a2, "WhiteDnsLogic", sb.toString(), null, 12);
            if (!list.isEmpty()) {
                this.k.f(list);
                synchronized (this) {
                    this.j.e.edit().putLong("dn_list_pull_time", ram.a()).apply();
                }
                ((sy9) this.b.getValue()).b().a("white_domain_cache_key", list);
                k79 k79 = k79.b;
                List<DomainWhiteEntity> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (DomainWhiteEntity domainWhiteEntity : list2) {
                    arrayList.add(domainWhiteEntity.getHost());
                }
                k79.a(arrayList);
                for (DomainWhiteEntity domainWhiteEntity2 : list2) {
                    String f2 = this.j.f.f();
                    String host = domainWhiteEntity2.getHost();
                    Intrinsics.checkNotNullParameter(host, "host");
                    String aug = this.i.aug();
                    if (StringsKt.isBlank(aug)) {
                        aug = "-1";
                    }
                    String a3 = fq.a(host, f2, aug);
                    ExecutorService executorService = this.j.g;
                    Intrinsics.checkNotNullParameter(executorService, "executor");
                    if (gp5.f == null) {
                        synchronized (gp5.class) {
                            if (gp5.f == null) {
                                Intrinsics.checkNotNullParameter(executorService, "executor");
                                Intrinsics.checkNotNullParameter(executorService, "executor");
                                gp5.f = new i5n(executorService);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                    sy9<AddressInfo> sy9 = gp5.f;
                    Intrinsics.checkNotNull(sy9);
                    Iterator<T> it = sy9.b().get(a3).iterator();
                    while (it.hasNext()) {
                        ((AddressInfo) it.next()).setLatelyIp(null);
                    }
                }
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
        }
        this.c.set(false);
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }
}
