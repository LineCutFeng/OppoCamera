package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class ntm extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ie7 $callback;
    final /* synthetic */ gtm this$0;

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ie7 $callback;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ie7 ie7) {
            super(0);
            this.$callback = ie7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$callback.a(false, true);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ntm(gtm gtm, ie7 ie7) {
        super(1);
        this.this$0 = gtm;
        this.$callback = ie7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        gtm.r(this.this$0, !z);
        if (z) {
            gtm gtm = this.this$0;
            a aVar = new a(this.$callback);
            xpa xpa = gtm.c;
            if (xpa != null) {
                han.m(xpa, "PreviewVM/PreviewRenderState", false, new kum(aVar));
                return;
            }
            return;
        }
        this.$callback.a(false, true);
    }
}
