package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class u3k extends Lambda implements Function0<Unit> {
    final /* synthetic */ zri $renderTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u3k(zri zri) {
        super(0);
        this.$renderTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        zri zri = this.$renderTarget;
        if (zri.j == null) {
            zri.j = zri.i;
            zri.i = null;
        }
    }
}
