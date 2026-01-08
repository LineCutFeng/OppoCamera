package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionResponseFilter.kt */
/* loaded from: classes7.dex */
public final class t13 extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<xt0> $filteredList;
    final /* synthetic */ p03 $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t13(p03 p03, List<xt0> list) {
        super(0);
        this.$response = p03;
        this.$filteredList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d = CollectionsKt.toMutableList((Collection) this.$filteredList);
    }
}
