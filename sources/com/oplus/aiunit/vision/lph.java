package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationManager.kt */
/* loaded from: classes8.dex */
public final class lph extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ cph this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lph(cph cph) {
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
        if (Intrinsics.areEqual(this.this$0.e.i.f4628a, jt1.i.f4628a)) {
            cph cph = this.this$0;
            cph.getClass();
            Intrinsics.checkNotNullParameter(jt1, "<set-?>");
            cph.e = jt1;
        }
        cph cph2 = this.this$0;
        jt1.m = cph2.b;
        jt1.q(cph2.f2942a);
        jt1.l = this.this$0.j;
    }
}
