package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SolutionManager.kt */
@SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,417:1\n453#2:418\n403#2:419\n526#2:422\n511#2,6:423\n526#2:430\n511#2,6:431\n1238#3,2:420\n1241#3:429\n1855#3,2:437\n*S KotlinDebug\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions\n*L\n332#1:418\n332#1:419\n333#1:422\n333#1:423,6\n342#1:430\n342#1:431,6\n332#1:420,2\n332#1:429\n365#1:437,2\n*E\n"})
/* loaded from: classes8.dex */
public final class h44 implements d0l {

    /* renamed from: a  reason: collision with root package name */
    public final Map<SolutionType, Map<Integer, List<szk>>> f4908a;
    public final List<Uri> b;
    public final Lazy c = LazyKt.lazy(new a(this));
    public final Lazy d = LazyKt.lazy(new b(this));
    public final LinkedHashMap e = new LinkedHashMap();

    /* compiled from: SolutionManager.kt */
    @SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions$_count$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,417:1\n135#2,9:418\n215#2:427\n135#2,9:428\n215#2:437\n216#2:439\n144#2:440\n216#2:442\n144#2:443\n1#3:438\n1#3:441\n1#3:444\n*S KotlinDebug\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions$_count$2\n*L\n303#1:418,9\n303#1:427\n304#1:428,9\n304#1:437\n304#1:439\n304#1:440\n303#1:442\n303#1:443\n304#1:438\n303#1:441\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        final /* synthetic */ h44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(h44 h44) {
            super(0);
            this.this$0 = h44;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Map<SolutionType, Map<Integer, List<szk>>> map = this.this$0.f4908a;
            ArrayList<List> arrayList = new ArrayList();
            for (Map.Entry<SolutionType, Map<Integer, List<szk>>> entry : map.entrySet()) {
                entry.getKey();
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<Integer, List<szk>> entry2 : entry.getValue().entrySet()) {
                    entry2.getKey().intValue();
                    arrayList2.add(Integer.valueOf(entry2.getValue().size()));
                }
                arrayList.add(arrayList2);
            }
            int i = 0;
            for (List<Number> list : arrayList) {
                int i2 = 0;
                for (Number number : list) {
                    i2 += number.intValue();
                }
                i += i2;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SolutionManager.kt */
    @SourceDebugExtension({"SMAP\nSolutionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions$_solutions$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,417:1\n76#2:418\n96#2,2:419\n76#2:421\n96#2,5:422\n98#2,3:427\n*S KotlinDebug\n*F\n+ 1 SolutionManager.kt\ncom/oplus/gallery/cobox/solutions/CoBoxSolutions$_solutions$2\n*L\n314#1:418\n314#1:419,2\n315#1:421\n315#1:422,5\n314#1:427,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<List<? extends szk>> {
        final /* synthetic */ h44 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(h44 h44) {
            super(0);
            this.this$0 = h44;
        }

        /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.szk>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final List<? extends szk> invoke() {
            Map<SolutionType, Map<Integer, List<szk>>> map = this.this$0.f4908a;
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<SolutionType, Map<Integer, List<szk>>> entry : map.entrySet()) {
                entry.getKey();
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry<Integer, List<szk>> entry2 : entry.getValue().entrySet()) {
                    entry2.getKey().intValue();
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, entry2.getValue());
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            return arrayList;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.gallery.cobox.solutions.SolutionType, ? extends java.util.Map<java.lang.Integer, ? extends java.util.List<? extends com.oplus.aiunit.vision.szk>>> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends android.net.Uri> */
    /* JADX WARN: Multi-variable type inference failed */
    public h44(Map<SolutionType, ? extends Map<Integer, ? extends List<? extends szk>>> map, List<? extends Uri> list) {
        Intrinsics.checkNotNullParameter(map, "dataSource");
        Intrinsics.checkNotNullParameter(list, "directories");
        this.f4908a = map;
        this.b = list;
    }

    @Override // com.oplus.aiunit.vision.d0l
    public final h44 a(SolutionType solutionType) {
        boolean z;
        Intrinsics.checkNotNullParameter(solutionType, "type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<SolutionType, Map<Integer, List<szk>>> entry : this.f4908a.entrySet()) {
            SolutionType key = entry.getKey();
            entry.getValue();
            if (key == solutionType) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new h44(linkedHashMap, this.b);
    }

    @Override // com.oplus.aiunit.vision.d0l
    public final h44 b(int i) {
        boolean z;
        Map<SolutionType, Map<Integer, List<szk>>> map = this.f4908a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            SolutionType solutionType = (SolutionType) entry.getKey();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                int intValue = ((Number) entry2.getKey()).intValue();
                List list = (List) entry2.getValue();
                if (intValue == i) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            linkedHashMap.put(key, linkedHashMap2);
        }
        return new h44(linkedHashMap, this.b);
    }

    @Override // com.oplus.aiunit.vision.d0l
    public final List<szk> g() {
        return (List) this.d.getValue();
    }

    @Override // com.oplus.aiunit.vision.d0l
    public final int getCount() {
        return ((Number) this.c.getValue()).intValue();
    }
}
