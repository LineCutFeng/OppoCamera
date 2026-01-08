package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class d5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $recognizingStateCallback;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5(Function0<Unit> function0) {
        super(0);
        this.$recognizingStateCallback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$recognizingStateCallback.invoke();
    }
}
