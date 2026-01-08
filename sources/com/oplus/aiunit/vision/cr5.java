package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$onContentAnimationStart$2", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class cr5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cr5(DoodleSection doodleSection, Continuation<? super cr5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cr5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DoodleSection.x0(this.this$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cr5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
