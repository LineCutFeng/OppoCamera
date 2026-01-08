package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxImageWriterFboRenderer.kt */
/* loaded from: classes8.dex */
public final class ej9 extends Lambda implements Function0<String> {
    public static final ej9 INSTANCE = new ej9();

    public ej9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render] no frameBuffer provided, is frameBufferPool closed?";
    }
}
