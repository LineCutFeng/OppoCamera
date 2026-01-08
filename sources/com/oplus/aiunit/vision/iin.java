package com.oplus.aiunit.vision;

import android.media.MediaExtractor;
import java.io.File;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__CollectionKt;

/* compiled from: VideoSplitWorker.kt */
@DebugMetadata(c = "com.oplus.gallery.plugins.slowmotion.video.VideoSplitWorker$doSplit$2", f = "VideoSplitWorker.kt", i = {0}, l = {64}, m = "invokeSuspend", n = {"extractor"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class iin extends SuspendLambda implements Function1<Continuation<? super List<? extends File>>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ hin this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iin(hin hin, Continuation<? super iin> continuation) {
        super(1, continuation);
        this.this$0 = hin;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new iin(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MediaExtractor mediaExtractor;
        Throwable th;
        MediaExtractor mediaExtractor2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(this.this$0.f5098a.getAbsolutePath());
                FilesKt.deleteRecursively(this.this$0.b);
                this.this$0.b.mkdirs();
                this.this$0.getClass();
                if (hin.c(mediaExtractor) < 0) {
                    cj0.f("VideoSplitWorker", "doWork: 未找到视频轨道", null);
                    mediaExtractor.release();
                    List emptyList = CollectionsKt.emptyList();
                    mediaExtractor.release();
                    return emptyList;
                }
                hin hin = this.this$0;
                File file = hin.f5098a;
                Flow flow = FlowKt.flow(new jin(hin, mediaExtractor, hin.c, hin.b, file, null));
                this.L$0 = mediaExtractor;
                this.label = 1;
                Object obj2 = FlowKt__CollectionKt.toList$default(flow, null, this, 1, null);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = obj2;
                mediaExtractor2 = mediaExtractor;
            } catch (Throwable th2) {
                th = th2;
                mediaExtractor.release();
                throw th;
            }
        } else if (i == 1) {
            mediaExtractor2 = (MediaExtractor) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                mediaExtractor = mediaExtractor2;
                th = th3;
                mediaExtractor.release();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        mediaExtractor2.release();
        return list;
    }

    public final Object invoke(Continuation<? super List<? extends File>> continuation) {
        return ((iin) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
