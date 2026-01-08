package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$makeOliveWorkAsync$2", f = "GifSynthesisAddPhotoViewModel.kt", i = {}, l = {538}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class b39 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ CompletableDeferred<Boolean> $completableDeferred;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ t3e $oliveThumbnailParser;
    final /* synthetic */ long $timeMs;
    int label;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b39(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, t3e t3e, qlc qlc, long j, CompletableDeferred<Boolean> completableDeferred, Continuation<? super b39> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$oliveThumbnailParser = t3e;
        this.$mediaItem = qlc;
        this.$timeMs = j;
        this.$completableDeferred = completableDeferred;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b39(this.this$0, this.$oliveThumbnailParser, this.$mediaItem, this.$timeMs, this.$completableDeferred, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel = this.this$0;
            t3e t3e = this.$oliveThumbnailParser;
            qlc qlc = this.$mediaItem;
            long j = this.$timeMs;
            this.label = 1;
            obj = GifSynthesisAddPhotoViewModel.E(gifSynthesisAddPhotoViewModel, t3e, qlc, j, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) obj;
        CompletableDeferred<Boolean> completableDeferred = this.$completableDeferred;
        if (completableDeferred != null) {
            Boxing.boxBoolean(completableDeferred.complete(Boxing.boxBoolean(true)));
        }
        return bitmap;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((b39) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
