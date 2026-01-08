package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WindowStateReply.kt */
@DebugMetadata(c = "com.oplus.gallery.photopager.strategy.windowstrategy.WindowStateEvent$fail$1", f = "WindowStateReply.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class o4o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Throwable $failedException;
    int label;
    final /* synthetic */ q4o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o4o(Throwable th, q4o q4o, Continuation<? super o4o> continuation) {
        super(2, continuation);
        this.$failedException = th;
        this.this$0 = q4o;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new o4o(this.$failedException, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$failedException.getMessage(), "reply.failure.timeout")) {
                if (this.this$0.d()) {
                    this.this$0.getClass();
                    n85.c("WindowStateEvent", "[fail] can't reply twice", null);
                    return Unit.INSTANCE;
                }
                if (this.this$0.h) {
                    n85.f("WindowStateEvent", "[fail] event has been canceled, check StateReply.isCanceled before calling fail()", null);
                }
                q4o q4o = this.this$0;
                Result.Companion companion = Result.Companion;
                q4o.c = Result.m98boximpl(Result.m99constructorimpl(ResultKt.createFailure(this.$failedException)));
            }
            q4o q4o2 = this.this$0;
            q4o2.g.a(q4o2);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((o4o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
