package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class qvf extends Lambda implements Function0<String> {
    final /* synthetic */ int $transitionType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvf(int i) {
        super(0);
        this.$transitionType = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "collectTransitionType transitionType = " + this.$transitionType;
    }
}
