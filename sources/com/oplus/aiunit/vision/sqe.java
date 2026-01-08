package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PagingStage.kt */
/* loaded from: classes9.dex */
public final class sqe extends Lambda implements Function0<String> {
    final /* synthetic */ xah<Object, Object> $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sqe(xah<Object, Object> xah) {
        super(0);
        this.$context = xah;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] process finished : " + this.$context + " , data range : " + this.$context.b + " , window range : " + this.$context.f12033a.f + " , active range : " + this.$context.f12033a.g + " , cache range : " + this.$context.f12033a.h + " , loading range : " + this.$context.b;
    }
}
