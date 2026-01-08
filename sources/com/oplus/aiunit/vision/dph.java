package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationManager.kt */
/* loaded from: classes8.dex */
public final class dph extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ cph this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dph(cph cph) {
        super(1);
        this.this$0 = cph;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
        invoke(jt1);
        return Unit.INSTANCE;
    }

    public final void invoke(jt1<?> jt1) {
        Intrinsics.checkNotNullParameter(jt1, "it");
        if (Intrinsics.areEqual(jt1, this.this$0.d)) {
            if (!jt1.h) {
                jt1.h = true;
                jt1.z();
            }
        } else if (jt1.h) {
            jt1.h = false;
            jt1.s();
        }
    }
}
