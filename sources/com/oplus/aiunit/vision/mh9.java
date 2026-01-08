package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class mh9 extends Lambda implements Function0<String> {
    public static final mh9 INSTANCE = new mh9();

    public mh9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[bindRenderThread] No EGLSurface! Cannot bind to render thread";
    }
}
