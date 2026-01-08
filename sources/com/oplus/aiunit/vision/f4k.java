package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class f4k extends Lambda implements Function0<Unit> {
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ msi $renderingManager;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f4k(msi msi, zri zri) {
        super(0);
        this.$renderingManager = msi;
        this.$renderTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$renderingManager.R(this.$renderTarget);
    }
}
