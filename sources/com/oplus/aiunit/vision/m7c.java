package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MapMaskAlphaAnimator.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.travel.utils.MapMaskAlphaAnimator$preloadAnimatorScaleAsync$1$1", f = "MapMaskAlphaAnimator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m7c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ l7c this$0;

    /* compiled from: MapMaskAlphaAnimator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ l7c this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(l7c l7c) {
            super(0);
            this.this$0 = l7c;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "preloadAnimatorScaleAsync, animator scale: " + this.this$0.f;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m7c(l7c l7c, Context context, Continuation<? super m7c> continuation) {
        super(2, continuation);
        this.this$0 = l7c;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m7c(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.a(this.$context);
            kg8.c("MaskAlphaAnimator", 3, new a(this.this$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m7c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
