package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class h4k extends Lambda implements Function0<String> {
    final /* synthetic */ zri $renderTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h4k(zri zri) {
        super(0);
        this.$renderTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        zri zri = this.$renderTarget;
        float f = zri.b;
        float f2 = zri.c;
        return "[setupRenderTarget] export resolution: " + f + "x" + f2;
    }
}
