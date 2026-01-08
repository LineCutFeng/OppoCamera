package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class RecallStrategyScoreSorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public RecallStrategyScoreSorter(DefaultRecallStrategy defaultRecallStrategy, List<? extends RecallStrategy> list) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(defaultRecallStrategy, "defaultRecallStrategy");
        Intrinsics.checkNotNullParameter(list, "allRecallStrategy");
        this.field = String.valueOf(list.indexOf(defaultRecallStrategy));
    }

    public final String getField() {
        return this.field;
    }
}
