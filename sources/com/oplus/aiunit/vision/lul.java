package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TechnologyRenderer.kt */
/* loaded from: classes8.dex */
public final class lul extends Lambda implements Function1<b3b, Unit> {
    final /* synthetic */ EGLDisplay $display;
    final /* synthetic */ EGLSurface $surface;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lul(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        super(1);
        this.$display = eGLDisplay;
        this.$surface = eGLSurface;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
        invoke(b3b);
        return Unit.INSTANCE;
    }

    public final void invoke(b3b b3b) {
        Intrinsics.checkNotNullParameter(b3b, "accessor");
        EGL14.eglQuerySurface(this.$display, this.$surface, 12374, b3b.f2203a, 0);
    }
}
