package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AllAlbumSetFooterViewDataBinding.kt */
/* loaded from: classes8.dex */
public final class to0 extends Lambda implements Function1<thc, Unit> {
    final /* synthetic */ uo0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public to0(uo0 uo0) {
        super(1);
        this.this$0 = uo0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(thc thc) {
        invoke(thc);
        return Unit.INSTANCE;
    }

    public final void invoke(thc thc) {
        Intrinsics.checkNotNullParameter(thc, "it");
        Function2<? super Integer, ? super Integer, Unit> function2 = this.this$0.h;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(thc.c), Integer.valueOf(thc.f));
        }
    }
}
