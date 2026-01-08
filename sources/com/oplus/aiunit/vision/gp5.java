package com.oplus.aiunit.vision;

import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.env.HttpDnsConfig;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DnsIPServiceLogic.kt */
/* loaded from: classes6.dex */
public final class gp5 {
    public static volatile sy9<AddressInfo> f;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f4691a = LazyKt.lazy(new a(this));
    public final Lazy b = LazyKt.lazy(new b(this));
    public final HttpDnsConfig c;
    public final wh5 d;
    public final w0a e;

    /* compiled from: DnsIPServiceLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<sy9<AddressInfo>> {
        final /* synthetic */ gp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gp5 gp5) {
            super(0);
            this.this$0 = gp5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final sy9<AddressInfo> invoke() {
            ExecutorService executorService = this.this$0.d.g;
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
            return sy9;
        }
    }

    /* compiled from: DnsIPServiceLogic.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<l8a> {
        final /* synthetic */ gp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gp5 gp5) {
            super(0);
            this.this$0 = gp5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l8a invoke() {
            return this.this$0.d.f;
        }
    }

    public gp5(HttpDnsConfig httpDnsConfig, wh5 wh5, w0a w0a) {
        Intrinsics.checkNotNullParameter(httpDnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "database");
        this.c = httpDnsConfig;
        this.d = wh5;
        this.e = w0a;
    }

    public final String a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "host");
        String aug = this.c.aug();
        if (StringsKt.isBlank(aug)) {
            aug = "-1";
        }
        return fq.a(str, str2, aug);
    }
}
