package com.oplus.aiunit.vision;

import com.baidu.mapapi.SDKInitializer;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Lazy;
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

/* compiled from: AihdTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aihd.track.AihdTrackHelper$trackAihdData$1", f = "AihdTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class db0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ bb0 $entry;
    int label;

    /* compiled from: AihdTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ bb0 $entry;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bb0 bb0) {
            super(1);
            this.$entry = bb0;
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
            singleTrack.putProperty("result_type", Integer.valueOf(this.$entry.f2287a));
            singleTrack.putProperty("enter_type", Integer.valueOf(this.$entry.b));
            singleTrack.putProperty(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(this.$entry.c));
            singleTrack.putProperty("refused_type", Integer.valueOf(this.$entry.d));
            singleTrack.putProperty("cost_time", Long.valueOf(this.$entry.e));
            singleTrack.putProperty("down_scale", Integer.valueOf(this.$entry.f));
            singleTrack.putProperty("from_camera", Boolean.valueOf(this.$entry.g));
            singleTrack.putProperty("telephoto", Integer.valueOf(this.$entry.h));
            Lazy lazy = cb0.f2701a;
            ln0.a(((Boolean) cb0.f2701a.getValue()).booleanValue() ? 2 : 1, singleTrack, "function_type");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public db0(bb0 bb0, Continuation<? super db0> continuation) {
        super(2, continuation);
        this.$entry = bb0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new db0(this.$entry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = cb0.f2701a;
            ynm.c(kom.b, "2006025020", "2006025", null, false, new a(this.$entry), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((db0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
