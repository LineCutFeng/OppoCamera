package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationManager.kt */
/* loaded from: classes8.dex */
public final class jph extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ dbe $listener;
    final /* synthetic */ cph this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jph(cph cph, dbe dbe) {
        super(1);
        this.this$0 = cph;
        this.$listener = dbe;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(jt1 jt1, cph cph, dbe dbe) {
        Intrinsics.checkNotNullParameter(jt1, "$it");
        Intrinsics.checkNotNullParameter(cph, "this$0");
        if (Intrinsics.areEqual(jt1, cph.d) && dbe != null) {
            dbe.c();
        }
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
        jt1.i().x = new dbe(this.this$0, this.$listener) { // from class: com.oplus.aiunit.vision.iph
            public final /* synthetic */ cph b;
            public final /* synthetic */ dbe c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.dbe
            public final void c() {
                jph.invoke$lambda$0(jt1.this, this.b, this.c);
            }
        };
    }
}
