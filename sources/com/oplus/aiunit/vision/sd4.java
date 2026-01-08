package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollagePopoutGuideViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.guide.CollagePopoutGuideViewBinder$bind$1$1$1$1", f = "CollagePopoutGuideViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class sd4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ COUIRoundImageView $guideAnimPlaceholder;
    final /* synthetic */ TextureView $guideAnimView;
    final /* synthetic */ CollageGuideViewModel.b $guideViewState;
    final /* synthetic */ COUIButton $okBtn;
    final /* synthetic */ LinearLayout $textContainerView;
    int label;
    final /* synthetic */ vd4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sd4(vd4 vd4, COUIButton cOUIButton, LinearLayout linearLayout, CollageGuideViewModel.b bVar, TextureView textureView, COUIRoundImageView cOUIRoundImageView, Continuation<? super sd4> continuation) {
        super(2, continuation);
        this.this$0 = vd4;
        this.$okBtn = cOUIButton;
        this.$textContainerView = linearLayout;
        this.$guideViewState = bVar;
        this.$guideAnimView = textureView;
        this.$guideAnimPlaceholder = cOUIRoundImageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sd4(this.this$0, this.$okBtn, this.$textContainerView, this.$guideViewState, this.$guideAnimView, this.$guideAnimPlaceholder, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            vd4 vd4 = this.this$0;
            COUIButton cOUIButton = this.$okBtn;
            LinearLayout linearLayout = this.$textContainerView;
            CollageGuideViewModel.b bVar = this.$guideViewState;
            vd4.getClass();
            if (cOUIButton != null) {
                ViewGroup.LayoutParams layoutParams = cOUIButton.getLayoutParams();
                layoutParams.width = bVar.f13881a;
                cOUIButton.setLayoutParams(layoutParams);
            }
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                layoutParams2.width = bVar.f13881a;
                linearLayout.setGravity(bVar.b);
                linearLayout.setLayoutParams(layoutParams2);
            }
            vd4 vd42 = this.this$0;
            MediaPlayer mediaPlayer = this.$guideViewState.c;
            TextureView textureView = this.$guideAnimView;
            Intrinsics.checkNotNullExpressionValue(textureView, "$guideAnimView");
            if (!Intrinsics.areEqual(vd42.f11197a.get(), mediaPlayer)) {
                vd42.f11197a = new WeakReference<>(mediaPlayer);
                if (mediaPlayer != null) {
                    textureView.setSurfaceTextureListener(new ud4(mediaPlayer));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    textureView.setSurfaceTextureListener(null);
                }
            }
            Bitmap bitmap = this.$guideViewState.d;
            if (bitmap != null) {
                this.$guideAnimPlaceholder.setImageBitmap(bitmap);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sd4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
