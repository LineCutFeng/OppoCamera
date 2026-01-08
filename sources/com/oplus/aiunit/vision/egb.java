package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: KotlinExtensions.kt */
/* loaded from: classes3.dex */
public final class egb extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ xv2 $this_awaitResponse$inlined;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public egb(xv2 xv2) {
        super(1);
        this.$this_awaitResponse$inlined = xv2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        this.$this_awaitResponse$inlined.cancel();
    }
}
