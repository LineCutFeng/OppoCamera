package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MosaicVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicVM$trackMosaicFunctionUsage$1", f = "MosaicVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b8d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ k7d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b8d(k7d k7d, Continuation<? super b8d> continuation) {
        super(2, continuation);
        this.this$0 = k7d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b8d(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            k7d k7d = this.this$0;
            c cVar = k7d.P;
            k7d.o();
            k7d k7d2 = this.this$0;
            String str = k7d2.G;
            c7d c7d = k7d2.O;
            b7d.c("2006024004", new y6d(str, c7d.f2668a, c7d.b, c7d.c));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b8d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
