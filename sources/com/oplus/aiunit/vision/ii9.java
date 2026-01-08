package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class ii9 extends Lambda implements Function0<String> {
    public static final ii9 INSTANCE = new ii9();

    public ii9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lp6.a("[unbindRenderThread] Cancel EGL context at current thread(", Thread.currentThread().getId(), ") failed");
    }
}
