package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PersonalFilterController.kt */
@SourceDebugExtension({"SMAP\nPersonalFilterController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonalFilterController.kt\ncom/oplus/gallery/business_lib/controller/PersonalFilterController$handleFilterResult$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n1855#2:129\n1855#2,2:130\n1855#2,2:132\n1856#2:134\n*S KotlinDebug\n*F\n+ 1 PersonalFilterController.kt\ncom/oplus/gallery/business_lib/controller/PersonalFilterController$handleFilterResult$1\n*L\n49#1:129\n51#1:130,2\n54#1:132,2\n49#1:134\n*E\n"})
/* loaded from: classes8.dex */
public final class b3f extends Lambda implements Function0<Unit> {
    final /* synthetic */ Map<DataFilterType$DataFilterProperty, Set<Integer>> $filterSelects;
    final /* synthetic */ d3f this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty, ? extends java.util.Set<java.lang.Integer>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b3f(d3f d3f, Map<DataFilterType$DataFilterProperty, ? extends Set<Integer>> map) {
        super(0);
        this.this$0 = d3f;
        this.$filterSelects = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        shc mediaSet;
        List<dh0> invoke = this.this$0.f3103a.invoke();
        if (invoke != null) {
            Map<DataFilterType$DataFilterProperty, Set<Integer>> map = this.$filterSelects;
            for (dh0 dh0 : invoke) {
                if (!(dh0 == null || (mediaSet = dh0.getMediaSet()) == null)) {
                    HashMap<String, HashMap<DataFilterType$DataFilterProperty, Set<Integer>>> hashMap = b45.f2212a;
                    String fue = mediaSet.b.toString();
                    Intrinsics.checkNotNullParameter(fue, "path");
                    HashMap<String, HashMap<DataFilterType$DataFilterProperty, Set<Integer>>> hashMap2 = b45.f2212a;
                    synchronized (hashMap2) {
                        HashMap<DataFilterType$DataFilterProperty, Set<Integer>> hashMap3 = hashMap2.get(fue);
                        if (hashMap3 != null) {
                            hashMap3.clear();
                        }
                        kg8.c("DataFilterStorage", 5, new a45(fue));
                        Unit unit = Unit.INSTANCE;
                    }
                }
                Set<Integer> set = map.get(DataFilterType$DataFilterProperty.MEDIA_TYPE);
                if (set != null) {
                    for (Number number : set) {
                        int intValue = number.intValue();
                        if (dh0 != null) {
                            dh0.g(DataFilterType$DataFilterProperty.MEDIA_TYPE, intValue);
                        }
                    }
                }
                Set<Integer> set2 = map.get(DataFilterType$DataFilterProperty.OTHER);
                if (set2 != null) {
                    for (Number number2 : set2) {
                        int intValue2 = number2.intValue();
                        if (dh0 != null) {
                            dh0.g(DataFilterType$DataFilterProperty.OTHER, intValue2);
                        }
                    }
                }
            }
        }
    }
}
