package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ae4;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class xe4 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ ae4 this$0;

    /* compiled from: CollagePopoutViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ float $progress;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(0);
            this.$progress = f;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[listenToReply] onProgressChanged= " + this.$progress;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xe4(ae4 ae4, int i) {
        super(1);
        this.this$0 = ae4;
        this.$layoutSlot = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        if (this.this$0.u.getValue() instanceof ae4.a.c) {
            this.this$0.u.setValue(new ae4.a.c(this.$layoutSlot, f));
        }
        kg8.c("CollagePopoutViewModel", 3, new a(f));
    }
}
