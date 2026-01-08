package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import com.oplus.gallery.photopager.d;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WindowStateReply.kt */
/* loaded from: classes10.dex */
public abstract class q4o extends t7l {
    public final sxk e;
    public final sxk f;
    public final u7l<q4o> g;
    public boolean h;
    public final p4o i = p4o.INSTANCE;

    /* compiled from: WindowStateReply.kt */
    @DebugMetadata(c = "com.oplus.gallery.photopager.strategy.windowstrategy.WindowStateEvent$success$1", f = "WindowStateReply.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ q4o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(q4o q4o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = q4o;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.this$0.d()) {
                    this.this$0.getClass();
                    n85.c("WindowStateEvent", "[success] can't reply twice", null);
                    return Unit.INSTANCE;
                }
                if (this.this$0.h) {
                    n85.f("WindowStateEvent", "[success] event has been canceled, check StateReply.isCanceled before calling success()", null);
                }
                q4o q4o = this.this$0;
                Result.Companion companion = Result.Companion;
                q4o.c = Result.m98boximpl(Result.m99constructorimpl(q4o.b));
                q4o q4o2 = this.this$0;
                q4o2.g.a(q4o2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q4o(sxk sxk, sxk sxk2, u7l u7l, r4o.g gVar, d dVar) {
        super(dVar, gVar);
        Intrinsics.checkNotNullParameter(sxk, "fromState");
        Intrinsics.checkNotNullParameter(sxk2, "toState");
        Intrinsics.checkNotNullParameter(u7l, "replyObserver");
        Intrinsics.checkNotNullParameter(gVar, "replyFor");
        Intrinsics.checkNotNullParameter(dVar, "slot");
        this.e = sxk;
        this.f = sxk2;
        this.g = u7l;
    }

    @Override // com.oplus.aiunit.vision.t7l
    public final void a(RuntimeException runtimeException) {
        Intrinsics.checkNotNullParameter(runtimeException, "failedException");
        Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new o4o(runtimeException, this, null), 1, null);
    }

    @Override // com.oplus.aiunit.vision.t7l
    public final boolean c() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.t7l
    public final void e() {
        Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new a(this, null), 1, null);
    }

    public Function0<Unit> f() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.t7l
    public final String toString() {
        return "WindowStateEvent(fromState=" + this.e + ", toState=" + this.f + "), " + super.toString();
    }
}
