package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class lh9 extends Lambda implements Function0<String> {
    public static final lh9 INSTANCE = new lh9();

    public lh9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[bindRenderThread] No EGLDisplay! Cannot bind to render thread";
    }
}
