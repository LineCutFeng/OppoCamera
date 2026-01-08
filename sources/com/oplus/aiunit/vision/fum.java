package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class fum extends Lambda implements Function0<Unit> {
    final /* synthetic */ dee $listener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fum(dee dee) {
        super(0);
        this.$listener = dee;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        dee dee = this.$listener;
        if (dee != null) {
            dee.onResult(true);
        }
    }
}
