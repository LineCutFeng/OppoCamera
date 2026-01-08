package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$onSeekCapturedFrame$1", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class y1e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $seekBoxBitmap;
    int label;
    final /* synthetic */ OliveSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y1e(OliveSection oliveSection, Bitmap bitmap, Continuation<? super y1e> continuation) {
        super(2, continuation);
        this.this$0 = oliveSection;
        this.$seekBoxBitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new y1e(this.this$0, this.$seekBoxBitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            oliveSection.D0().setCurrentSelectBitmap(this.$seekBoxBitmap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((y1e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
