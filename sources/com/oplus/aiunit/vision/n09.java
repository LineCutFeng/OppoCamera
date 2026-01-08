package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GetFrameTask.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.GetFrameTask$grabImageFromTimelineSyncInMainThread$2$1$1$1", f = "GetFrameTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class n09 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancellableContinuation<Bitmap> $continuation;
    final /* synthetic */ ITimeline $currentTimeline;
    int label;
    final /* synthetic */ p09 this$0;

    /* compiled from: GetFrameTask.kt */
    /* loaded from: classes11.dex */
    public static final class a implements IImageGrabListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CancellableContinuation<Bitmap> f7399a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.graphics.Bitmap> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Bitmap> cancellableContinuation) {
            this.f7399a = cancellableContinuation;
        }

        @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener
        public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
            this.f7399a.resumeWith(Result.m99constructorimpl(bitmap));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super android.graphics.Bitmap> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n09(ITimeline iTimeline, p09 p09, CancellableContinuation<? super Bitmap> cancellableContinuation, Continuation<? super n09> continuation) {
        super(2, continuation);
        this.$currentTimeline = iTimeline;
        this.this$0 = p09;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n09(this.$currentTimeline, this.this$0, this.$continuation, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ITimeline iTimeline = this.$currentTimeline;
            p09 p09 = this.this$0;
            iTimeline.grabImageFromTimelineAsync(new o89(p09.f8298a, p09.d, tgn.e.a().c(), Bitmap.Config.ARGB_8888, yk4.h()), new a(this.$continuation));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n09) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
