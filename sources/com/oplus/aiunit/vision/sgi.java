package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReceiverStore.kt */
/* loaded from: classes9.dex */
public final class sgi extends Lambda implements Function1<ske, Boolean> {
    final /* synthetic */ ske $originalReceiver;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sgi(ske ske) {
        super(1);
        this.$originalReceiver = ske;
    }

    public final Boolean invoke(ske ske) {
        Intrinsics.checkNotNullParameter(ske, "it");
        return Boolean.valueOf(Intrinsics.areEqual(ske.c, this.$originalReceiver.c));
    }
}
