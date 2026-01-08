package com.oplus.aisubsystem.sdk.common.tasks.impl;

import com.oplus.aisubsystem.sdk.common.tasks.TaskCompletionSource;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H@"}, d2 = {"TResult", "Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.oplus.aisubsystem.sdk.common.tasks.impl.CompletableFutureTasks$execute$2", f = "CompletableFutureTasks.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CompletableFutureTasks$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public /* synthetic */ Object f1607a;
    public final /* synthetic */ Supplier<TResult> b;
    public final /* synthetic */ TaskCompletionSource<TResult> c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CompletableFutureTasks$execute$2(Supplier<TResult> supplier, TaskCompletionSource<TResult> taskCompletionSource, Continuation<? super CompletableFutureTasks$execute$2> continuation) {
        super(2, continuation);
        this.b = supplier;
        this.c = taskCompletionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CompletableFutureTasks$execute$2 completableFutureTasks$execute$2 = new CompletableFutureTasks$execute$2(this.b, this.c, continuation);
        completableFutureTasks$execute$2.f1607a = obj;
        return completableFutureTasks$execute$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f1607a;
        Object obj2 = this.b.get();
        if (obj2 != null) {
            this.c.setResult(obj2);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.c.setErrorInfo(-1, null);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CompletableFutureTasks$execute$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
