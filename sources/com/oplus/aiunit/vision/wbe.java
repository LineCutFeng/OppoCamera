package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: OneTouchShareController.kt */
/* loaded from: classes8.dex */
public final class wbe extends Lambda implements Function0<Unit> {
    final /* synthetic */ Ref.BooleanRef $hasQuick;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wbe(Ref.BooleanRef booleanRef) {
        super(0);
        this.$hasQuick = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$hasQuick.element = false;
    }
}
