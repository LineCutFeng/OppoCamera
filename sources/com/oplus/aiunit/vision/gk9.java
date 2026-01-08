package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class gk9 extends Lambda implements Function0<String> {
    public static final gk9 INSTANCE = new gk9();

    public gk9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render] no frameBufferPool, is target SurfaceView not assign?";
    }
}
