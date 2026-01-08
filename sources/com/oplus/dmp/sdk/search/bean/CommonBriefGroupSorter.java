package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class CommonBriefGroupSorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBriefGroupSorter(CommonBriefSorter commonBriefSorter, Map<String, ? extends Sorter> map) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(commonBriefSorter, "mainSorter");
        Intrinsics.checkNotNullParameter(map, "subSorters");
        String json = GsonHelper.toJson(MapsKt.mapOf(TuplesKt.to("mainSorter", commonBriefSorter), TuplesKt.to("subSorters", map)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.field = json;
    }
}
