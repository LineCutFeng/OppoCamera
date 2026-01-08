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
import kotlinx.coroutines.DelayKt;

/* compiled from: TimelineTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.helper.TimelineTrackHelper$trackPickedPage$1", f = "TimelineTrackHelper.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class pfm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $duration;
    final /* synthetic */ int $exposureCount;
    final /* synthetic */ String $fromPage;
    final /* synthetic */ String $page;
    int label;

    /* compiled from: TimelineTrackHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ long $duration;
        final /* synthetic */ int $exposureCount;
        final /* synthetic */ String $fromPage;
        final /* synthetic */ String $page;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, long j, int i, String str2) {
            super(1);
            this.$page = str;
            this.$duration = j;
            this.$exposureCount = i;
            this.$fromPage = str2;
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
            singleTrack.putProperty("current_page", this.$page);
            singleTrack.putProperty("exposure_duration", Long.valueOf(this.$duration));
            singleTrack.putProperty("exposure_cnt", Integer.valueOf(this.$exposureCount));
            singleTrack.putProperty("from_page", this.$fromPage);
            singleTrack.save();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pfm(String str, long j, int i, String str2, Continuation<? super pfm> continuation) {
        super(2, continuation);
        this.$page = str;
        this.$duration = j;
        this.$exposureCount = i;
        this.$fromPage = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pfm(this.$page, this.$duration, this.$exposureCount, this.$fromPage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(3000, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ynm.c(kom.b, "2006001009", "2006001", null, false, new a(this.$page, this.$duration, this.$exposureCount, this.$fromPage), 12);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pfm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
