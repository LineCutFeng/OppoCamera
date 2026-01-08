package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class paf extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public paf(i9f i9f) {
        super(1);
        this.this$0 = i9f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        if (num != null && num.intValue() == 1) {
            bd2.g(this.this$0.G, Boolean.FALSE);
        }
    }
}
