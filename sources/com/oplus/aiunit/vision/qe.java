package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIGraffitiVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiVM$notifyGenerateImageSuccess$2$3$1", f = "AIGraffitiVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class qe extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ pc $record;
    int label;
    final /* synthetic */ de this$0;

    /* compiled from: AIGraffitiVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<d4a, Unit> {
        final /* synthetic */ de this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(de deVar) {
            super(1);
            this.this$0 = deVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d4a d4a) {
            invoke(d4a);
            return Unit.INSTANCE;
        }

        public final void invoke(d4a d4a) {
            this.this$0.getClass();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qe(de deVar, pc pcVar, Continuation<? super qe> continuation) {
        super(2, continuation);
        this.this$0 = deVar;
        this.$record = pcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qe(this.this$0, this.$record, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            de deVar = this.this$0;
            s96.g(deVar, this.$record, OperatingType.ONLY_EFFECT, false, new a(deVar), 4);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qe) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
