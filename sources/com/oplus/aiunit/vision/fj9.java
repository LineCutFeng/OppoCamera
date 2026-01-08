package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxImageWriterFboRenderer.kt */
/* loaded from: classes8.dex */
public final class fj9 extends Lambda implements Function0<String> {
    public static final fj9 INSTANCE = new fj9();

    public fj9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render] no frameBufferPool, is target Surface not assign?";
    }
}
