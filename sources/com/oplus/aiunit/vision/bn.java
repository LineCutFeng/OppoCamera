package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxDispensersImpl.kt */
/* loaded from: classes8.dex */
public final class bn extends Lambda implements Function1<b3b, Unit> {
    final /* synthetic */ dn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bn(dn dnVar) {
        super(1);
        this.this$0 = dnVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b3b b3b) {
        invoke(b3b);
        return Unit.INSTANCE;
    }

    public final void invoke(b3b b3b) {
        Intrinsics.checkNotNullParameter(b3b, "accessor");
        this.this$0.c(b3b, new int[0]);
    }
}
