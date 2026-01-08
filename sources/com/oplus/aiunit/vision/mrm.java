package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class mrm extends Lambda implements Function1<z9i, Unit> {
    public static final mrm INSTANCE = new mrm();

    public mrm() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(z9i z9i) {
        invoke(z9i);
        return Unit.INSTANCE;
    }

    public final void invoke(z9i z9i) {
        Intrinsics.checkNotNullParameter(z9i, "$this$null");
        z9i.a(pt4.n, clb.t, jcc.l).c(zri.w);
    }
}
