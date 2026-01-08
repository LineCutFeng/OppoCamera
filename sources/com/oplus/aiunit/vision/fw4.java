package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CoroutineScopeExt.kt */
/* loaded from: classes9.dex */
public final class fw4 {

    /* compiled from: CoroutineScopeExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.ext.CoroutineScopeExtKt$runOnUiThreadInner$1", f = "CoroutineScopeExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CoroutineScopeExt.kt */
    @DebugMetadata(c = "com.oplus.gallery.foundation.util.ext.CoroutineScopeExtKt$runOnWorkThread$1", f = "CoroutineScopeExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void a(CoroutineScope coroutineScope, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<this>");
        Intrinsics.checkNotNullParameter(function0, "block");
        e(coroutineScope, tfj.i(Dispatchers.INSTANCE).getImmediate(), function0);
    }

    public static final void b(CoroutineScope coroutineScope, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(function0, "block");
        e(coroutineScope, tfj.i(Dispatchers.INSTANCE), function0);
    }

    public static void d(Function0 function0) {
        y41 y41 = y41.f12395a;
        Intrinsics.checkNotNullParameter(y41, "scope");
        Intrinsics.checkNotNullParameter(function0, "block");
        e(y41, tfj.i(Dispatchers.INSTANCE).getImmediate(), function0);
    }

    public static final void e(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function0<Unit> function0) {
        if (s6o.j()) {
            function0.invoke();
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new a(function0, null), 2, null);
        }
    }

    public static final void f(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(coroutineScope, "scope");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(function0, "block");
        if (s6o.j()) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, coroutineContext, null, new b(function0, null), 2, null);
        } else {
            function0.invoke();
        }
    }

    public static /* synthetic */ void g(CoroutineDispatcher coroutineDispatcher, Function0 function0, int i) {
        y41 y41;
        if ((i & 1) != 0) {
            y41 = y41.f12395a;
        } else {
            y41 = null;
        }
        if ((i & 2) != 0) {
            coroutineDispatcher = Dispatchers.getDefault();
        }
        f(y41, coroutineDispatcher, function0);
    }
}
