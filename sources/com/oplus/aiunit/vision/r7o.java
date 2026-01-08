package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheKeyLoader.kt */
/* loaded from: classes9.dex */
public final class r7o extends Lambda implements Function0<String> {
    final /* synthetic */ Throwable $exception;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r7o(Throwable th) {
        super(0);
        this.$exception = th;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "loadXqipItemCacheKey exception=" + this.$exception;
    }
}
