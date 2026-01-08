package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class nvf extends Lambda implements Function0<String> {
    final /* synthetic */ tum $transition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nvf(tum tum) {
        super(0);
        this.$transition = tum;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] transition=" + this.$transition;
    }
}
