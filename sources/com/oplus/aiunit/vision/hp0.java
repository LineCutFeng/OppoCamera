package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class hp0 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $totalCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(Integer num) {
        super(0);
        this.$totalCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onLoadingFinished totalCount=" + this.$totalCount;
    }
}
