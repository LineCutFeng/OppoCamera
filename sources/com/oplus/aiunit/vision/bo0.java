package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlgoBootstrap.kt */
/* loaded from: classes9.dex */
public final class bo0 extends Lambda implements Function0<String> {
    final /* synthetic */ AvEffect $effect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bo0(AvEffect avEffect) {
        super(0);
        this.$effect = avEffect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[registerEffects] effect unsupported  effect name = " + this.$effect.b();
    }
}
