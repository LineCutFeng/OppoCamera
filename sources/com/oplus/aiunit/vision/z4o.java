package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class z4o extends Lambda implements Function1<r4o, Unit> {
    public static final z4o INSTANCE = new z4o();

    public z4o() {
        super(1);
    }

    public final void invoke(r4o r4o) {
        Intrinsics.checkNotNullParameter(r4o, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(r4o r4o) {
        invoke(r4o);
        return Unit.INSTANCE;
    }
}
