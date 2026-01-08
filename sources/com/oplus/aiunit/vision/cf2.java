package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: BrightenSessionManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.BrightenSessionManager$adjustEdrEnterRateTemporary$2$job$1", f = "BrightenSessionManager.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class cf2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $duration;
    final /* synthetic */ IScreen.EdrScene $scene;
    int label;
    final /* synthetic */ af2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cf2(long j, af2 af2, Context context, IScreen.EdrScene edrScene, Continuation<? super cf2> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.this$0 = af2;
        this.$context = context;
        this.$scene = edrScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cf2(this.$duration, this.this$0, this.$context, this.$scene, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$duration;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        af2 af2 = this.this$0;
        Context context = this.$context;
        IScreen.EdrScene edrScene = this.$scene;
        af2.r(context, edrScene, af2.o(edrScene));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cf2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
