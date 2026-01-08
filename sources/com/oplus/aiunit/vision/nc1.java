package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioProcessor.kt */
/* loaded from: classes8.dex */
public final class nc1 extends Lambda implements Function1<mg2, Unit> {
    public static final nc1 INSTANCE = new nc1();

    public nc1() {
        super(1);
    }

    public final void invoke(mg2 mg2) {
        Intrinsics.checkNotNullParameter(mg2, "$this$null");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mg2 mg2) {
        invoke(mg2);
        return Unit.INSTANCE;
    }
}
