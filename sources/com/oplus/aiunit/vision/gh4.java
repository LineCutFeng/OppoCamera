package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageSolutionViewBinder.kt */
/* loaded from: classes8.dex */
public final class gh4 extends Lambda implements Function1<qg4, Unit> {
    final /* synthetic */ lh4 $solutionViewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gh4(lh4 lh4) {
        super(1);
        this.$solutionViewModel = lh4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qg4 qg4) {
        invoke(qg4);
        return Unit.INSTANCE;
    }

    public final void invoke(qg4 qg4) {
        Intrinsics.checkNotNullParameter(qg4, "it");
        this.$solutionViewModel.c(qg4.b, "userClick");
    }
}
