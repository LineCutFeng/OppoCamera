package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes10.dex */
public final class ny0 extends Lambda implements Function1<tx0, Unit> {
    public static final ny0 INSTANCE = new ny0();

    public ny0() {
        super(1);
    }

    public final void invoke(tx0 tx0) {
        Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 0>");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0) {
        invoke(tx0);
        return Unit.INSTANCE;
    }
}
