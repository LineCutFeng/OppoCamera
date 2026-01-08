package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OliveBeanId;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$notifyUpdateCover$1", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class u1e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u1e(OliveSection oliveSection, Continuation<? super u1e> continuation) {
        super(2, continuation);
        this.this$0 = oliveSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u1e(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OliveSection oliveSection = this.this$0;
            oliveSection.P = false;
            gmd<Unit> gmd = oliveSection.Y;
            if (gmd != null) {
                gmd.a(new w3e(OliveBeanId.COVER, 0, false, false, null, 0, 0, -2));
            }
            this.this$0.S0(true, false);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u1e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
