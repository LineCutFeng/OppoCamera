package com.oplus.tbluniformeditor.plugins.watermark.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.cj0;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: ConcurrentBitmapUtil.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0003J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0003J:\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0003JN\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\rH\u0007JB\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\rH\u0003J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\rH\u0003JP\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u001f0!2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0003J\u0010\u0010%\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0011H\u0003J \u0010&\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0003J0\u0010'\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0003J<\u0010)\u001a\u00020**\u00020+2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u000202H\u0003J5\u00103\u001a\u00020(*\u00020+2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u001f2\u0006\u00101\u001a\u000202H@ø\u0001\u0000¢\u0006\u0002\u00104R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u00065"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/watermark/utils/ConcurrentBitmapUtil;", "", "()V", "TAG", "", "TILE_DRAWING_THRESHOLD", "", "TILE_OVERLAP", "TILE_SIZE", "adjustConfigForTransform", "Landroid/graphics/Bitmap$Config;", "config", "transformed", "", "colorSpace", "Landroid/graphics/ColorSpace;", "applyBitmapProperties", "Landroid/graphics/Bitmap;", TypedValues.AttributesType.S_TARGET, "source", "canReturnSourceDirectly", "x", "y", "width", "height", "m", "Landroid/graphics/Matrix;", "createBitmap", "filter", "createBitmapWithTileDrawing", "createDefaultPaint", "Landroid/graphics/Paint;", "createTargetBitmapAndPaint", "Lkotlin/Pair;", "dstRect", "Landroid/graphics/RectF;", "deviceRect", "determineBitmapConfig", "shouldUseTileDrawing", "validateBitmapParams", "", "createTileDrawingJob", "Lkotlinx/coroutines/Job;", "Landroid/graphics/Canvas;", "srcRect", "Landroid/graphics/Rect;", MasterWatermarkJsonReader.ElementChild.PAINT, "row", "col", "scope", "Lkotlinx/coroutines/CoroutineScope;", "drawBitmapInTiles", "(Landroid/graphics/Canvas;Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Paint;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libwatermarkplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConcurrentBitmapUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/tbluniformeditor/plugins/watermark/utils/ConcurrentBitmapUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,395:1\n1#2:396\n1855#3,2:397\n*S KotlinDebug\n*F\n+ 1 ConcurrentBitmapUtil.kt\ncom/oplus/tbluniformeditor/plugins/watermark/utils/ConcurrentBitmapUtil\n*L\n346#1:397,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ConcurrentBitmapUtil {
    public static final ConcurrentBitmapUtil INSTANCE = new ConcurrentBitmapUtil();
    private static final String TAG = "ConcurrentBitmapUtil";
    private static final int TILE_DRAWING_THRESHOLD = 36000000;
    private static final int TILE_OVERLAP = 1;
    private static final int TILE_SIZE = 4096;

    /* compiled from: ConcurrentBitmapUtil.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.Config.RGBA_F16.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.Config.ARGB_4444.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ConcurrentBitmapUtil() {
    }

    @JvmStatic
    private static final Bitmap.Config adjustConfigForTransform(Bitmap.Config config, boolean z, ColorSpace colorSpace) {
        if (!z) {
            return config;
        }
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGBA_F16) {
            return config;
        }
        return Bitmap.Config.ARGB_8888;
    }

    @JvmStatic
    private static final Bitmap applyBitmapProperties(Bitmap bitmap, Bitmap bitmap2) {
        bitmap.setDensity(bitmap2.getDensity());
        bitmap.setHasAlpha(bitmap2.hasAlpha());
        bitmap.setPremultiplied(bitmap2.isPremultiplied());
        return bitmap;
    }

    @JvmStatic
    private static final boolean canReturnSourceDirectly(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix) {
        if (!bitmap.isMutable() && i == 0 && i2 == 0 && i3 == bitmap.getWidth() && i4 == bitmap.getHeight() && (matrix == null || matrix.isIdentity())) {
            return true;
        }
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, 0, 0, 0, 0, null, false, 126, null);
    }

    public static /* synthetic */ Bitmap createBitmap$default(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 0;
        }
        if ((i5 & 4) != 0) {
            i2 = 0;
        }
        if ((i5 & 8) != 0) {
            i3 = bitmap.getWidth();
        }
        if ((i5 & 16) != 0) {
            i4 = bitmap.getHeight();
        }
        if ((i5 & 32) != 0) {
            matrix = null;
        }
        if ((i5 & 64) != 0) {
            z = true;
        }
        return createBitmap(bitmap, i, i2, i3, i4, matrix, z);
    }

    /* JADX INFO: finally extract failed */
    @JvmStatic
    private static final Bitmap createBitmapWithTileDrawing(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        cj0.c(TAG, "[createBitmapWithTileDrawing] start, size: " + bitmap.getWidth() + Typography.times + bitmap.getHeight());
        Rect rect = new Rect(i, i2, i + i3, i2 + i4);
        RectF rectF = new RectF(0.0f, 0.0f, (float) i3, (float) i4);
        RectF rectF2 = new RectF();
        Pair<Bitmap, Paint> createTargetBitmapAndPaint = createTargetBitmapAndPaint(bitmap, i3, i4, matrix, z, rectF, rectF2);
        Bitmap component1 = createTargetBitmapAndPaint.component1();
        Paint component2 = createTargetBitmapAndPaint.component2();
        int coerceAtLeast = RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors() - 2, 1);
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault().limitedParallelism(coerceAtLeast)));
        cj0.c(TAG, "[createBitmapWithTileDrawing] parallelism: " + coerceAtLeast);
        try {
            Canvas canvas = new Canvas(component1);
            canvas.translate(-rectF2.left, -rectF2.top);
            if (matrix != null) {
                canvas.concat(matrix);
            }
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new ConcurrentBitmapUtil$createBitmapWithTileDrawing$2(canvas, bitmap, rect, component2, z, CoroutineScope, null), 1, null);
            canvas.setBitmap(null);
            CoroutineScopeKt.cancel$default(CoroutineScope, null, 1, null);
            cj0.c(TAG, "[createBitmapWithTileDrawing] completed, " + bitmap.getWidth() + Typography.times + bitmap.getHeight() + " -> " + component1.getWidth() + Typography.times + component1.getHeight() + ", cost: " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            return component1;
        } catch (Throwable th) {
            CoroutineScopeKt.cancel$default(CoroutineScope, null, 1, null);
            throw th;
        }
    }

    /* access modifiers changed from: private */
    @JvmStatic
    public static final Paint createDefaultPaint(boolean z) {
        Paint paint = new Paint();
        paint.setFilterBitmap(z);
        paint.setAntiAlias(true);
        return paint;
    }

    @JvmStatic
    private static final Pair<Bitmap, Paint> createTargetBitmapAndPaint(Bitmap bitmap, int i, int i2, Matrix matrix, boolean z, RectF rectF, RectF rectF2) {
        Bitmap.Config determineBitmapConfig = determineBitmapConfig(bitmap);
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace == null) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        }
        Intrinsics.checkNotNullExpressionValue(colorSpace, "source.colorSpace ?: Col…et(ColorSpace.Named.SRGB)");
        if (matrix == null || matrix.isIdentity()) {
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, determineBitmapConfig, bitmap.hasAlpha(), colorSpace);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(width, heig…e.hasAlpha(), colorSpace)");
            return TuplesKt.to(applyBitmapProperties(createBitmap, bitmap), null);
        }
        boolean z2 = true;
        boolean z3 = !matrix.rectStaysRect();
        matrix.mapRect(rectF2, rectF);
        int roundToInt = MathKt.roundToInt(rectF2.width());
        int roundToInt2 = MathKt.roundToInt(rectF2.height());
        Bitmap.Config adjustConfigForTransform = adjustConfigForTransform(determineBitmapConfig, z3, colorSpace);
        if (adjustConfigForTransform != determineBitmapConfig && z3) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            Intrinsics.checkNotNullExpressionValue(colorSpace, "get(ColorSpace.Named.SRGB)");
        }
        if (!z3 && !bitmap.hasAlpha()) {
            z2 = false;
        }
        Bitmap createBitmap2 = Bitmap.createBitmap(roundToInt, roundToInt2, adjustConfigForTransform, z2, colorSpace);
        Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(\n          …     colorSpace\n        )");
        Paint paint = new Paint();
        paint.setFilterBitmap(z);
        paint.setAntiAlias(z3);
        return TuplesKt.to(applyBitmapProperties(createBitmap2, bitmap), paint);
    }

    @JvmStatic
    private static final Job createTileDrawingJob(Canvas canvas, Bitmap bitmap, Rect rect, Paint paint, int i, int i2, CoroutineScope coroutineScope) {
        int i3 = i2 * 4096;
        int i4 = i * 4096;
        int min = Math.min(i3 + 4096 + 1, rect.width());
        int min2 = Math.min(i4 + 4096 + 1, rect.height());
        int i5 = rect.left;
        int i6 = rect.top;
        return BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new ConcurrentBitmapUtil$createTileDrawingJob$1(i, i2, canvas, bitmap, new Rect(i5 + i3, i6 + i4, i5 + min, i6 + min2), new RectF((float) i3, (float) i4, (float) min, (float) min2), paint, null), 3, null);
    }

    @JvmStatic
    private static final Bitmap.Config determineBitmapConfig(Bitmap bitmap) {
        int i = WhenMappings.$EnumSwitchMapping$0[bitmap.getConfig().ordinal()];
        if (i == 1) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 2) {
            return Bitmap.Config.ALPHA_8;
        }
        if (i == 3) {
            return Bitmap.Config.RGBA_F16;
        }
        if (i == 4 || i == 5) {
            return Bitmap.Config.ARGB_8888;
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a6  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object drawBitmapInTiles(android.graphics.Canvas r17, android.graphics.Bitmap r18, android.graphics.Rect r19, android.graphics.Paint r20, kotlinx.coroutines.CoroutineScope r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r0 = r22
            boolean r1 = r0 instanceof com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$drawBitmapInTiles$1
            if (r1 == 0) goto L_0x0015
            r1 = r0
            com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$drawBitmapInTiles$1 r1 = (com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$drawBitmapInTiles$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001a
        L_0x0015:
            com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$drawBitmapInTiles$1 r1 = new com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil$drawBitmapInTiles$1
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            java.lang.String r4 = "ConcurrentBitmapUtil"
            r5 = 1
            if (r3 == 0) goto L_0x003a
            if (r3 != r5) goto L_0x0032
            java.lang.Object r3 = r1.L$0
            java.util.Iterator r3 = (java.util.Iterator) r3
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x00a0
        L_0x0032:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003a:
            kotlin.ResultKt.throwOnFailure(r0)
            java.lang.String r0 = "[drawBitmapInTiles] start, tileSize: 4096"
            com.oplus.aiunit.vision.cj0.c(r4, r0)
            int r0 = r19.width()
            int r3 = r19.height()
            float r3 = (float) r3
            r6 = 4096(0x1000, float:5.74E-42)
            float r6 = (float) r6
            float r3 = r3 / r6
            double r7 = (double) r3
            double r7 = java.lang.Math.ceil(r7)
            float r3 = (float) r7
            int r3 = (int) r3
            float r0 = (float) r0
            float r0 = r0 / r6
            double r6 = (double) r0
            double r6 = java.lang.Math.ceil(r6)
            float r0 = (float) r6
            int r0 = (int) r0
            java.lang.String r6 = "[drawBitmapInTiles] rows: "
            java.lang.String r7 = ", cols: "
            java.lang.String r8 = ", total: "
            java.lang.StringBuilder r6 = com.oplus.aiunit.vision.bl2.a(r6, r3, r7, r0, r8)
            int r7 = r3 * r0
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.cj0.c(r4, r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 0
            r15 = r7
        L_0x007c:
            if (r15 >= r3) goto L_0x009c
            r14 = r7
        L_0x007f:
            if (r14 >= r0) goto L_0x0099
            r8 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            r12 = r15
            r13 = r14
            r16 = r14
            r14 = r21
            kotlinx.coroutines.Job r8 = createTileDrawingJob(r8, r9, r10, r11, r12, r13, r14)
            r6.add(r8)
            int r14 = r16 + 1
            goto L_0x007f
        L_0x0099:
            int r15 = r15 + 1
            goto L_0x007c
        L_0x009c:
            java.util.Iterator r3 = r6.iterator()
        L_0x00a0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x00b7
            java.lang.Object r0 = r3.next()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r1.L$0 = r3
            r1.label = r5
            java.lang.Object r0 = r0.join(r1)
            if (r0 != r2) goto L_0x00a0
            return r2
        L_0x00b7:
            java.lang.String r0 = "[drawBitmapInTiles] all tiles completed"
            com.oplus.aiunit.vision.cj0.c(r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.watermark.utils.ConcurrentBitmapUtil.drawBitmapInTiles(android.graphics.Canvas, android.graphics.Bitmap, android.graphics.Rect, android.graphics.Paint, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @JvmStatic
    private static final boolean shouldUseTileDrawing(Bitmap bitmap, int i, int i2) {
        long width = ((long) bitmap.getWidth()) * ((long) bitmap.getHeight());
        long j = ((long) i) * ((long) i2);
        if (width > 36000000 || j > 36000000) {
            return true;
        }
        return false;
    }

    @JvmStatic
    private static final void validateBitmapParams(Bitmap bitmap, int i, int i2, int i3, int i4) {
        boolean z;
        boolean z2 = false;
        if (i + i3 <= bitmap.getWidth()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 + i4 <= bitmap.getHeight()) {
                z2 = true;
            }
            if (!z2) {
                throw new IllegalArgumentException("y + height must be <= bitmap.height()".toString());
            } else if (!(!bitmap.isRecycled())) {
                throw new IllegalArgumentException("cannot use a recycled source in createBitmap".toString());
            }
        } else {
            throw new IllegalArgumentException("x + width must be <= bitmap.width()".toString());
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, i, 0, 0, 0, null, false, 124, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, i, i2, 0, 0, null, false, 120, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, i, i2, i3, 0, null, false, 112, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, i, i2, i3, i4, null, false, 96, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix) {
        Intrinsics.checkNotNullParameter(bitmap, "source");
        return createBitmap$default(bitmap, i, i2, i3, i4, matrix, false, 64, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @JvmOverloads
    public static final Bitmap createBitmap(Bitmap bitmap, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        Bitmap bitmap2;
        Intrinsics.checkNotNullParameter(bitmap, "source");
        validateBitmapParams(bitmap, i, i2, i3, i4);
        if (canReturnSourceDirectly(bitmap, i, i2, i3, i4, matrix)) {
            return bitmap;
        }
        if (!shouldUseTileDrawing(bitmap, i3, i4)) {
            cj0.c(TAG, "[createBitmap] using native Bitmap.createBitmap");
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix, z);
            Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(source, x, …width, height, m, filter)");
            return createBitmap;
        } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
            cj0.m(TAG, "[createBitmap] hardware bitmap, fallback to native", null);
            Bitmap createBitmap2 = Bitmap.createBitmap(bitmap, i, i2, i3, i4, matrix, z);
            Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(source, x, …width, height, m, filter)");
            return createBitmap2;
        } else {
            try {
                Result.Companion companion = Result.Companion;
                bitmap2 = Result.m99constructorimpl(createBitmapWithTileDrawing(bitmap, i, i2, i3, i4, matrix, z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                bitmap2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r6 = Result.m102exceptionOrNullimpl(bitmap2);
            if (r6 != null) {
                cj0.f(TAG, "[createBitmap] createBitmapWithTileDrawing failed", r6);
            }
            if (Result.m102exceptionOrNullimpl(bitmap2) == null) {
                bitmap = bitmap2;
            }
            return bitmap;
        }
    }
}
