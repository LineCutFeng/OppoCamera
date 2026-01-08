package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class nn2 extends Lambda implements Function0<String> {
    final /* synthetic */ vbb $itemViewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nn2(vbb vbb) {
        super(0);
        this.$itemViewData = vbb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cancelLoadContent] skip cancel load content , cause photoItemViewData is null , itemViewData : " + this.$itemViewData;
    }
}
