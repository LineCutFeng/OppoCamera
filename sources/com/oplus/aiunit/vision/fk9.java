package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class fk9 extends Lambda implements Function0<String> {
    public static final fk9 INSTANCE = new fk9();

    public fk9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render] no frameBuffer provided, is frameBufferPool closed?";
    }
}
