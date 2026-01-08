package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SolutionManager.kt */
/* loaded from: classes8.dex */
public final class i44 extends Lambda implements Function1<d0l, Unit> {
    public static final i44 INSTANCE = new i44();

    public i44() {
        super(1);
    }

    public final void invoke(d0l d0l) {
        Intrinsics.checkNotNullParameter(d0l, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(d0l d0l) {
        invoke(d0l);
        return Unit.INSTANCE;
    }
}
