package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformVM.kt */
/* loaded from: classes10.dex */
public final class bum extends Lambda implements Function0<Unit> {
    final /* synthetic */ dee $listener;
    final /* synthetic */ gtm this$0;

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ gtm this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gtm gtm) {
            super(0);
            this.this$0 = gtm;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.w(null);
            gtm.q(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bum(dee dee, gtm gtm) {
        super(0);
        this.$listener = dee;
        this.this$0 = gtm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$listener.onResult(true);
        gtm gtm = this.this$0;
        a aVar = new a(gtm);
        xpa xpa = gtm.c;
        if (xpa != null) {
            han.m(xpa, "PreviewVM/PreviewLoaded", false, new dum(aVar));
        }
    }
}
