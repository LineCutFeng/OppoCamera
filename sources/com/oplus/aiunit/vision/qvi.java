package com.oplus.aiunit.vision;

import com.oplus.tblplayer.processor.ResampleEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class qvi extends Lambda implements Function0<String> {
    final /* synthetic */ ResampleEffect $effect;
    final /* synthetic */ float $scaleValue;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvi(ResampleEffect resampleEffect, float f) {
        super(0);
        this.$effect = resampleEffect;
        this.$scaleValue = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect + " , scale : " + this.$scaleValue;
    }
}
