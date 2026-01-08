package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AbstractVideoTransformChannel.kt */
@DebugMetadata(c = "com.oplus.gallery.abilities.transform.channel.AbstractVideoTransformChannel$runOnMeicamEditThread$1", f = "AbstractVideoTransformChannel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class pq extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ String $functionTag;
    final /* synthetic */ Function0<Unit> $runAction;
    int label;
    final /* synthetic */ kq this$0;

    /* compiled from: AbstractVideoTransformChannel.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Function1<Throwable, Unit> $errorAction;
        final /* synthetic */ String $functionTag;
        final /* synthetic */ Function0<Unit> $runAction;
        final /* synthetic */ kq this$0;

        /* compiled from: AbstractVideoTransformChannel.kt */
        /* renamed from: com.oplus.aiunit.vision.pq$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public static final class C0392a extends Lambda implements Function0<String> {
            final /* synthetic */ String $functionTag;
            final /* synthetic */ Throwable $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0392a(String str, Throwable th) {
                super(0);
                this.$functionTag = str;
                this.$it = th;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<" + this.$functionTag + ">  transform error " + this.$it;
            }
        }

        /* compiled from: AbstractVideoTransformChannel.kt */
        /* loaded from: classes6.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ String $functionTag;
            final /* synthetic */ long $start;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, long j) {
                super(0);
                this.$functionTag = str;
                this.$start = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<");
                sb.append(this.$functionTag);
                sb.append("> timeSpent ");
                return gg8.a(System.currentTimeMillis(), this.$start, sb);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kq kqVar, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, String str) {
            super(0);
            this.this$0 = kqVar;
            this.$runAction = function0;
            this.$errorAction = function1;
            this.$functionTag = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            long currentTimeMillis = System.currentTimeMillis();
            Function0<Unit> function0 = this.$runAction;
            try {
                Result.Companion companion = Result.Companion;
                function0.invoke();
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            kq kqVar = this.this$0;
            Function1<Throwable, Unit> function1 = this.$errorAction;
            String str = this.$functionTag;
            Throwable r2 = Result.m102exceptionOrNullimpl(obj);
            if (r2 != null) {
                kg8.s(kqVar.i(), 3, null, new C0392a(str, r2), 4);
                if (function1 != null) {
                    function1.invoke(r2);
                }
            }
            kg8.c(this.this$0.i(), 3, new b(this.$functionTag, currentTimeMillis));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pq(kq kqVar, String str, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super pq> continuation) {
        super(2, continuation);
        this.this$0 = kqVar;
        this.$functionTag = str;
        this.$runAction = function0;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pq(this.this$0, this.$functionTag, this.$runAction, this.$errorAction, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b(this.this$0.i() + '_' + this.$functionTag, new a(this.this$0, this.$runAction, this.$errorAction, this.$functionTag));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pq) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
