package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SqliteResponseFilter.kt */
/* loaded from: classes7.dex */
public final class m5l extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<xt0> $filteredByClipList;
    final /* synthetic */ k5l $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m5l(k5l k5l, List<xt0> list) {
        super(0);
        this.$response = k5l;
        this.$filteredByClipList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d = CollectionsKt.toMutableList((Collection) this.$filteredByClipList);
    }
}
