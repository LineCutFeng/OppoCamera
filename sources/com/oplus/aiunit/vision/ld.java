package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIGraffitiSection.kt */
/* loaded from: classes10.dex */
public final class ld extends Lambda implements Function0<String> {
    public static final ld INSTANCE = new ld();

    public ld() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onEffectViewEnhanceStart] effect bitmap is null, wait until it's been notified.";
    }
}
