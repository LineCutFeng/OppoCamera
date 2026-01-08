package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionResponseFilter.kt */
/* loaded from: classes7.dex */
public final class x13 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<xt0> $filteredByCaptionEmbeddingList;
    final /* synthetic */ v43 $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x13(v43 v43, List<xt0> list) {
        super(0);
        this.$response = v43;
        this.$filteredByCaptionEmbeddingList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d = CollectionsKt.toMutableList((Collection) this.$filteredByCaptionEmbeddingList);
    }
}
