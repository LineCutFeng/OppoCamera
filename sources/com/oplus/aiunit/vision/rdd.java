package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiTypeListAdapter.kt */
/* loaded from: classes10.dex */
public final class rdd extends Lambda implements Function0<String> {
    final /* synthetic */ uln $itemInfo;
    final /* synthetic */ int $position;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rdd(int i, uln uln) {
        super(0);
        this.$position = i;
        this.$itemInfo = uln;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "OnClickListener, position: " + this.$position + ", itemInfo: " + this.$itemInfo;
    }
}
