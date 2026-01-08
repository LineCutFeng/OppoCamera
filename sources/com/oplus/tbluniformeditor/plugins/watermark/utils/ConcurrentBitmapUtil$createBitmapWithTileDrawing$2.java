package com.oplus.tbluniformeditor.plugins.watermark.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.android.providers.downloads.Downloads;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ConcurrentBitmapUtil.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$createBitmapWithTileDrawing$2", f = "ConcurrentBitmapUtil.kt", i = {}, l = {Downloads.Impl.STATUS_WAITING_TO_RETRY}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ConcurrentBitmapUtil$createBitmapWithTileDrawing$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $bitmapScope;
    final /* synthetic */ Canvas $canvas;
    final /* synthetic */ boolean $filter;
    final /* synthetic */ Paint $paint;
    final /* synthetic */ Bitmap $source;
    final /* synthetic */ Rect $srcRect;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ConcurrentBitmapUtil$createBitmapWithTileDrawing$2(Canvas canvas, Bitmap bitmap, Rect rect, Paint paint, boolean z, CoroutineScope coroutineScope, Continuation<? super ConcurrentBitmapUtil$createBitmapWithTileDrawing$2> continuation) {
        super(2, continuation);
        this.$canvas = canvas;
        this.$source = bitmap;
        this.$srcRect = rect;
        this.$paint = paint;
        this.$filter = z;
        this.$bitmapScope = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConcurrentBitmapUtil$createBitmapWithTileDrawing$2(this.$canvas, this.$source, this.$srcRect, this.$paint, this.$filter, this.$bitmapScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Canvas canvas = this.$canvas;
            Bitmap bitmap = this.$source;
            Rect rect = this.$srcRect;
            Paint paint = this.$paint;
            if (paint == null) {
                paint = ConcurrentBitmapUtil.createDefaultPaint(this.$filter);
            }
            CoroutineScope coroutineScope = this.$bitmapScope;
            this.label = 1;
            if (ConcurrentBitmapUtil.drawBitmapInTiles(canvas, bitmap, rect, paint, coroutineScope, this) == coroutine_suspended) {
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
        return ((ConcurrentBitmapUtil$createBitmapWithTileDrawing$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
