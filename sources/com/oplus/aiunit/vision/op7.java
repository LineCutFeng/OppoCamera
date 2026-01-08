package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FallbackSystem.kt */
/* loaded from: classes8.dex */
public final class op7 extends Lambda implements Function1<z9i, Unit> {
    public static final op7 INSTANCE = new op7();

    public op7() {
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
