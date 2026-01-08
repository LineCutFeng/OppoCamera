package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class hv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $filterSql;
    final /* synthetic */ ev1<xt0, ?> $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hv8(ev1<xt0, ?> ev1, String str) {
        super(0);
        this.$response = ev1;
        this.$filterSql = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ev1<xt0, ?> ev1 = this.$response;
        Intrinsics.checkNotNull(ev1, "null cannot be cast to non-null type com.oplus.andes.photos.kit.search.response.BaseRetrievalResponse<out com.oplus.andes.photos.kit.search.data.AndesMediaIdEntry, out com.oplus.andes.photos.kit.search.request.BaseRetrievalRequest>");
        uyi.a(ev1, this.$filterSql);
    }
}
