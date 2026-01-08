package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BorderTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.border.track.BorderTrackHelper$trackBorderData$1", f = "BorderTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class q92 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ p92 $entry;
    int label;

    /* compiled from: BorderTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ p92 $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(p92 p92) {
            super(1);
            this.$entry = p92;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
            invoke(singleTrack);
            return Unit.INSTANCE;
        }

        public final void invoke(SingleTrack singleTrack) {
            Intrinsics.checkNotNullParameter(singleTrack, FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK);
            singleTrack.putProperty("result_type", Integer.valueOf(this.$entry.f8390a));
            singleTrack.putProperty("device", Integer.valueOf(this.$entry.b));
            ln0.a(this.$entry.c, singleTrack, "border_type");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q92(p92 p92, Continuation<? super q92> continuation) {
        super(2, continuation);
        this.$entry = p92;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q92(this.$entry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ynm.c(kom.b, "2006025017", "2006025", null, false, new a(this.$entry), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q92) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
