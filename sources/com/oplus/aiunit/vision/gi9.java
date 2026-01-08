package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class gi9 extends Lambda implements Function0<String> {
    public static final gi9 INSTANCE = new gi9();

    public gi9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[unbindRenderThread] Current thread is not the EGL creating thread, it might cause some problems";
    }
}
