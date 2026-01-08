package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformEffectComponent.kt */
/* loaded from: classes10.dex */
public final class dqm extends Lambda implements Function0<String> {
    public static final dqm INSTANCE = new dqm();

    public dqm() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateEffectArea] gestureAnimator is null, skip show effect.";
    }
}
