package com.oplus.tbluniformeditor.plugins.transformcpu.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.oplus.aiunit.vision.cj0;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.wrapper.os.SystemProperties;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: TransformEngine.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0006\u0010\u001c\u001a\u00020\u0019J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J%\u0010 \u001a\u00020\u0019*\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u000fH@ø\u0001\u0000¢\u0006\u0002\u0010\"R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine;", "", "()V", "limitedDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getLimitedDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "limitedDispatcher$delegate", "Lkotlin/Lazy;", "transformScope", "Lkotlinx/coroutines/CoroutineScope;", "getTransformScope", "()Lkotlinx/coroutines/CoroutineScope;", "transformScope$delegate", "createOptimizedPaint", "Landroid/graphics/Paint;", "doTransform", "", "source", "Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformSource;", "outputBitmap", "Landroid/graphics/Bitmap;", "getTileSize", "", "performTransform", "", "canvas", "Landroid/graphics/Canvas;", "release", "shouldUseTileDrawing", "bitmap", "validateTransformSource", "drawBitmapInTiles", MasterWatermarkJsonReader.ElementChild.PAINT, "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Landroid/graphics/Paint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTransformEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformEngine.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n175#2,8:277\n1855#3,2:285\n*S KotlinDebug\n*F\n+ 1 TransformEngine.kt\ncom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine\n*L\n109#1:277,8\n226#1:285,2\n*E\n"})
/* loaded from: classes4.dex */
public final class TransformEngine {
    public static final Companion Companion = new Companion(null);
    private static final String DEBUG_TRANSFORM_TILE_SIZE = "debug.transform.tile_size";
    private static final int MATRIX_3X3_SIZE = 9;
    private static final String TAG = "TransformEngine";
    private static final int TILE_OVERLAP = 1;
    private static final int TILE_SIZE = 4096;
    private final Lazy limitedDispatcher$delegate = LazyKt.lazy(TransformEngine$limitedDispatcher$2.INSTANCE);
    private final Lazy transformScope$delegate = LazyKt.lazy(new Function0<CoroutineScope>(this) { // from class: com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformEngine$transformScope$2
        final /* synthetic */ TransformEngine this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final CoroutineScope invoke() {
            cj0.c("TransformEngine", "[TransformEngine] transformScope created");
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(TransformEngine.access$getLimitedDispatcher(this.this$0)));
        }
    });

    /* compiled from: TransformEngine.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/transformcpu/engine/TransformEngine$Companion;", "", "()V", "DEBUG_TRANSFORM_TILE_SIZE", "", "MATRIX_3X3_SIZE", "", "TAG", "TILE_OVERLAP", "TILE_SIZE", "libtransformcpuplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Paint createOptimizedPaint() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(false);
        return paint;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object drawBitmapInTiles(android.graphics.Canvas r23, android.graphics.Bitmap r24, android.graphics.Paint r25, kotlin.coroutines.Continuation<? super kotlin.Unit> r26) {
        /*
        // Method dump skipped, instructions count: 245
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.transformcpu.engine.TransformEngine.drawBitmapInTiles(android.graphics.Canvas, android.graphics.Bitmap, android.graphics.Paint, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final CoroutineDispatcher getLimitedDispatcher() {
        return (CoroutineDispatcher) this.limitedDispatcher$delegate.getValue();
    }

    private final int getTileSize() {
        if (cj0.i() >= 40) {
            return SystemProperties.getInt(DEBUG_TRANSFORM_TILE_SIZE, 4096);
        }
        return 4096;
    }

    private final CoroutineScope getTransformScope() {
        return (CoroutineScope) this.transformScope$delegate.getValue();
    }

    /* JADX INFO: finally extract failed */
    private final void performTransform(Canvas canvas, TransformSource transformSource) {
        cj0.c(TAG, "[performTransform] size:" + transformSource.getImage().getWidth() + Typography.times + transformSource.getImage().getHeight() + "->" + canvas.getWidth() + Typography.times + canvas.getHeight());
        long currentTimeMillis = System.currentTimeMillis();
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        int save = canvas.save();
        canvas.clipRect(0, 0, width, height);
        try {
            RectF rectF = new RectF(transformSource.getClipRect());
            float width2 = ((float) canvas.getWidth()) / rectF.width();
            canvas.scale(width2, width2);
            canvas.translate(-rectF.left, -rectF.top);
            Matrix matrix = new Matrix();
            matrix.setValues((float[]) transformSource.getTransform().clone());
            canvas.concat(matrix);
            boolean shouldUseTileDrawing = shouldUseTileDrawing(transformSource.getImage(), canvas);
            Paint createOptimizedPaint = createOptimizedPaint();
            if (shouldUseTileDrawing) {
                Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new TransformEngine$performTransform$1$1(this, canvas, transformSource, createOptimizedPaint, null), 1, null);
            } else {
                canvas.drawBitmap(transformSource.getImage(), 0.0f, 0.0f, createOptimizedPaint);
            }
            canvas.restoreToCount(save);
            cj0.c(TAG, "[performTransform] cost: " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
        } catch (Throwable th) {
            canvas.restoreToCount(save);
            throw th;
        }
    }

    private final boolean shouldUseTileDrawing(Bitmap bitmap, Canvas canvas) {
        long width = ((long) bitmap.getWidth()) * ((long) bitmap.getHeight());
        long width2 = ((long) canvas.getWidth()) * ((long) canvas.getHeight());
        int tileSize = getTileSize();
        long j = (long) (tileSize * tileSize);
        if (width > j || width2 > j) {
            return true;
        }
        return false;
    }

    private final boolean validateTransformSource(TransformSource transformSource) {
        if (transformSource.getImage().isRecycled()) {
            cj0.f(TAG, "[validateTransformSource] input bitmap is recycled", null);
            return false;
        } else if (transformSource.getImage().getWidth() <= 0 || transformSource.getImage().getHeight() <= 0) {
            cj0.f(TAG, "[validateTransformSource] invalid input size: " + transformSource.getImage().getWidth() + 'x' + transformSource.getImage().getHeight(), null);
            return false;
        } else if (transformSource.getTransform().length < 9) {
            cj0.f(TAG, "[validateTransformSource] expected 3x3 matrix, got size: " + transformSource.getTransform().length, null);
            return false;
        } else if (transformSource.getClipRect().isEmpty()) {
            cj0.f(TAG, "[validateTransformSource] clip rect is empty", null);
            return false;
        } else if (!transformSource.getImageRect().isEmpty()) {
            return true;
        } else {
            cj0.f(TAG, "[validateTransformSource] image rect is empty", null);
            return false;
        }
    }

    public final boolean doTransform(TransformSource transformSource, Bitmap bitmap) {
        Object obj;
        Intrinsics.checkNotNullParameter(transformSource, "source");
        Intrinsics.checkNotNullParameter(bitmap, "outputBitmap");
        if (!validateTransformSource(transformSource)) {
            cj0.f(TAG, "[doTransform] invalid transform source", null);
            return false;
        } else if (bitmap.isRecycled()) {
            cj0.f(TAG, "[doTransform] output bitmap is recycled", null);
            return false;
        } else if (!bitmap.isMutable()) {
            cj0.f(TAG, "[doTransform] output bitmap is not mutable", null);
            return false;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                performTransform(new Canvas(bitmap), transformSource);
                obj = Result.m99constructorimpl(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                cj0.f(TAG, "[doTransform] perform transform failed", r5);
                obj = Boolean.FALSE;
            }
            return ((Boolean) obj).booleanValue();
        }
    }

    public final void release() {
        CoroutineScopeKt.cancel$default(getTransformScope(), null, 1, null);
    }
}
