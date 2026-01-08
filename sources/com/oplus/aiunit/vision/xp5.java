package com.oplus.aiunit.vision;

import com.heytap.httpdns.serverHost.ServerHostInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DnsServerHostGet.kt */
/* loaded from: classes6.dex */
public final class xp5 {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f12214a = LazyKt.lazy(new b(this));
    public final wb7 b;
    public final a c;

    /* compiled from: DnsServerHostGet.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public Function0<String> f12215a;
        public Function0<String> b;
        public Function1<? super String, ? extends List<ServerHostInfo>> c;
        public Function0<? extends List<String>> d;
    }

    /* compiled from: DnsServerHostGet.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ xp5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(xp5 xp5) {
            super(0);
            this.this$0 = xp5;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str = syj.f10138a;
            return syj.b(this.this$0.b);
        }
    }

    public xp5(wb7 wb7, a aVar) {
        this.b = wb7;
        this.c = aVar;
    }
}
