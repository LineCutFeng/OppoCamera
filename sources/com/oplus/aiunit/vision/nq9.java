package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrImageEditScene.kt */
/* loaded from: classes10.dex */
public final class nq9 extends Lambda implements Function1<String, Unit> {
    final /* synthetic */ fq9 this$0;

    /* compiled from: HdrImageEditScene.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;
        final /* synthetic */ fq9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, fq9 fq9) {
            super(0);
            this.$reason = str;
            this.this$0 = fq9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Renderer, rendererReceiver Receive key event reason " + this.$reason + ", DISABLE_DOLBY_EDR, shouldReattach: " + this.this$0.v;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nq9(fq9 fq9) {
        super(1);
        this.this$0 = fq9;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke(str);
        return Unit.INSTANCE;
    }

    public final void invoke(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        kg8.c("HdrImageEditScene", 3, new a(str, this.this$0));
        fq9 fq9 = this.this$0;
        if (!fq9.v) {
            fq9.v = true;
            fq9.r();
        }
    }
}
