package com.oplus.aiunit.vision;

import com.baidu.mapapi.SDKInitializer;
import com.oplus.aiunit.vision.o84;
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

/* compiled from: CollageErrorTrackViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.track.CollageErrorTrackViewModel$doTrack$1", f = "CollageErrorTrackViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class p84 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ o84.a $resultEntry;
    int label;
    final /* synthetic */ o84 this$0;

    /* compiled from: CollageErrorTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ o84.a $resultEntry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(o84.a aVar) {
            super(1);
            this.$resultEntry = aVar;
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
            singleTrack.putProperty("entrance_type", Integer.valueOf(this.$resultEntry.f7932a));
            singleTrack.putProperty("asset_count", Integer.valueOf(this.$resultEntry.b));
            ln0.a(this.$resultEntry.c, singleTrack, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p84(o84 o84, o84.a aVar, Continuation<? super p84> continuation) {
        super(2, continuation);
        this.this$0 = o84;
        this.$resultEntry = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p84(this.this$0, this.$resultEntry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            o84 o84 = this.this$0;
            a aVar = new a(this.$resultEntry);
            o84.getClass();
            ynm.c(kom.b, "2006028003", "2006028", null, false, aVar, 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((p84) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
