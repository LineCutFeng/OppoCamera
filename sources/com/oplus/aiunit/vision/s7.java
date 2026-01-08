package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class s7 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s7(u6 u6Var) {
        super(1);
        this.this$0 = u6Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        u6 u6Var = this.this$0;
        u6Var.getClass();
        kg8.c("AIBestTakeVM", 3, u7.INSTANCE);
        u6Var.G = BuildersKt__Builders_commonKt.launch$default(u6Var, null, null, new v7(u6Var, null), 3, null);
    }
}
