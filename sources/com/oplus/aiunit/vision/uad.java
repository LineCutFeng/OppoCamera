package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MultiBrightenAreaScheduler.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaScheduler$assignSessionIndexWhenSessionOpen$1", f = "MultiBrightenAreaScheduler.kt", i = {}, l = {644}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class uad extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ xe2 $session;
    Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uad(xe2 xe2, g gVar, Function0<Unit> function0, Continuation<? super uad> continuation) {
        super(2, continuation);
        this.$session = xe2;
        this.this$0 = gVar;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new uad(this.$session, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        xe2 xe2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("MultiBrightenAreaScheduler.assignSessionIndexWhenSessionOpen.PREVIEW_ENTER");
            xe2 xe22 = this.$session;
            ze2 ze2 = this.this$0.e;
            int i2 = xe22.h;
            this.L$0 = xe22;
            this.label = 1;
            Object c = ze2.c(i2, true, this);
            if (c == coroutine_suspended) {
                return coroutine_suspended;
            }
            xe2 = xe22;
            obj = c;
        } else if (i == 1) {
            xe2 = (xe2) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        xe2.e = ((Number) obj).intValue();
        this.$callback.invoke();
        qi8.g();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((uad) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
