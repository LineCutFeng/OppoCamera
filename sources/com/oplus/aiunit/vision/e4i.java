package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PrivacyWatermarkSheet.kt */
/* loaded from: classes10.dex */
public final class e4i extends Lambda implements Function1<pqn, Unit> {
    final /* synthetic */ Function2<Boolean, String, Unit> $removeWatermarkResult;
    final /* synthetic */ d4i this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e4i(d4i d4i, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.this$0 = d4i;
        this.$removeWatermarkResult = function2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pqn pqn) {
        invoke(pqn);
        return Unit.INSTANCE;
    }

    public final void invoke(pqn pqn) {
        Intrinsics.checkNotNullParameter(pqn, "watermarkTaskResult");
        if (pqn.f8620a) {
            this.this$0.r = pqn.e;
            this.$removeWatermarkResult.invoke(Boolean.TRUE, "remove watermark success");
            return;
        }
        this.$removeWatermarkResult.invoke(Boolean.FALSE, "remove watermark processor error");
    }
}
