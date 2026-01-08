package com.oplus.aiunit.vision;

import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.env.HttpDnsConfig;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsCombineLogic.kt */
/* loaded from: classes6.dex */
public final class cp5 {

    /* renamed from: a  reason: collision with root package name */
    public final rq5 f2935a;
    public final gp5 b;
    public final Lazy c = LazyKt.lazy(new c(this));
    public final ConcurrentSkipListSet<String> d = new ConcurrentSkipListSet<>();
    public final wb7 e;
    public final HttpDnsConfig f;
    public final wh5 g;
    public final w0a h;
    public final pp5 i;
    public final l1a j;

    /* compiled from: DnsCombineLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ AddressInfo $addressInfo;
        final /* synthetic */ cp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cp5 cp5, AddressInfo addressInfo) {
            super(0);
            this.this$0 = cp5;
            this.$addressInfo = addressInfo;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.h.d(this.$addressInfo);
        }
    }

    /* compiled from: DnsCombineLogic.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
        }
    }

    /* compiled from: DnsCombineLogic.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<j0c> {
        final /* synthetic */ cp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cp5 cp5) {
            super(0);
            this.this$0 = cp5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j0c invoke() {
            return this.this$0.g.d;
        }
    }

    /* compiled from: DnsCombineLogic.kt */
    /* loaded from: classes6.dex */
    public static final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0 f2936a;
        public final /* synthetic */ Function0 b;

        public d(Function0 function0, e eVar) {
            this.f2936a = function0;
            this.b = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2936a.invoke();
            this.b.invoke();
        }
    }

    /* compiled from: DnsCombineLogic.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ AddressInfo $addressInfo;
        final /* synthetic */ boolean $refreshSet;
        final /* synthetic */ boolean $sleep;
        final /* synthetic */ cp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cp5 cp5, AddressInfo addressInfo, boolean z, boolean z2) {
            super(0);
            this.this$0 = cp5;
            this.$addressInfo = addressInfo;
            this.$sleep = z;
            this.$refreshSet = z2;
        }

        /* Return type fixed from 'boolean' to match base method */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
        /* JADX WARNING: Removed duplicated region for block: B:67:0x0194  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x0289  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke() {
            /*
            // Method dump skipped, instructions count: 700
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cp5.e.invoke():boolean");
        }
    }

    public cp5(wb7 wb7, HttpDnsConfig httpDnsConfig, wh5 wh5, w0a w0a, pp5 pp5, l1a l1a) {
        Intrinsics.checkNotNullParameter(wb7, "dnsEnv");
        Intrinsics.checkNotNullParameter(httpDnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "databaseHelper");
        this.e = wb7;
        this.f = httpDnsConfig;
        this.g = wh5;
        this.h = w0a;
        this.i = pp5;
        this.j = l1a;
        this.f2935a = new rq5(httpDnsConfig, wh5, w0a);
        this.b = new gp5(httpDnsConfig, wh5, w0a);
    }

    public static boolean d(IpInfo ipInfo, int i, String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (ipInfo.isFailedRecently(1800000) || i != ipInfo.getPort()) {
            return false;
        }
        String carrier = ipInfo.getCarrier();
        String str3 = "";
        if (str2 == null) {
            str2 = str3;
        }
        if (!(StringsKt__StringsJVMKt.equals(carrier, str2, true))) {
            return false;
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String dnUnitSet = ipInfo.getDnUnitSet();
            if (dnUnitSet == null || StringsKt.isBlank(dnUnitSet)) {
                z2 = true;
            }
            if (!z2) {
                String dnUnitSet2 = ipInfo.getDnUnitSet();
                if (dnUnitSet2 != null) {
                    str3 = dnUnitSet2;
                }
                return StringsKt__StringsJVMKt.equals(str3, str, true);
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:194:0x017a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x0427 A[EDGE_INSN: B:225:0x0427->B:170:0x0427 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0177  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.Triple<java.lang.Integer, java.util.List<okhttp3.httpdns.IpInfo>, kotlin.jvm.functions.Function0<kotlin.Unit>> a(com.oplus.aiunit.vision.kp5 r37, java.lang.String r38) {
        /*
        // Method dump skipped, instructions count: 1169
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cp5.a(com.oplus.aiunit.vision.kp5, java.lang.String):kotlin.Triple");
    }

    public final AddressInfo b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        gp5 gp5 = this.b;
        gp5.getClass();
        Intrinsics.checkNotNullParameter(str, "host");
        String f = ((l8a) gp5.b.getValue()).f();
        String a2 = gp5.a(str, f);
        k65 d2 = ((sy9) gp5.f4691a.getValue()).d(new hp5(gp5, str, f));
        d2.b(a2);
        return (AddressInfo) CollectionsKt.firstOrNull((List<? extends Object>) d2.get());
    }

    public final j0c c() {
        return (j0c) this.c.getValue();
    }

    public final boolean e(AddressInfo addressInfo, boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(addressInfo, "addressInfo");
        Intrinsics.checkNotNullParameter(function0, "actionBefore");
        e eVar = new e(this, addressInfo, z, z3);
        if (z2) {
            function0.invoke();
            return eVar.invoke().booleanValue();
        }
        this.g.g.execute(new d(function0, eVar));
        return false;
    }

    public final boolean f(String str, boolean z, boolean z2, boolean z3, Function0<Unit> function0) {
        AddressInfo addressInfo;
        Intrinsics.checkNotNullParameter(str, "host");
        Intrinsics.checkNotNullParameter(function0, "actionBefore");
        String f = this.g.f.f();
        AddressInfo b2 = b(str);
        if (b2 != null) {
            addressInfo = b2;
        } else {
            int value = DnsType.TYPE_HTTP.value();
            if (f == null) {
                f = "";
            }
            addressInfo = new AddressInfo(str, value, f, 0, null, null, 0, 120, null);
        }
        return e(addressInfo, z, z2, z3, function0);
    }
}
