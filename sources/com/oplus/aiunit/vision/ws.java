package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ActionReceiver.kt */
/* loaded from: classes9.dex */
public final class ws extends Lambda implements Function1<qgi, Boolean> {
    final /* synthetic */ ske $originalReceiver;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ws(ske ske) {
        super(1);
        this.$originalReceiver = ske;
    }

    public final Boolean invoke(qgi qgi) {
        Intrinsics.checkNotNullParameter(qgi, "it");
        return Boolean.valueOf(Intrinsics.areEqual(this.$originalReceiver, qgi.f8985a));
    }
}
