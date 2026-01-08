package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1$result$1$1", f = "WorkerPoolTaskExecutor.kt", i = {0}, l = {232}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nWorkerPoolTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor$Worker$run$1$result$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 FuncUtils.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/FuncUtilsKt\n*L\n1#1,231:1\n314#2,9:232\n323#2,2:249\n10#3,8:241\n*S KotlinDebug\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor$Worker$run$1$result$1$1\n*L\n159#1:232,9\n159#1:249,2\n161#1:241,8\n*E\n"})
/* loaded from: classes6.dex */
public final class WorkerPoolTaskExecutor$Worker$run$1$result$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public final /* synthetic */ Node $node;
    private /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerPoolTaskExecutor$Worker$run$1$result$1$1(Node node, Continuation<? super WorkerPoolTaskExecutor$Worker$run$1$result$1$1> continuation) {
        super(2, continuation);
        this.$node = node;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WorkerPoolTaskExecutor$Worker$run$1$result$1$1 workerPoolTaskExecutor$Worker$run$1$result$1$1 = new WorkerPoolTaskExecutor$Worker$run$1$result$1$1(this.$node, continuation);
        workerPoolTaskExecutor$Worker$run$1$result$1$1.L$0 = obj;
        return workerPoolTaskExecutor$Worker$run$1$result$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Node node = this.$node;
            this.L$0 = coroutineScope;
            this.L$1 = node;
            this.label = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            NodeContext nodeContext = new NodeContext(coroutineScope, JobKt.getJob(coroutineScope.getCoroutineContext()), cancellableContinuationImpl);
            try {
                Result.Companion companion = Result.Companion;
                node.run(nodeContext);
                Result.m99constructorimpl(Unit.INSTANCE);
            } catch (InterruptedException e) {
                throw e;
            } catch (CancellationException e2) {
                throw e2;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            Node node2 = (Node) this.L$1;
            CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((WorkerPoolTaskExecutor$Worker$run$1$result$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
