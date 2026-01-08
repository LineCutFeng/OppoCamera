package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbstractVideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class lq extends Lambda implements Function1<fcb, Unit> {
    final /* synthetic */ kq this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lq(kq kqVar) {
        super(1);
        this.this$0 = kqVar;
    }

    public final Unit invoke(fcb fcb) {
        Intrinsics.checkNotNullParameter(fcb, "it");
        tpa tpa = this.this$0.j;
        if (tpa == null) {
            return null;
        }
        tpa.b();
        return Unit.INSTANCE;
    }
}
