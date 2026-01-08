package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurViewHelper.kt */
/* loaded from: classes8.dex */
public final class y82 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ a92 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y82(a92 a92) {
        super(1);
        this.this$0 = a92;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        this.this$0.e.setBlurRadius(f);
    }
}
