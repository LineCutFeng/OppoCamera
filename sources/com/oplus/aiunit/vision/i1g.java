package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSViewModel.kt */
/* loaded from: classes8.dex */
public final class i1g extends Lambda implements Function0<String> {
    final /* synthetic */ IllegalArgumentException $exception;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i1g(IllegalArgumentException illegalArgumentException) {
        super(0);
        this.$exception = illegalArgumentException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleAsyncSaveCallback] handleSaveCallback failed, cause: " + this.$exception;
    }
}
