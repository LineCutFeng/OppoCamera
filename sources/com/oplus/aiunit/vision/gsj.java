package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SelectionAlbumWithSortFragment.kt */
/* loaded from: classes8.dex */
public final class gsj extends Lambda implements Function0<String> {
    final /* synthetic */ List<fue> $paths;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gsj(List<fue> list) {
        super(0);
        this.$paths = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSelectedOrderedPathsChanged] paths=" + this.$paths;
    }
}
