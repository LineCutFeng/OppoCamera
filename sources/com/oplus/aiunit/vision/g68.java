package com.oplus.aiunit.vision;

import com.oplus.tblplayer.processor.FrameInterpolationEffect;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class g68 extends Lambda implements Function0<String> {
    final /* synthetic */ FrameInterpolationEffect $effect;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g68(FrameInterpolationEffect frameInterpolationEffect) {
        super(0);
        this.$effect = frameInterpolationEffect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] create effect : " + this.$effect;
    }
}
