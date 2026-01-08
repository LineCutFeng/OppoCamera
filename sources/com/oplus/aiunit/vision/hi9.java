package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class hi9 extends Lambda implements Function0<String> {
    public static final hi9 INSTANCE = new hi9();

    public hi9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lp6.a("[unbindRenderThread] Cancel EGL context at current thread(", Thread.currentThread().getId(), ") success");
    }
}
