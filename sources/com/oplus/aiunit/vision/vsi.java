package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class vsi extends Lambda implements Function0<String> {
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ long $timestampMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vsi(long j, zri zri) {
        super(0);
        this.$timestampMs = j;
        this.$renderTarget = zri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long j = this.$timestampMs;
        zri zri = this.$renderTarget;
        float f = zri.d;
        float f2 = zri.e;
        return "[7][Rendering][onUpdateEntities] timestamp: " + j + " ms, renderTarget(size=" + f + "x" + f2 + ")";
    }
}
