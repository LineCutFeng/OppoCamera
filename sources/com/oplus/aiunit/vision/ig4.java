package com.oplus.aiunit.vision;

import android.opengl.EGLContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSessionManager.kt */
/* loaded from: classes9.dex */
public final class ig4 extends Lambda implements Function0<EGLContext> {
    final /* synthetic */ EGLContext $shaderEglContext;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ig4(EGLContext eGLContext) {
        super(0);
        this.$shaderEglContext = eGLContext;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EGLContext invoke() {
        return this.$shaderEglContext;
    }
}
