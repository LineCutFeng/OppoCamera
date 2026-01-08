package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TBLPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class ppl extends Lambda implements Function0<String> {
    public static final ppl INSTANCE = new ppl();

    public ppl() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<setVideoPlayEffects> effectList is empty, but videoEffectEnable is true, add PassThroughEffect.";
    }
}
