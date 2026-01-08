package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SolutionManager.kt */
/* loaded from: classes8.dex */
public final class l44 extends Lambda implements Function1<szk, Unit> {
    public static final l44 INSTANCE = new l44();

    public l44() {
        super(1);
    }

    public final void invoke(szk szk) {
        Intrinsics.checkNotNullParameter(szk, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
        invoke(szk);
        return Unit.INSTANCE;
    }
}
