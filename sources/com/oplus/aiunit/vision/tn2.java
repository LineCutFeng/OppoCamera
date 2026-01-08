package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotContentLoadingViewModel.kt */
/* loaded from: classes8.dex */
public final class tn2 extends Lambda implements Function0<String> {
    final /* synthetic */ vbb $viewData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tn2(vbb vbb) {
        super(0);
        this.$viewData = vbb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startLoadContent] skip load content , cause photoItemViewData is null , viewData : " + this.$viewData;
    }
}
