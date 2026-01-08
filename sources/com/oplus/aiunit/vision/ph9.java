package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class ph9 extends Lambda implements Function0<String> {
    public static final ph9 INSTANCE = new ph9();

    public ph9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lp6.a("[bindRenderThread] Make EGL context at current thread(", Thread.currentThread().getId(), ") success");
    }
}
