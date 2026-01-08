package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class ulf extends Lambda implements Function0<String> {
    final /* synthetic */ pga $operator;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ulf(pga pga) {
        super(0);
        this.$operator = pga;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getCoverItems]failed to get cover items , cause operator is not default operator , operator : " + this.$operator;
    }
}
