package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ConcurrentBitmapUtil.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.util.graphic.ConcurrentBitmapUtil$createTileDrawingJob$1", f = "ConcurrentBitmapUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nConcurrentBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/gallery/foundation/util/graphic/ConcurrentBitmapUtil$createTileDrawingJob$1\n+ 2 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,403:1\n17#2,6:404\n*S KotlinDebug\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/gallery/foundation/util/graphic/ConcurrentBitmapUtil$createTileDrawingJob$1\n*L\n395#1:404,6\n*E\n"})
/* loaded from: classes9.dex */
public final class rp4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $col;
    final /* synthetic */ Paint $paint;
    final /* synthetic */ int $row;
    final /* synthetic */ Bitmap $source;
    final /* synthetic */ Canvas $this_createTileDrawingJob;
    final /* synthetic */ RectF $tileDstRect;
    final /* synthetic */ Rect $tileSrcRect;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rp4(int i, int i2, Canvas canvas, Bitmap bitmap, Rect rect, RectF rectF, Paint paint, Continuation<? super rp4> continuation) {
        super(2, continuation);
        this.$row = i;
        this.$col = i2;
        this.$this_createTileDrawingJob = canvas;
        this.$source = bitmap;
        this.$tileSrcRect = rect;
        this.$tileDstRect = rectF;
        this.$paint = paint;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new rp4(this.$row, this.$col, this.$this_createTileDrawingJob, this.$source, this.$tileSrcRect, this.$tileDstRect, this.$paint, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Canvas canvas = this.$this_createTileDrawingJob;
            Bitmap bitmap = this.$source;
            Rect rect = this.$tileSrcRect;
            RectF rectF = this.$tileDstRect;
            Paint paint = this.$paint;
            long currentTimeMillis = System.currentTimeMillis();
            canvas.drawBitmap(bitmap, rect, rectF, paint);
            StringBuilder sb = new StringBuilder("[createTileDrawingJob] tile[");
            sb.append(this.$row);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.$col);
            sb.append("] cost: ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            zr2.e(sb, "ms", "ConcurrentBitmapUtil", null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((rp4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
