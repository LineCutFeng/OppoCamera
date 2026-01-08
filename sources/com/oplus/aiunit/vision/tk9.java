package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxTools.kt */
/* loaded from: classes8.dex */
public final class tk9 extends Lambda implements Function1<b3b, Unit> {
    public static final tk9 INSTANCE = new tk9();

    public tk9() {
        super(1);
    }

    public final void invoke(b3b b3b) {
        Intrinsics.checkNotNullParameter(b3b, "accessor");
        GLES20.glGetIntegerv(3379, b3b.f2203a, 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
        invoke(b3b);
        return Unit.INSTANCE;
    }
}
