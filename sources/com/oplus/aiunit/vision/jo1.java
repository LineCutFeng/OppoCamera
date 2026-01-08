package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BaseConditionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.basecloudability.sync.BaseConditionManager$requestDisallowSync$3", f = "BaseConditionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class jo1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseConditionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jo1(BaseConditionManager baseConditionManager, Continuation<? super jo1> continuation) {
        super(2, continuation);
        this.this$0 = baseConditionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jo1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.i();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jo1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
