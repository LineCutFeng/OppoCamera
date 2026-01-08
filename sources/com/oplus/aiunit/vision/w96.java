package com.oplus.aiunit.vision;

import androidx.graphics.opengl.egl.EGLSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingSurfaceView.kt */
/* loaded from: classes10.dex */
public final class w96 extends Lambda implements Function0<EGLSpec> {
    final /* synthetic */ EGLSpec $eglSpec;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w96(EGLSpec eGLSpec) {
        super(0);
        this.$eglSpec = eGLSpec;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EGLSpec invoke() {
        return this.$eglSpec;
    }
}
