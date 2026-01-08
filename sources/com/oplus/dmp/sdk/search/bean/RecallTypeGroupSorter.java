package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class RecallTypeGroupSorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecallTypeGroupSorter(RecallTypeSorter recallTypeSorter, List<? extends RecallStrategy> list, Map<List<RecallStrategy>, ? extends Sorter> map) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(recallTypeSorter, "mainSorter");
        Intrinsics.checkNotNullParameter(list, "totalStrategy");
        Intrinsics.checkNotNullParameter(map, "subSorters");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<List<RecallStrategy>, ? extends Sorter> entry : map.entrySet()) {
            linkedHashMap.put(Integer.valueOf(SorterKt.toRecallTypes(entry.getKey(), list)), entry.getValue());
        }
        String json = GsonHelper.toJson(MapsKt.mapOf(TuplesKt.to("mainSorter", recallTypeSorter), TuplesKt.to("subSorters", linkedHashMap)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.field = json;
    }

    public final String getField() {
        return this.field;
    }
}
