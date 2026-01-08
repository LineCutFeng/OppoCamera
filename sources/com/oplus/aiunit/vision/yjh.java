package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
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

/* compiled from: PortraitBlurTrackHelper.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.portraitblur.track.PortraitBlurTrackHelper$trackPortraitBlurData$1", f = "PortraitBlurTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class yjh extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Float $fNumber;
    final /* synthetic */ boolean $fromBigImage;
    final /* synthetic */ boolean $isConfirm;
    final /* synthetic */ boolean $isFront;
    int label;

    /* compiled from: PortraitBlurTrackHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<SingleTrack, Unit> {
        final /* synthetic */ Float $fNumber;
        final /* synthetic */ boolean $fromBigImage;
        final /* synthetic */ boolean $isConfirm;
        final /* synthetic */ boolean $isFront;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Float f, boolean z2, boolean z3) {
            super(1);
            this.$isConfirm = z;
            this.$fNumber = f;
            this.$isFront = z2;
            this.$fromBigImage = z3;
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
            singleTrack.putProperty("oper_type", Integer.valueOf(this.$isConfirm ? 1 : 0));
            singleTrack.putProperty("f_number", this.$fNumber);
            singleTrack.putProperty("front_or_rear", Integer.valueOf(!this.$isFront ? 1 : 0));
            ln0.a(this.$fromBigImage ? 1 : 0, singleTrack, TypedValues.TransitionType.S_FROM);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yjh(boolean z, Float f, boolean z2, boolean z3, Continuation<? super yjh> continuation) {
        super(2, continuation);
        this.$isConfirm = z;
        this.$fNumber = f;
        this.$isFront = z2;
        this.$fromBigImage = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new yjh(this.$isConfirm, this.$fNumber, this.$isFront, this.$fromBigImage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ynm.c(kom.b, "2006025054", "2006025", null, false, new a(this.$isConfirm, this.$fNumber, this.$isFront, this.$fromBigImage), 12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((yjh) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
