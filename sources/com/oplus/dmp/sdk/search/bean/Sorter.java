package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public abstract class Sorter {
    private final String name;
    private final SortOrder order;

    public /* synthetic */ Sorter(SortOrder sortOrder, DefaultConstructorMarker defaultConstructorMarker) {
        this(sortOrder);
    }

    public final String getName() {
        return this.name;
    }

    public final SortOrder getOrder() {
        return this.order;
    }

    private Sorter(SortOrder sortOrder) {
        this.order = sortOrder;
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.name = simpleName;
    }

    public /* synthetic */ Sorter(SortOrder sortOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SortOrder.DESC : sortOrder, null);
    }
}
