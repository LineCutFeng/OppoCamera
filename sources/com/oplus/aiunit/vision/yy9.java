package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HierarchyBroker.kt */
/* loaded from: classes8.dex */
public final class yy9 extends Lambda implements Function1<Function2<? super ra7, ? super co4<?>, ? extends Unit>, Unit> {
    final /* synthetic */ x44 $entity;
    final /* synthetic */ co4<?> $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yy9(x44 x44, co4<?> co4) {
        super(1);
        this.$entity = x44;
        this.$type = co4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super ra7, ? super co4<?>, ? extends Unit> function2) {
        invoke((Function2<? super ra7, ? super co4<?>, Unit>) function2);
        return Unit.INSTANCE;
    }

    public final void invoke(Function2<? super ra7, ? super co4<?>, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "$this$dispatch");
        function2.invoke(this.$entity, this.$type);
    }
}
