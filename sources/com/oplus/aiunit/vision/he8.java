package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GLContext.kt */
/* loaded from: classes9.dex */
public final class he8 extends Lambda implements Function0<String> {
    public static final he8 INSTANCE = new he8();

    public he8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initGLContext], eglCreatePbufferSurface failed";
    }
}
