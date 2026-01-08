package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class bi9 extends Lambda implements Function0<String> {
    public static final bi9 INSTANCE = new bi9();

    public bi9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyEglEnvironment] EGL render thread unbound";
    }
}
