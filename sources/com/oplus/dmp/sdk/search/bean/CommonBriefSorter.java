package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class CommonBriefSorter extends Sorter {
    private final String field;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CommonBriefSorter(String str, SortOrder sortOrder) {
        super(sortOrder, null);
        Intrinsics.checkNotNullParameter(str, "field");
        Intrinsics.checkNotNullParameter(sortOrder, "order");
        this.field = str;
    }

    public final String getField() {
        return this.field;
    }

    public /* synthetic */ CommonBriefSorter(String str, SortOrder sortOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? SortOrder.DESC : sortOrder);
    }
}
