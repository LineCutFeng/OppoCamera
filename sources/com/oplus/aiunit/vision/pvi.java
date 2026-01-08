package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class pvi extends Lambda implements Function0<String> {
    public static final pvi INSTANCE = new pvi();

    public pvi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] can not create effect cause scale is 1.0f or more";
    }
}
