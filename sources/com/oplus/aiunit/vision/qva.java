package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageQualityEnhanceSection.kt */
/* loaded from: classes10.dex */
public final class qva extends Lambda implements Function0<String> {
    public static final qva INSTANCE = new qva();

    public qva() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onEffectViewEnhanceStart] effect bitmap is null, wait until it's been notified.";
    }
}
