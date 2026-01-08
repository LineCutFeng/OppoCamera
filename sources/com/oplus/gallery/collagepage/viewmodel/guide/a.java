package com.oplus.gallery.collagepage.viewmodel.guide;

import android.media.MediaPlayer;
import com.oplus.aiunit.vision.ta4;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageGuideViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel$initMediaPlayer$mediaPlayer$1$1$1", f = "CollageGuideViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MediaPlayer $this_apply;
    int label;
    final /* synthetic */ CollageGuideViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(CollageGuideViewModel collageGuideViewModel, MediaPlayer mediaPlayer, Continuation<? super a> continuation) {
        super(2, continuation);
        this.this$0 = collageGuideViewModel;
        this.$this_apply = mediaPlayer;
    }

    /* access modifiers changed from: private */
    public static final CollageGuideViewModel.c invokeSuspend$lambda$0(CollageGuideViewModel.c cVar) {
        Intrinsics.checkNotNull(cVar);
        boolean z = cVar.f13882a;
        cVar.getClass();
        return new CollageGuideViewModel.c(z, true);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new a(this.this$0, this.$this_apply, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CollageGuideViewModel collageGuideViewModel = this.this$0;
            MediaPlayer mediaPlayer = this.$this_apply;
            CollageGuideViewModel.c updateAndGet = collageGuideViewModel.b.updateAndGet(new ta4());
            Intrinsics.checkNotNullExpressionValue(updateAndGet, "updateAndGet(...)");
            CollageGuideViewModel.y(mediaPlayer, updateAndGet);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
