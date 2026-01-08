package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class q7c extends Lambda implements Function0<String> {
    public static final q7c INSTANCE = new q7c();

    public q7c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "triggerMapMaskAnimator: maskView is null";
    }
}
