package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AihdSection.kt */
/* loaded from: classes10.dex */
public final class ua0 extends Lambda implements Function0<String> {
    public static final ua0 INSTANCE = new ua0();

    public ua0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onEffectViewEnhanceStart] effect bitmap is null, wait until it's been notified.";
    }
}
