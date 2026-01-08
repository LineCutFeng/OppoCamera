package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: WeightedRRF.kt */
@SourceDebugExtension({"SMAP\nWeightedRRF.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeightedRRF.kt\ncom/oplus/andes/photos/kit/utils/WeightedRRF\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1549#2:112\n1620#2,3:113\n1655#2,8:116\n1194#2,2:124\n1222#2,4:126\n1549#2:130\n1620#2,2:131\n1855#2:133\n350#2,7:134\n1856#2:141\n1622#2:142\n1054#2:143\n1549#2:144\n1620#2,3:145\n1855#2,2:148\n1864#2,3:150\n*S KotlinDebug\n*F\n+ 1 WeightedRRF.kt\ncom/oplus/andes/photos/kit/utils/WeightedRRF\n*L\n38#1:112\n38#1:113,3\n40#1:116,8\n41#1:124,2\n41#1:126,4\n44#1:130\n44#1:131,2\n46#1:133\n48#1:134,7\n46#1:141\n44#1:142\n57#1:143\n57#1:144\n57#1:145,3\n102#1:148,2\n105#1:150,3\n*E\n"})
/* loaded from: classes7.dex */
public final class p1o {
    public static void a(List list, cei cei) {
        Intrinsics.checkNotNullParameter(list, "rankedDocs");
        Intrinsics.checkNotNullParameter(cei, "weightData");
        List<xt0> list2 = list;
        for (xt0 xt0 : list2) {
            xt0.j = 0.0f;
        }
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            xt0 xt02 = (xt0) obj;
            xt02.j = Math.max(xt02.j, cei.b / ((float) ((cei.f2762a + i) + 1)));
            i = i2;
        }
    }

    public static ArrayList b(ArrayList arrayList) {
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "results");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((List) ((Pair) it.next()).getSecond());
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : CollectionsKt.flatten(arrayList2)) {
            if (hashSet.add(Integer.valueOf(((xt0) obj).f12256a))) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10)), 16));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            linkedHashMap.put(Integer.valueOf(((xt0) next).f12256a), next);
        }
        Collection<xt0> values = linkedHashMap.values();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(values, 10));
        for (xt0 xt0 : values) {
            Iterator it3 = arrayList.iterator();
            float f2 = 0.0f;
            while (it3.hasNext()) {
                List list = (List) ((Pair) it3.next()).component2();
                Iterator it4 = list.iterator();
                int i = 0;
                while (true) {
                    if (!it4.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((xt0) it4.next()).f12256a == xt0.f12256a) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        break;
                    }
                    i++;
                }
                if (i == -1) {
                    f = 0.0f;
                } else {
                    f = ((xt0) list.get(i)).j;
                }
                f2 += f;
            }
            xt0.j = f2;
            arrayList4.add(TuplesKt.to(xt0, Float.valueOf(f2)));
        }
        List<Pair> sortedWith = CollectionsKt.sortedWith(arrayList4, new o1o());
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortedWith, 10));
        for (Pair pair : sortedWith) {
            arrayList5.add((xt0) pair.getFirst());
        }
        return arrayList5;
    }
}
