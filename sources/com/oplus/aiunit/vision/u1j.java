package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.widget.AppCompatImageView;
import com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: RestrictWatermarkGuideDialogBuilder.kt */
@DebugMetadata(c = "com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder$createView$1$2$1$1", f = "RestrictWatermarkGuideDialogBuilder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class u1j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $imagePath;
    int label;
    final /* synthetic */ RestrictWatermarkGuideDialogBuilder this$0;

    /* compiled from: RestrictWatermarkGuideDialogBuilder.kt */
    @DebugMetadata(c = "com.oplus.gallery.basebiz.helper.function.restrict.RestrictWatermarkGuideDialogBuilder$createView$1$2$1$1$1", f = "RestrictWatermarkGuideDialogBuilder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        int label;
        final /* synthetic */ RestrictWatermarkGuideDialogBuilder this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(RestrictWatermarkGuideDialogBuilder restrictWatermarkGuideDialogBuilder, Bitmap bitmap, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = restrictWatermarkGuideDialogBuilder;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AppCompatImageView appCompatImageView = this.this$0.d;
                if (appCompatImageView != null) {
                    appCompatImageView.setImageBitmap(this.$bitmap);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u1j(String str, RestrictWatermarkGuideDialogBuilder restrictWatermarkGuideDialogBuilder, Continuation<? super u1j> continuation) {
        super(2, continuation);
        this.$imagePath = str;
        this.this$0 = restrictWatermarkGuideDialogBuilder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new u1j(this.$imagePath, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap decodeFile = BitmapFactory.decodeFile(this.$imagePath);
            Intrinsics.checkNotNullExpressionValue(decodeFile, "decodeFile(...)");
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new a(this.this$0, decodeFile, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((u1j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
