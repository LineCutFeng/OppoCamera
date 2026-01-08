package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.t3e;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updatePreviewResDataFromTimeMs$2", f = "GifSynthesisViewModel.kt", i = {}, l = {560}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class p extends SuspendLambda implements Function1<Continuation<? super Bitmap>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ long $timeMs;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updatePreviewResDataFromTimeMs$2$1", f = "GifSynthesisViewModel.kt", i = {}, l = {561}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ long $timeMs;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$mediaItem = qlc;
            this.$timeMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$mediaItem, this.$timeMs, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                qlc qlc = this.$mediaItem;
                long j = this.$timeMs;
                GifSynthesisViewModel.GifContentSizeType gifContentSizeType = GifSynthesisViewModel.GifContentSizeType.PreviewThumb;
                GifContentType gifContentType = GifContentType.PreviewThumbnail;
                t3e t3e = gifSynthesisViewModel.r;
                this.label = 1;
                obj = gifSynthesisViewModel.W(qlc, j, gifContentSizeType, gifContentType, t3e, null, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, long j, Continuation<? super p> continuation) {
        super(1, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$mediaItem = qlc;
        this.$timeMs = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new p(this.this$0, this.$mediaItem, this.$timeMs, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.this$0, this.$mediaItem, this.$timeMs, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(SDKConfig.CWR_TIME, aVar, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(Continuation<? super Bitmap> continuation) {
        return ((p) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
