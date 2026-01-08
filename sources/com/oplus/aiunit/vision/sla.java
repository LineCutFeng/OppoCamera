package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: ISelectionModel.kt */
/* loaded from: classes8.dex */
public interface sla<Data> {

    /* compiled from: ISelectionModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        public static /* synthetic */ int b(sla sla, int i, boolean z, int i2) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            return sla.q(i, z);
        }
    }

    void A(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1);

    void a(Set<? extends Data> set);

    void b(Function1<? super Set<? extends Data>, Unit> function1);

    SelectLimitType d(List<? extends Data> list);

    void e(Set set, Set set2);

    void f();

    void g(Set set, Set set2);

    void h(hbe<Data> hbe);

    boolean i(Data data);

    void j();

    Set<Data> l(int i, int i2, boolean z);

    void m(com.oplus.gallery.framework.abilities.data.model.a<?> aVar);

    void n(int i, Data data, boolean z);

    SelectLimitType o(Data data);

    Set<Data> p(boolean z);

    int q(int i, boolean z);

    void r(int i, Data data, boolean z);

    void t(Function1<? super Continuation<? super Set<? extends Data>>, ? extends Object> function1);

    void u(Map<SelectLimitType, ? extends jnb<Object>> map);

    SelectLimitType v(int i);

    void w(hbe<Data> hbe);

    tqj<Data> x();

    int y(int i);

    boolean z();
}
