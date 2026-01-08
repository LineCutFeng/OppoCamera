package com.oplus.dmp.sdk.search.bean;

import androidx.annotation.Keep;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes5.dex */
public final class FileFolderSorter extends Sorter {
    private final String field;

    public FileFolderSorter() {
        this(null, 1, null);
    }

    public final String getField() {
        return this.field;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FileFolderSorter(SortOrder sortOrder) {
        super(sortOrder, null);
        Intrinsics.checkNotNullParameter(sortOrder, "order");
        this.field = Filter.UNUSED_FIELD;
    }

    public /* synthetic */ FileFolderSorter(SortOrder sortOrder, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? SortOrder.DESC : sortOrder);
    }
}
