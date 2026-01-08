package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AiLightingPipelineImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.ailighting.pipeline.AiLightingPipelineImpl$onAiLightingAndMixCompleted$2", f = "AiLightingPipelineImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class t60 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ h70 $result;
    int label;
    final /* synthetic */ o60 this$0;

    /* compiled from: AiLightingPipelineImpl.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAiLightingCompleted";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t60(o60 o60, h70 h70, Continuation<? super t60> continuation) {
        super(2, continuation);
        this.this$0 = o60;
        this.$result = h70;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t60(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("AiLightingPipelineImpl", 3, a.INSTANCE);
            o60 o60 = this.this$0;
            o60.p = null;
            Function1<? super h70, Unit> function1 = o60.k;
            if (function1 != null) {
                function1.invoke(this.$result);
            }
            o60 o602 = this.this$0;
            o602.k = null;
            o602.d = this.$result;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t60) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
