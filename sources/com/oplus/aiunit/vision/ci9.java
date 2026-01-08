package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class ci9 extends Lambda implements Function0<String> {
    public static final ci9 INSTANCE = new ci9();

    public ci9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyEglEnvironment] EGLSurface destroyed";
    }
}
