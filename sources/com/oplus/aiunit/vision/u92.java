package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BorderVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.border.BorderVM$saveFrameBimap$1$1", f = "BorderVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class u92 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ r52 $overlayTexture;
    int label;
    final /* synthetic */ s92 this$0;

    /* compiled from: BorderVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ r52 $overlayTexture;
        final /* synthetic */ s92 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s92 s92, r52 r52) {
            super(0);
            this.this$0 = s92;
            this.$overlayTexture = r52;
        }

        public static final void invoke$lambda$0(r52 r52) {
            Intrinsics.checkNotNullParameter(r52, "$overlayTexture");
            r52.a();
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.f9810a.B(new dnj(this.$overlayTexture, 4));
            ie7 ie7 = this.this$0.h;
            if (ie7 != null) {
                ie7.a(true, true);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u92(s92 s92, r52 r52, Continuation<? super u92> continuation) {
        super(2, continuation);
        this.this$0 = s92;
        this.$overlayTexture = r52;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u92(this.this$0, this.$overlayTexture, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.d(new jaj(this.$overlayTexture.getTextureId()), OperatingType.RECORD_AND_EFFECT, null, new a(this.this$0, this.$overlayTexture));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u92) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
