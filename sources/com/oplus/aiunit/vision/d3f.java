package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonalFilterController.kt */
@SourceDebugExtension({"SMAP\nPersonalFilterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalFilterController.kt\ncom/oplus/gallery/business_lib/controller/PersonalFilterController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,128:1\n1855#2,2:129\n1855#2,2:131\n1855#2,2:133\n215#3,2:135\n*S KotlinDebug\n*F\n+ 1 PersonalFilterController.kt\ncom/oplus/gallery/business_lib/controller/PersonalFilterController\n*L\n68#1:129,2\n85#1:131,2\n110#1:133,2\n120#1:135,2\n*E\n"})
/* loaded from: classes8.dex */
public final class d3f implements cia {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<List<dh0>> f3103a;
    public final Function0<Unit> b;
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function0<? extends java.util.List<? extends com.oplus.aiunit.vision.dh0>> */
    /* JADX WARN: Multi-variable type inference failed */
    public d3f(Function0<? extends List<? extends dh0>> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(function0, "modelListInvoke");
        Intrinsics.checkNotNullParameter(function02, "onRefresh");
        this.f3103a = function0;
        this.b = function02;
    }

    public final void a() {
        fue e;
        List<dh0> invoke = this.f3103a.invoke();
        if (invoke != null) {
            for (dh0 dh0 : invoke) {
                if (!(dh0 == null || (e = dh0.e()) == null)) {
                    fue a2 = b2l.a(e, "PersonalFilter");
                    String fue = a2.toString();
                    Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                    if (!b45.a(fue).isEmpty()) {
                        this.c.put(a2, e);
                        b(null, true);
                    }
                }
            }
        }
    }

    public final void b(Function0 function0, boolean z) {
        dh0 dh0;
        fue e;
        boolean z2 = !i().isEmpty();
        kg8.c("PersonalFilterController", 5, new c3f(z2, z));
        LinkedHashMap linkedHashMap = this.c;
        if (!z2 && z) {
            List<dh0> invoke = this.f3103a.invoke();
            if (invoke != null) {
                for (dh0 dh02 : invoke) {
                    if (!(dh02 == null || (e = dh02.e()) == null)) {
                        fue a2 = b2l.a(e, "PersonalFilter");
                        linkedHashMap.put(a2, e);
                        dh02.f(a2);
                    }
                }
            }
            if (function0 != null) {
                function0.invoke();
            }
        } else if (z2 && !z) {
            if (function0 != null) {
                function0.invoke();
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                fue fue = (fue) entry.getValue();
                MediaObject g = j45.g((fue) entry.getKey());
                if (g instanceof dh0) {
                    dh0 = (dh0) g;
                } else {
                    dh0 = null;
                }
                if (dh0 != null) {
                    dh0.f(fue);
                }
            }
        } else if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.cia
    public final void h(LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "filterSelects");
        b(new b3f(this, linkedHashMap), !linkedHashMap.isEmpty());
        this.b.invoke();
    }

    @Override // com.oplus.aiunit.vision.cia
    public final Map<DataFilterType$DataFilterProperty, Set<Integer>> i() {
        boolean z;
        List<dh0> invoke = this.f3103a.invoke();
        if (invoke != null) {
            for (dh0 dh0 : invoke) {
                Map<DataFilterType$DataFilterProperty, Set<Integer>> map = null;
                if (dh0 != null) {
                    shc mediaSet = dh0.getMediaSet();
                    if (mediaSet != null) {
                        map = mediaSet.j0();
                    }
                    if (map == null) {
                        map = MapsKt.emptyMap();
                    }
                }
                if (map == null || map.isEmpty()) {
                    z = false;
                    continue;
                } else {
                    z = true;
                    continue;
                }
                if (z) {
                    return map;
                }
            }
        }
        return MapsKt.emptyMap();
    }
}
