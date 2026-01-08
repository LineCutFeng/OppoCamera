package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class te1 extends Lambda implements Function1<gv, Unit> {
    final /* synthetic */ le1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public te1(le1 le1) {
        super(1);
        this.this$0 = le1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(gv gvVar) {
        invoke(gvVar);
        return Unit.INSTANCE;
    }

    public final void invoke(gv gvVar) {
        Intrinsics.checkNotNullParameter(gvVar, "it");
        this.this$0.f = gvVar;
    }
}
