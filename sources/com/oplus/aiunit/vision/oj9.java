package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxProgramWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class oj9 extends Lambda implements Function1<b3b, Unit> {
    final /* synthetic */ int $programHandle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oj9(int i) {
        super(1);
        this.$programHandle = i;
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
        GLES20.glGetProgramiv(this.$programHandle, 35714, b3b.f2203a, 0);
    }
}
