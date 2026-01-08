package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.aiunit.vision.cj0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: TransformEngine.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformEngine$drawBitmapInTiles$job$1", f = "TransformEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTransformEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformEngine.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine$drawBitmapInTiles$job$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,276:1\n17#2,6:277\n*S KotlinDebug\n*F\n+ 1 TransformEngine.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine$drawBitmapInTiles$job$1\n*L\n217#1:277,6\n*E\n"})
/* loaded from: classes4.dex */
public final class TransformEngine$drawBitmapInTiles$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ RectF $dstRect;
    final /* synthetic */ Paint $paint;
    final /* synthetic */ Rect $srcRect;
    final /* synthetic */ Canvas $this_drawBitmapInTiles;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformEngine$drawBitmapInTiles$job$1(Canvas canvas, Bitmap bitmap, Rect rect, RectF rectF, Paint paint, Continuation<? super TransformEngine$drawBitmapInTiles$job$1> continuation) {
        super(2, continuation);
        this.$this_drawBitmapInTiles = canvas;
        this.$bitmap = bitmap;
        this.$srcRect = rect;
        this.$dstRect = rectF;
        this.$paint = paint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransformEngine$drawBitmapInTiles$job$1(this.$this_drawBitmapInTiles, this.$bitmap, this.$srcRect, this.$dstRect, this.$paint, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Canvas canvas = this.$this_drawBitmapInTiles;
            Bitmap bitmap = this.$bitmap;
            Rect rect = this.$srcRect;
            RectF rectF = this.$dstRect;
            Paint paint = this.$paint;
            long currentTimeMillis = System.currentTimeMillis();
            canvas.drawBitmap(bitmap, rect, rectF, paint);
            cj0.c("TransformEngine", "drawBitmapInTiles cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransformEngine$drawBitmapInTiles$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
