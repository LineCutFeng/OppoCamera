package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.editing.sink.c;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MosaicVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicVM$onAutoPrivacyMosaicRequested$1", f = "MosaicVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class n7d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ a.d $event;
    int label;
    final /* synthetic */ k7d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n7d(k7d k7d, a.d dVar, Continuation<? super n7d> continuation) {
        super(2, continuation);
        this.this$0 = k7d;
        this.$event = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n7d(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            k7d k7d = this.this$0;
            boolean z = this.$event.f14847a;
            c cVar = k7d.P;
            k7d.o();
            b7d.c("2006024001", new z6d(z, 0, k7d.G));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n7d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
