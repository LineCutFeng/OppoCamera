package com.oplus.aiunit.vision;

import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.httpdns.env.HttpDnsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* compiled from: DomainUnitLogic.kt */
/* loaded from: classes6.dex */
public final class rq5 {
    public static volatile sy9<DomainUnitEntity> f;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f9575a = LazyKt.lazy(new sq5(this));
    public final Lazy b = LazyKt.lazy(new qq5(this));
    public final HttpDnsConfig c;
    public final wh5 d;
    public final w0a e;

    /* compiled from: DomainUnitLogic.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<List<? extends DomainUnitEntity>> {
        final /* synthetic */ String $host;
        final /* synthetic */ rq5 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(rq5 rq5, String str) {
            super(0);
            this.this$0 = rq5;
            this.$host = str;
        }

        /* Return type fixed from 'java.util.List<com.heytap.httpdns.domainUnit.DomainUnitEntity>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends DomainUnitEntity> invoke() {
            Iterable iterable;
            String aug = this.this$0.c.aug();
            w0a w0a = this.this$0.e;
            String str = this.$host;
            w0a.getClass();
            Intrinsics.checkNotNullParameter(str, "host");
            try {
                iterable = w0a.a().f(new xai("host = ?", new String[]{str}, null, "10000", 115), DomainUnitEntity.class);
                if (iterable == null) {
                    iterable = CollectionsKt.emptyList();
                }
            } catch (Exception unused) {
                j0c j0c = w0a.d;
                if (j0c != null) {
                    j0c.i("HttpDnsDao", "getDnUnitSet sqlite error", null, new Object[0]);
                }
                iterable = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (Intrinsics.areEqual(((DomainUnitEntity) obj).getAug(), aug)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (Intrinsics.areEqual(((DomainUnitEntity) next).getAdg(), this.this$0.d.f.d())) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
    }

    public rq5(HttpDnsConfig httpDnsConfig, wh5 wh5, w0a w0a) {
        Intrinsics.checkNotNullParameter(httpDnsConfig, "dnsConfig");
        Intrinsics.checkNotNullParameter(wh5, "deviceResource");
        Intrinsics.checkNotNullParameter(w0a, "databaseHelper");
        this.c = httpDnsConfig;
        this.d = wh5;
        this.e = w0a;
    }

    public final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        String aug = this.c.aug();
        if (StringsKt.isBlank(aug)) {
            aug = "-1";
        }
        return mu4.b(str, '#', aug);
    }

    public final String b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        String a2 = a(str);
        k65 d = ((sy9) this.b.getValue()).d(new a(this, str));
        d.b(a2);
        DomainUnitEntity domainUnitEntity = (DomainUnitEntity) CollectionsKt.firstOrNull((List<? extends Object>) d.get());
        if (domainUnitEntity != null) {
            return domainUnitEntity.getDnUnitSet();
        }
        return null;
    }
}
