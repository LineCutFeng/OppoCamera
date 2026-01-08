package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class stm extends Lambda implements Function1<sl6, Boolean> {
    final /* synthetic */ gtm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public stm(gtm gtm) {
        super(1);
        this.this$0 = gtm;
    }

    public final Boolean invoke(sl6 sl6) {
        Intrinsics.checkNotNullParameter(sl6, "it");
        return Boolean.valueOf(sl6.getViewId() == this.this$0.l);
    }
}
