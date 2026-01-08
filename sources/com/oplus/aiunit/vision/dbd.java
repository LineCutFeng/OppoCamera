package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MultiBrightenAreaScheduler.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.hdr.MultiBrightenAreaScheduler$onSessionClosed$4", f = "MultiBrightenAreaScheduler.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class dbd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ xe2 $session;
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dbd(xe2 xe2, g gVar, Continuation<? super dbd> continuation) {
        super(2, continuation);
        this.$session = xe2;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dbd(this.$session, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("MultiBrightenAreaScheduler.onSessionClosed.recycleIndex");
            xe2 xe2 = this.$session;
            synchronized (xe2.f) {
                i = xe2.e;
                xe2.e = -1;
            }
            ze2 ze2 = this.this$0.e;
            int i3 = this.$session.h;
            this.label = 1;
            if (ze2.d(i3, i, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        qi8.g();
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dbd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
