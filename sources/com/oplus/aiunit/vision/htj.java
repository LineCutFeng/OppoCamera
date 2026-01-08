package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionModelProxy.kt */
/* loaded from: classes8.dex */
public final class htj<Data> implements sla<Data> {

    /* renamed from: a  reason: collision with root package name */
    public sla<Data> f5224a;

    @Override // com.oplus.aiunit.vision.sla
    public final void A(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.A(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void a(Set<? extends Data> set) {
        Intrinsics.checkNotNullParameter(set, "items");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.a(set);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void b(Function1<? super Set<? extends Data>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.b(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType d(List<? extends Data> list) {
        SelectLimitType d;
        Intrinsics.checkNotNullParameter(list, "datas");
        sla<Data> sla = this.f5224a;
        if (sla == null || (d = sla.d(list)) == null) {
            return SelectLimitType.NO_LIMIT;
        }
        return d;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void e(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void f() {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.f();
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void g(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void h(hbe<Data> hbe) {
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.h(hbe);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final boolean i(Data data) {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            return sla.i(data);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void j() {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.j();
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<Data> l(int i, int i2, boolean z) {
        Set<Data> l;
        sla<Data> sla = this.f5224a;
        if (sla == null || (l = sla.l(i, i2, z)) == null) {
            return SetsKt.emptySet();
        }
        return l;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void m(a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.m(aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void n(int i, Data data, boolean z) {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.n(i, data, z);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType o(Data data) {
        SelectLimitType o;
        sla<Data> sla = this.f5224a;
        if (sla == null || (o = sla.o(data)) == null) {
            return SelectLimitType.NO_LIMIT;
        }
        return o;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<Data> p(boolean z) {
        Set<Data> p;
        sla<Data> sla = this.f5224a;
        if (sla == null || (p = sla.p(z)) == null) {
            return SetsKt.emptySet();
        }
        return p;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final int q(int i, boolean z) {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            return sla.q(i, z);
        }
        return 0;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void r(int i, Data data, boolean z) {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.r(i, data, z);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void t(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.t(function1);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void u(Map<SelectLimitType, ? extends jnb<Object>> map) {
        Intrinsics.checkNotNullParameter(map, "selectLimitRule");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.u(map);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType v(int i) {
        SelectLimitType v;
        sla<Data> sla = this.f5224a;
        if (sla == null || (v = sla.v(i)) == null) {
            return SelectLimitType.NO_LIMIT;
        }
        return v;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void w(hbe<Data> hbe) {
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            sla.w(hbe);
        }
    }

    @Override // com.oplus.aiunit.vision.sla
    public final tqj<Data> x() {
        return new tqj<>(null);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final int y(int i) {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            return sla.y(i);
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final boolean z() {
        sla<Data> sla = this.f5224a;
        if (sla != null) {
            return sla.z();
        }
        return false;
    }
}
