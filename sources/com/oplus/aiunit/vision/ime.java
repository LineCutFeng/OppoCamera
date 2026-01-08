package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OutputVM.kt */
/* loaded from: classes10.dex */
public final class ime extends Lambda implements Function0<String> {
    public static final ime INSTANCE = new ime();

    public ime() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[addAIWatermarkIfNeed] AIGraffitiEdit don't need emit ai watermark record,return";
    }
}
