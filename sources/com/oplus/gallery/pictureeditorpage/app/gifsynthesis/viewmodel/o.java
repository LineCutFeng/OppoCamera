package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.baidu.platform.comapi.UIMsg;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.sxi;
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
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updatePreviewResDataFromPath$2", f = "GifSynthesisViewModel.kt", i = {}, l = {524}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class o extends SuspendLambda implements Function1<Continuation<? super sxi>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$updatePreviewResDataFromPath$2$1", f = "GifSynthesisViewModel.kt", i = {}, l = {UIMsg.MsgDefine.MSG_MSG_CENTER}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super sxi>, Object> {
        final /* synthetic */ qlc $mediaItem;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$mediaItem = qlc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$mediaItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                qlc qlc = this.$mediaItem;
                GifSynthesisViewModel.GifContentSizeType gifContentSizeType = GifSynthesisViewModel.GifContentSizeType.PreviewThumb;
                GifContentType gifContentType = GifContentType.PreviewThumbnail;
                this.label = 1;
                obj = GifSynthesisViewModel.H(gifSynthesisViewModel, qlc, gifContentSizeType, gifContentType, this);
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

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super sxi> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, Continuation<? super o> continuation) {
        super(1, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new o(this.this$0, this.$mediaItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            a aVar = new a(this.this$0, this.$mediaItem, null);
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

    public final Object invoke(Continuation<? super sxi> continuation) {
        return ((o) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
