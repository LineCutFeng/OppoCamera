package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIRepairVM.kt */
/* loaded from: classes10.dex */
public final class ig extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Function0<Unit> $block;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ig(Function0<Unit> function0) {
        super(1);
        this.$block = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$block.invoke();
    }
}
