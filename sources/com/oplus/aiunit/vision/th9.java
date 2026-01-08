package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class th9 extends Lambda implements Function0<String> {
    public static final th9 INSTANCE = new th9();

    public th9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createEglEnvironment] EGL environment final check: No EGLContext!";
    }
}
