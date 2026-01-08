package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class fi9 extends Lambda implements Function0<String> {
    public static final fi9 INSTANCE = new fi9();

    public fi9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyEglEnvironment] EGL environment all cleared";
    }
}
