package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingVM.kt */
/* loaded from: classes10.dex */
public final class k80 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ie7 $arg;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k80(ie7 ie7) {
        super(0);
        this.$arg = ie7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$arg.a(true, true);
    }
}
