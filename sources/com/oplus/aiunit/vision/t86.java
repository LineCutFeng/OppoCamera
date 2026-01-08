package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.EGLContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class t86 extends fl implements z8a {
    public final /* synthetic */ rzj b;
    public final t86 c = this;

    public t86(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new rzj(context);
    }

    @Override // com.oplus.aiunit.vision.z8a
    public final r96 P4(EGLContext eGLContext, e3a e3a, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(eGLContext, "eglContext");
        Intrinsics.checkNotNullParameter(e3a, "algoBootstrapConfig");
        Intrinsics.checkNotNullParameter(function1, "sessionEditingState");
        Intrinsics.checkNotNullParameter(function12, "configScope");
        return this.b.P4(eGLContext, e3a, function1, function12);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.getClass();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.z8a
    public final void r2(int i) {
        this.b.r2(i);
    }
}
