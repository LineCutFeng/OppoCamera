package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.hca;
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

/* compiled from: TransformVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.transform.TransformVM$saveInterceptor$1$1", f = "TransformVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class eum extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ hca.a<Bundle, Unit> $it;
    int label;
    final /* synthetic */ gtm this$0;

    /* compiled from: TransformVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ hca.a<Bundle, Unit> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(hca.a<Bundle, Unit> aVar) {
            super(0);
            this.$it = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            hca.a<Bundle, Unit> aVar = this.$it;
            aVar.proceed(aVar.getParam());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eum(gtm gtm, hca.a<Bundle, Unit> aVar, Continuation<? super eum> continuation) {
        super(2, continuation);
        this.this$0 = gtm;
        this.$it = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new eum(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            gtm.o(this.this$0, new a(this.$it));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((eum) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
