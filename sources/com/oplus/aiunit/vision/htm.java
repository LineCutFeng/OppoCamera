package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class htm extends Lambda implements Function0<Unit> {
    final /* synthetic */ ie7 $arg;
    final /* synthetic */ gtm this$0;

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ ie7 $arg;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ie7 ie7) {
            super(0);
            this.$arg = ie7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.$arg.a(true, true);
        }
    }

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ ie7 $arg;
        final /* synthetic */ gtm this$0;

        /* compiled from: TransformVM.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ ie7 $arg;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(ie7 ie7) {
                super(0);
                this.$arg = ie7;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$arg.a(false, true);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(gtm gtm, ie7 ie7) {
            super(1);
            this.this$0 = gtm;
            this.$arg = ie7;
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
                a aVar = new a(this.$arg);
                xpa xpa = gtm.c;
                if (xpa != null) {
                    han.m(xpa, "PreviewVM/PreviewRenderState", false, new kum(aVar));
                    return;
                }
                return;
            }
            this.$arg.a(false, true);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public htm(gtm gtm, ie7 ie7) {
        super(0);
        this.this$0 = gtm;
        this.$arg = ie7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        k8i<Boolean> k8i = this.this$0.w;
        if (k8i != null) {
            k8i.a(Boolean.TRUE);
        }
        gtm gtm = this.this$0;
        gtm.e = true;
        if (!gtm.p(gtm)) {
            yqm yqm = (yqm) this.this$0.h.getValue();
            if (!(yqm != null && yqm.b)) {
                gtm gtm2 = this.this$0;
                gtm2.x(new b(gtm2, this.$arg), true);
                return;
            }
        }
        gtm.o(this.this$0, new a(this.$arg));
    }
}
