package com.oplus.dmp.sdk.search.bean;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({"SMAP\nSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sorter.kt\ncom/oplus/dmp/sdk/search/bean/SorterKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1549#2:194\n1620#2,3:195\n*S KotlinDebug\n*F\n+ 1 Sorter.kt\ncom/oplus/dmp/sdk/search/bean/SorterKt\n*L\n177#1:194\n177#1:195,3\n*E\n"})
/* loaded from: classes5.dex */
public final class SorterKt {
    /* access modifiers changed from: private */
    public static final int toRecallTypes(List<? extends RecallStrategy> list, List<? extends RecallStrategy> list2) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (RecallStrategy recallStrategy : list) {
            arrayList.add(Integer.valueOf(list2.indexOf(recallStrategy)));
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= 1 << ((Number) it.next()).intValue();
        }
        return i;
    }
}
