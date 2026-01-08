package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel$makeWorkAsync$1", f = "GifSynthesisAddPhotoViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class c39 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ dka $resourcingAbility;
    int label;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c39(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, dka dka, qlc qlc, Continuation<? super c39> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
        this.$resourcingAbility = dka;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c39(this.this$0, this.$resourcingAbility, this.$mediaItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel = this.this$0;
            dka dka = this.$resourcingAbility;
            qlc qlc = this.$mediaItem;
            gifSynthesisAddPhotoViewModel.getClass();
            sxi b = txi.b(qlc);
            Bitmap bitmap = null;
            if (b != null) {
                rxi rxi = new rxi(m6m.g(0), 0, 0, null, null, null, 62);
                yu2.g gVar = yu2.g.b;
                Intrinsics.checkNotNullParameter(gVar, "<set-?>");
                rxi.g = gVar;
                Unit unit = Unit.INSTANCE;
                pxa a2 = dka.a.a(dka, b, rxi, null, 12);
                if (a2 != null) {
                    bitmap = (Bitmap) a2.f8733a;
                }
            }
            return w52.C(bitmap, qlc.K(), false);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
        return ((c39) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
