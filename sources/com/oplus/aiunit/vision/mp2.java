package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotMenuControlViewModel.kt */
/* loaded from: classes8.dex */
public final class mp2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ jp2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mp2(jp2 jp2) {
        super(1);
        this.this$0 = jp2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        jp2 jp2 = this.this$0;
        Integer value = jp2.c.Y().f.d.getValue();
        if (value == null) {
            value = 0;
        }
        jp2.a(value.intValue());
    }
}
