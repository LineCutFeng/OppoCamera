package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.viewmodel.limit.SelectLimitType;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SidePaneSelectionModel.kt */
@SourceDebugExtension({"SMAP\nSidePaneSelectionModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SidePaneSelectionModel.kt\ncom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSelectionModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,131:1\n1855#2,2:132\n*S KotlinDebug\n*F\n+ 1 SidePaneSelectionModel.kt\ncom/coloros/gallery3d/app/sidepane/viewmodel/SidePaneSelectionModel\n*L\n67#1:132,2\n*E\n"})
/* loaded from: classes5.dex */
public final class jmk implements sla<fue> {

    /* renamed from: a  reason: collision with root package name */
    public fue f5957a;
    public final CopyOnWriteArraySet<hbe<fue>> b = new CopyOnWriteArraySet<>();

    public jmk(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "path");
        this.f5957a = fue;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object>] */
    @Override // com.oplus.aiunit.vision.sla
    public final void A(Function1<? super Continuation<? super Set<? extends fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.Set<com.oplus.aiunit.vision.fue>] */
    @Override // com.oplus.aiunit.vision.sla
    public final void a(Set<? extends fue> set) {
        Intrinsics.checkNotNullParameter(set, "items");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlin.jvm.functions.Function1<? super java.util.Set<com.oplus.aiunit.vision.fue>, kotlin.Unit>] */
    @Override // com.oplus.aiunit.vision.sla
    public final void b(Function1<? super Set<? extends fue>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "completedHandle");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.fue>] */
    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType d(List<? extends fue> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        return SelectLimitType.NO_LIMIT;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void e(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void g(Set set, Set set2) {
        Intrinsics.checkNotNullParameter(set, "positions");
        Intrinsics.checkNotNullParameter(set2, "data");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void h(hbe<fue> hbe) {
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        this.b.add(hbe);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.sla
    public final boolean i(fue fue) {
        fue fue2 = fue;
        Intrinsics.checkNotNullParameter(fue2, "data");
        return Intrinsics.areEqual(fue2, this.f5957a);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<fue> l(int i, int i2, boolean z) {
        return SetsKt.setOf(this.f5957a);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void m(a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.sla
    public final void n(int i, fue fue, boolean z) {
        fue fue2 = fue;
        Intrinsics.checkNotNullParameter(fue2, "data");
        this.f5957a = fue2;
        Iterator<hbe<fue>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onSelectItemChange(i, true);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType o(fue fue) {
        Intrinsics.checkNotNullParameter(fue, "data");
        return SelectLimitType.NO_LIMIT;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final Set<fue> p(boolean z) {
        return SetsKt.setOf(this.f5957a);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final int q(int i, boolean z) {
        return 1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, java.lang.Object, boolean] */
    @Override // com.oplus.aiunit.vision.sla
    public final void r(int i, fue fue, boolean z) {
        Intrinsics.checkNotNullParameter(fue, "data");
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super java.util.Set<com.oplus.aiunit.vision.fue>>, ? extends java.lang.Object>] */
    @Override // com.oplus.aiunit.vision.sla
    public final void t(Function1<? super Continuation<? super Set<? extends fue>>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(function1, "getAll");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void u(Map<SelectLimitType, ? extends jnb<Object>> map) {
        Intrinsics.checkNotNullParameter(map, "selectLimitRule");
    }

    @Override // com.oplus.aiunit.vision.sla
    public final SelectLimitType v(int i) {
        return SelectLimitType.NO_LIMIT;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void w(hbe<fue> hbe) {
        Intrinsics.checkNotNullParameter(hbe, "onSelectionListener");
        this.b.remove(hbe);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final tqj<fue> x() {
        return new tqj<>(null);
    }

    @Override // com.oplus.aiunit.vision.sla
    public final int y(int i) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final boolean z() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.sla
    public final void j() {
    }
}
