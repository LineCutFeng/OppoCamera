package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: WatermarkMasterTypeAdapter.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter$handleLayoutComplete$1", f = "WatermarkMasterTypeAdapter.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWatermarkMasterTypeAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterTypeAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/WatermarkMasterTypeAdapter$handleLayoutComplete$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,630:1\n1#2:631\n*E\n"})
/* loaded from: classes10.dex */
public final class gun extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $imageFilePath;
    final /* synthetic */ Function1<Drawable, Unit> $onDrawableReady;
    final /* synthetic */ int $width;
    int label;
    final /* synthetic */ WatermarkMasterTypeAdapter this$0;

    /* compiled from: WatermarkMasterTypeAdapter.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.WatermarkMasterTypeAdapter$handleLayoutComplete$1$1", f = "WatermarkMasterTypeAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BitmapDrawable $drawable;
        final /* synthetic */ Function1<Drawable, Unit> $onDrawableReady;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.drawable.Drawable, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BitmapDrawable bitmapDrawable, Function1<? super Drawable, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$drawable = bitmapDrawable;
            this.$onDrawableReady = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$drawable, this.$onDrawableReady, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                BitmapDrawable bitmapDrawable = this.$drawable;
                if (bitmapDrawable != null) {
                    this.$onDrawableReady.invoke(bitmapDrawable);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super android.graphics.drawable.Drawable, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gun(WatermarkMasterTypeAdapter watermarkMasterTypeAdapter, int i, String str, Function1<? super Drawable, Unit> function1, Continuation<? super gun> continuation) {
        super(2, continuation);
        this.this$0 = watermarkMasterTypeAdapter;
        this.$width = i;
        this.$imageFilePath = str;
        this.$onDrawableReady = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gun(this.this$0, this.$width, this.$imageFilePath, this.$onDrawableReady, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WatermarkMasterTypeAdapter watermarkMasterTypeAdapter = this.this$0;
            int i2 = this.$width;
            String str = this.$imageFilePath;
            Context context = watermarkMasterTypeAdapter.o;
            float dimension = context.getResources().getDimension(R$dimen.picture3d_editor_watermark_master_drawable_radius);
            float dimension2 = context.getResources().getDimension(R$dimen.picture3d_editor_watermark_master_drawable_height);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "imageFilePath");
            Intrinsics.checkNotNullParameter(str, "imageFilePath");
            Bitmap d = rzi.d(str);
            if (d == null) {
                bitmap = null;
            } else {
                float f = context.getResources().getDisplayMetrics().density;
                int i3 = (int) ((dimension2 * f) + 0.5f);
                int i4 = (int) ((((float) i2) * f) + 0.5f);
                Intrinsics.checkNotNullParameter(d, "bitmap");
                int width = d.getWidth();
                int height = d.getHeight();
                float f2 = (float) i4;
                float f3 = (float) i3;
                float max = Math.max(f2 / ((float) width), f3 / ((float) height));
                Matrix matrix = new Matrix();
                matrix.postScale(max, max);
                Bitmap createBitmap = Bitmap.createBitmap(d, 0, 0, width, height, matrix, true);
                Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                kg8.x("RestrictButtonConfigUtils", 3, new pzi(i4, i3));
                bitmap = Bitmap.createBitmap(i4, i3, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmap);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                RectF rectF = new RectF(0.0f, 0.0f, f2, f3);
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
                float f4 = (float) ((int) ((dimension * f) + 0.5f));
                canvas.drawRoundRect(rectF, f4, f4, paint);
            }
            if (bitmap != null) {
                Context context2 = this.this$0.o;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                bitmapDrawable = new BitmapDrawable(context2.getResources(), bitmap);
            } else {
                bitmapDrawable = null;
            }
            MainCoroutineDispatcher main = Dispatchers.getMain();
            a aVar = new a(bitmapDrawable, this.$onDrawableReady, null);
            this.label = 1;
            if (BuildersKt.withContext(main, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((gun) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
