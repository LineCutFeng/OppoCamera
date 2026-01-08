package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingPipelineImpl.kt */
/* loaded from: classes10.dex */
public final class x60 extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ o60 this$0;

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ mp6 $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(mp6 mp6) {
            super(0);
            this.$it = mp6;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "pipelineResultObserver: " + this.$it.d;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x60(o60 o60) {
        super(1);
        this.this$0 = o60;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "it");
        if (this.this$0.n == mp6.f7270a && mp6.c == -1) {
            kg8.s("AiLightingPipelineImpl", 3, null, new a(mp6), 4);
            Function1<? super h70, Unit> function1 = this.this$0.k;
            if (function1 != null) {
                function1.invoke(new h70(0, null, null, null, 63));
            }
            o60 o60 = this.this$0;
            o60.k = null;
            o60.d();
        }
    }
}
