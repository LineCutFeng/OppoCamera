package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vtk;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;

/* compiled from: SlidingShowPagingManager.kt */
@DebugMetadata(c = "com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowPagingManager$updateContentRange$1", f = "SlidingShowPagingManager.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ytk extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ vei $newRange;
    int label;
    final /* synthetic */ vtk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ytk(vtk vtk, vei vei, Continuation<? super ytk> continuation) {
        super(1, continuation);
        this.this$0 = vtk;
        this.$newRange = vei;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ytk(this.this$0, this.$newRange, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            vtk vtk = this.this$0;
            Channel<vtk.a> channel = vtk.q;
            vtk.a aVar = new vtk.a(vtk.g, this.$newRange, CollectionsKt.emptyList(), CollectionsKt.emptyList());
            this.label = 1;
            if (channel.send(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        vtk vtk2 = this.this$0;
        Job job = vtk2.o;
        if (job == null) {
            job = (Job) vtk2.n.invoke(new wtk(vtk2, null));
            job.invokeOnCompletion(new xtk(vtk2, job));
        }
        vtk2.o = job;
        this.this$0.g = this.$newRange;
        kg8.e("PagingManager", "[updateContentRange] reloadingContentRange: " + this.this$0.g, null);
        return Unit.INSTANCE;
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((ytk) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
