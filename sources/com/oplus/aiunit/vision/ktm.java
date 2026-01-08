package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ktm extends Lambda implements Function1<ioa, Boolean> {
    final /* synthetic */ gtm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ktm(gtm gtm) {
        super(1);
        this.this$0 = gtm;
    }

    public final Boolean invoke(ioa ioa) {
        Intrinsics.checkNotNullParameter(ioa, "it");
        gtm.r(this.this$0, false);
        return Boolean.TRUE;
    }
}
