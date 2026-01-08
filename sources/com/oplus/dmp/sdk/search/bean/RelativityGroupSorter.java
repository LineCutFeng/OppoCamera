package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import com.oplus.dmp.sdk.common.utils.GsonHelper;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class RelativityGroupSorter extends Sorter {
    public static final Companion Companion = new Companion(null);
    public static final int EQUAL_TO_RELATIVITY = 1;
    public static final int GREATER_THAN_RELATIVITY = 2;
    public static final int LESS_THAN_RELATIVITY = 0;
    private final String field;

    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RelativityGroupSorter(RelativitySorter relativitySorter, Map<Integer, ? extends Sorter> map) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(relativitySorter, "mainSorter");
        Intrinsics.checkNotNullParameter(map, "subSorterMap");
        String json = GsonHelper.toJson(MapsKt.mapOf(TuplesKt.to("mainSorter", relativitySorter), TuplesKt.to("subSorters", map)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.field = json;
    }

    public final String getField() {
        return this.field;
    }
}
