package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Keep
@SourceDebugExtension({"SMAP\nSorter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sorter.kt\ncom/oplus/dmp/sdk/search/bean/RecallTypeSorter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1549#2:194\n1620#2,3:195\n*S KotlinDebug\n*F\n+ 1 Sorter.kt\ncom/oplus/dmp/sdk/search/bean/RecallTypeSorter\n*L\n92#1:194\n92#1:195,3\n*E\n"})
/* loaded from: classes5.dex */
public final class RecallTypeSorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecallTypeSorter(List<? extends RecallStrategy> list, List<? extends List<? extends RecallStrategy>> list2) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(list, "totalStrategy");
        Intrinsics.checkNotNullParameter(list2, "stages");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(SorterKt.toRecallTypes((List) it.next(), list)));
        }
        this.field = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public final String getField() {
        return this.field;
    }
}
