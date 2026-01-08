package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class lvf extends Lambda implements Function0<String> {
    final /* synthetic */ int $transitionType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lvf(int i) {
        super(0);
        this.$transitionType = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collect] transitionType=" + this.$transitionType;
    }
}
