package com.oplus.aiunit.vision;

import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* compiled from: ImageQualityEnhanceIntroductionDialogBuilder.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceIntroductionDialogBuilder$createView$1$2$1$1", f = "ImageQualityEnhanceIntroductionDialogBuilder.kt", i = {}, l = {84, 86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class dva extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConstraintLayout $imgQualityEnhanceTxtLayout;
    int label;
    final /* synthetic */ ImageQualityEnhanceIntroductionDialogBuilder this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dva(ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder, ConstraintLayout constraintLayout, Continuation<? super dva> continuation) {
        super(2, continuation);
        this.this$0 = imageQualityEnhanceIntroductionDialogBuilder;
        this.$imgQualityEnhanceTxtLayout = constraintLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new dva(this.this$0, this.$imgQualityEnhanceTxtLayout, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AlertDialog alertDialog = this.this$0.c;
            if (alertDialog == null || !alertDialog.isShowing()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                this.label = 1;
                if (DelayKt.delay(1500, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder = this.this$0;
            ConstraintLayout constraintLayout = this.$imgQualityEnhanceTxtLayout;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "$imgQualityEnhanceTxtLayout");
            ImageQualityEnhanceIntroductionDialogBuilder.a(imageQualityEnhanceIntroductionDialogBuilder, constraintLayout, 0.0f, false);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder2 = this.this$0;
        ConstraintLayout constraintLayout2 = this.$imgQualityEnhanceTxtLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "$imgQualityEnhanceTxtLayout");
        ImageQualityEnhanceIntroductionDialogBuilder.a(imageQualityEnhanceIntroductionDialogBuilder2, constraintLayout2, 1.0f, true);
        this.label = 2;
        if (DelayKt.delay(1750, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        ImageQualityEnhanceIntroductionDialogBuilder imageQualityEnhanceIntroductionDialogBuilder = this.this$0;
        ConstraintLayout constraintLayout = this.$imgQualityEnhanceTxtLayout;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "$imgQualityEnhanceTxtLayout");
        ImageQualityEnhanceIntroductionDialogBuilder.a(imageQualityEnhanceIntroductionDialogBuilder, constraintLayout, 0.0f, false);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((dva) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
