package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.aiwatermark.constvalue.Constant;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GroupPhotoAbilityImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.GroupPhotoAbilityImpl$cancelExpOptimizingTask$1", f = "GroupPhotoAbilityImpl.kt", i = {}, l = {Constant.CODE_INVALID_INPUT_ROAD_DYNAMIC_RANGE_SCHEME_ARGS}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class r99 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ q99 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r99(q99 q99, Continuation<? super r99> continuation) {
        super(2, continuation);
        this.this$0 = q99;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r99(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            aba e3 = this.this$0.e3();
            this.label = 1;
            if (e3.d() == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r99) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
