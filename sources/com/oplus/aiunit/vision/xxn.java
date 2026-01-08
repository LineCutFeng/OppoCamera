package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.R$dimen;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkPersonalizedEditVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditVM$createBlurPreviewBitmap$1", f = "WatermarkPersonalizedEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xxn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Bitmap, Unit> $block;
    int label;
    final /* synthetic */ vxn this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxn(vxn vxn, Function1<? super Bitmap, Unit> function1, Continuation<? super xxn> continuation) {
        super(2, continuation);
        this.this$0 = vxn;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xxn(this.this$0, this.$block, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        boolean z;
        r52 r52;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int dimensionPixelSize = this.this$0.d.getResources().getDimensionPixelSize(R$dimen.picture3d_editor_personalise_bg_color_item_image_length);
            vxn vxn = this.this$0;
            if (vxn.w) {
                Function1<Bitmap, Unit> function1 = this.$block;
                Object value = vxn.D.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Bitmap D = w52.D(dimensionPixelSize, dimensionPixelSize, (Bitmap) value);
                Intrinsics.checkNotNullExpressionValue(D, "scaleBitmap(...)");
                mr7.a(50, D);
                function1.invoke(D);
                return Unit.INSTANCE;
            }
            xpa xpa = vxn.c;
            if (xpa == null || (r52 = (r52) han.b(xpa, "PreviewVM/PreviewScreenNail")) == null) {
                bitmap = null;
            } else {
                bitmap = r52.r;
            }
            if (bitmap == null || bitmap.isRecycled()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                this.$block.invoke(null);
            } else {
                Function1<Bitmap, Unit> function12 = this.$block;
                Bitmap D2 = w52.D(dimensionPixelSize, dimensionPixelSize, bitmap);
                Intrinsics.checkNotNullExpressionValue(D2, "scaleBitmap(...)");
                mr7.a(50, D2);
                function12.invoke(D2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xxn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
