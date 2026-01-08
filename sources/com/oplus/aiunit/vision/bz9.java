package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HierarchyBroker.kt */
/* loaded from: classes8.dex */
public final class bz9 extends Lambda implements Function1<Function1<? super ra7, ? extends Unit>, Unit> {
    final /* synthetic */ x44 $entity;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bz9(x44 x44) {
        super(1);
        this.$entity = x44;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function1<? super ra7, ? extends Unit> function1) {
        invoke((Function1<? super ra7, Unit>) function1);
        return Unit.INSTANCE;
    }

    public final void invoke(Function1<? super ra7, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "$this$dispatch");
        function1.invoke(this.$entity);
    }
}
