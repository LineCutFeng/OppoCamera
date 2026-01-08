package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BroadcastDispatcher.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class of2 extends FunctionReferenceImpl implements Function1<ske, Boolean> {
    public of2(Object obj) {
        super(1, obj, nf2.class, "checkOriginalReceiverActive", "checkOriginalReceiverActive(Lcom/oplus/gallery/foundation/uikit/broadcast/bus/OriginalReceiver;)Z", 0);
    }

    public final Boolean invoke(ske ske) {
        Intrinsics.checkNotNullParameter(ske, "p0");
        nf2 nf2 = nf2.f7573a;
        ((nf2) this.receiver).getClass();
        return Boolean.valueOf(nf2.c(ske));
    }
}
