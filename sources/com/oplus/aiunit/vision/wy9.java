package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HierarchyBroker.kt */
/* loaded from: classes8.dex */
public final class wy9 extends Lambda implements Function1<nn4<?>, Unit> {
    final /* synthetic */ x44 $entity;
    final /* synthetic */ vy9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wy9(vy9 vy9, x44 x44) {
        super(1);
        this.this$0 = vy9;
        this.$entity = x44;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(nn4<?> nn4) {
        invoke(nn4);
        return Unit.INSTANCE;
    }

    public final void invoke(nn4<?> nn4) {
        Intrinsics.checkNotNullParameter(nn4, "component");
        this.this$0.b.b.c.a(new zy9(this.$entity, nn4.a()));
    }
}
