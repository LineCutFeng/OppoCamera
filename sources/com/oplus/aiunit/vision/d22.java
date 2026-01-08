package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.cardview.COUICardView;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BestTakeChoosePopView.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView$setBlurBackground$1$1$1", f = "BestTakeChoosePopView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class d22 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bmp;
    final /* synthetic */ LinearLayout.LayoutParams $choosePopupLayout;
    final /* synthetic */ COUICardView $cv;
    final /* synthetic */ int $popViewHeight;
    final /* synthetic */ Function0<Unit> $readyToShow;
    final /* synthetic */ int $shadowMargin;
    int label;
    final /* synthetic */ BestTakeChoosePopView this$0;

    /* compiled from: BestTakeChoosePopView.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ COUICardView $cv;
        final /* synthetic */ Function0<Unit> $readyToShow;
        final /* synthetic */ int $shadowMargin;
        final /* synthetic */ BestTakeChoosePopView this$0;

        /* compiled from: BestTakeChoosePopView.kt */
        /* renamed from: com.oplus.aiunit.vision.d22$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0145a extends Lambda implements Function0<String> {
            public static final C0145a INSTANCE = new C0145a();

            public C0145a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "cropBitmapFromView: bitmap is null";
            }
        }

        /* compiled from: BestTakeChoosePopView.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView$setBlurBackground$1$1$1$1$2", f = "BestTakeChoosePopView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ COUICardView $cv;
            final /* synthetic */ BitmapDrawable $drawable;
            final /* synthetic */ Function0<Unit> $readyToShow;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(COUICardView cOUICardView, BitmapDrawable bitmapDrawable, Function0<Unit> function0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$cv = cOUICardView;
                this.$drawable = bitmapDrawable;
                this.$readyToShow = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$cv, this.$drawable, this.$readyToShow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$cv.setBackground(this.$drawable);
                    this.$readyToShow.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BestTakeChoosePopView bestTakeChoosePopView, int i, COUICardView cOUICardView, Function0<Unit> function0) {
            super(1);
            this.this$0 = bestTakeChoosePopView;
            this.$shadowMargin = i;
            this.$cv = cOUICardView;
            this.$readyToShow = function0;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            if (bitmap == null) {
                kg8.H("BestTakeChoosePopView", 3, C0145a.INSTANCE);
                return;
            }
            mr7.a(50, bitmap);
            Context context = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(context, "context");
            Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setFilterBitmap(true);
            paint.setDither(true);
            RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
            canvas.drawRoundRect(rectF, 1000.0f, 1000.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            Paint paint2 = new Paint();
            paint2.setAntiAlias(true);
            paint2.setColor(ContextCompat.getColor(context, R$color.photo_editor_ai_best_take_choose_view_overlay_color));
            paint2.setAlpha(EventType.SCENE_MODE_CAMERA);
            paint2.setStyle(Paint.Style.FILL);
            canvas.drawRoundRect(rectF, 1000.0f, 1000.0f, paint2);
            int i = this.this$0.getFirstShadowOffsetY();
            int i2 = this.this$0.getSecondShadowOffsetY();
            BestTakeChoosePopView bestTakeChoosePopView = this.this$0;
            if (bestTakeChoosePopView.h) {
                i = (int) (((double) bestTakeChoosePopView.getFirstShadowOffsetY()) * 0.8d);
                i2 = (int) (((double) this.this$0.getSecondShadowOffsetY()) * 0.8d);
            }
            Context context2 = this.this$0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int i3 = this.$shadowMargin;
            Intrinsics.checkNotNullParameter(createBitmap, "sourceBitmap");
            Intrinsics.checkNotNullParameter(context2, "context");
            int i4 = i3 * 2;
            Bitmap createBitmap2 = Bitmap.createBitmap(createBitmap.getWidth() + i4, createBitmap.getHeight() + i4, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
            Canvas canvas2 = new Canvas(createBitmap2);
            Paint paint3 = new Paint();
            paint3.setAntiAlias(true);
            paint3.setFilterBitmap(true);
            paint3.setDither(true);
            Paint paint4 = new Paint(paint3);
            int i5 = R$color.photo_editor_ai_best_take_choose_view_shadow_color;
            paint4.setColor(ContextCompat.getColor(context2, i5));
            paint4.setMaskFilter(new BlurMaskFilter(25.0f, BlurMaskFilter.Blur.NORMAL));
            Paint paint5 = new Paint(paint3);
            paint5.setColor(ContextCompat.getColor(context2, i5));
            paint5.setMaskFilter(new BlurMaskFilter(25.0f, BlurMaskFilter.Blur.NORMAL));
            float f = (float) i3;
            RectF rectF2 = new RectF(f, f, (float) (createBitmap.getWidth() + i3), (float) (createBitmap.getHeight() + i3));
            float f2 = (float) i2;
            canvas2.drawRoundRect(new RectF(rectF2.left, rectF2.top + f2, rectF2.right, rectF2.bottom + f2), 1000.0f, 1000.0f, paint5);
            float f3 = (float) i;
            canvas2.drawRoundRect(new RectF(rectF2.left, rectF2.top + f3, rectF2.right, rectF2.bottom + f3), 1000.0f, 1000.0f, paint4);
            canvas2.drawBitmap(createBitmap, f, f, (Paint) null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new b(this.$cv, new BitmapDrawable(this.this$0.getContext().getResources(), createBitmap2), this.$readyToShow, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d22(Bitmap bitmap, LinearLayout.LayoutParams layoutParams, BestTakeChoosePopView bestTakeChoosePopView, int i, int i2, COUICardView cOUICardView, Function0<Unit> function0, Continuation<? super d22> continuation) {
        super(2, continuation);
        this.$bmp = bitmap;
        this.$choosePopupLayout = layoutParams;
        this.this$0 = bestTakeChoosePopView;
        this.$popViewHeight = i;
        this.$shadowMargin = i2;
        this.$cv = cOUICardView;
        this.$readyToShow = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d22(this.$bmp, this.$choosePopupLayout, this.this$0, this.$popViewHeight, this.$shadowMargin, this.$cv, this.$readyToShow, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Bitmap bitmap = this.$bmp;
            LinearLayout.LayoutParams layoutParams = this.$choosePopupLayout;
            int i = layoutParams.topMargin;
            int marginStart = layoutParams.getMarginStart();
            BestTakeChoosePopView bestTakeChoosePopView = this.this$0;
            int i2 = bestTakeChoosePopView.x;
            int i3 = this.$popViewHeight;
            int i4 = this.$shadowMargin;
            a aVar = new a(bestTakeChoosePopView, i4, this.$cv, this.$readyToShow);
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(aVar, "onScreenshotReady");
            int i5 = marginStart + i4;
            int i6 = i + i4;
            Bitmap bitmap2 = null;
            if (i5 < 0 || i6 < 0 || i2 <= 0 || i3 <= 0) {
                aVar.invoke((a) null);
            } else {
                kg8.c("AIBestTakeUtils", 3, new p6(i5, i6, i2, i4, i3, bitmap));
                try {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.m99constructorimpl(Bitmap.createBitmap(bitmap, i5, i6, RangesKt.coerceAtMost(i2, bitmap.getWidth() - i5), RangesKt.coerceAtMost(i3, bitmap.getHeight() - i6)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r14 = Result.m102exceptionOrNullimpl(obj2);
                if (r14 == null) {
                    bitmap2 = obj2;
                } else {
                    kg8.H("AIBestTakeUtils", 3, new q6(r14));
                }
                aVar.invoke((a) bitmap2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d22) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
