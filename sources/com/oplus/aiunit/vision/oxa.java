package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: ImageResizeUtil.kt */
/* loaded from: classes9.dex */
public final class oxa {

    /* compiled from: ImageResizeUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "scale, return srcBitmap by limitDestWidth or limitDestHeight is 0 !";
        }
    }

    /* compiled from: ImageResizeUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.IntRef $dstHeight;
        final /* synthetic */ Ref.IntRef $dstWidth;
        final /* synthetic */ boolean $shouldDoScale;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.IntRef intRef, Ref.IntRef intRef2, boolean z) {
            super(0);
            this.$dstWidth = intRef;
            this.$dstHeight = intRef2;
            this.$shouldDoScale = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "scale, dst(w*h): " + this.$dstWidth.element + " * " + this.$dstHeight.element + " shouldDoScale: " + this.$shouldDoScale;
        }
    }

    @JvmStatic
    public static final int a(float f, int i, int i2, int i3, int i4, int i5) {
        double d;
        boolean z;
        double d2 = (double) i;
        double d3 = (double) i2;
        if (d2 > d3) {
            d = d2 / d3;
        } else {
            d = d3 / d2;
        }
        if (d > ((double) f)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return i4;
        }
        int i6 = i * i2 * 4;
        if (i6 > i3) {
            double d4 = d2 / d3;
            Ref.DoubleRef doubleRef = new Ref.DoubleRef();
            doubleRef.element = Math.sqrt(((double) (i3 / 4)) / d4);
            Ref.DoubleRef doubleRef2 = new Ref.DoubleRef();
            double d5 = doubleRef.element * d4;
            doubleRef2.element = d5;
            double coerceAtLeast = RangesKt.coerceAtLeast(d5, doubleRef.element);
            double d6 = (double) i5;
            if (coerceAtLeast > d6) {
                double d7 = d6 / coerceAtLeast;
                doubleRef2.element *= d7;
                doubleRef.element *= d7;
            }
            kg8.c("Codec#ImageResizeUtil", 3, new mxa(doubleRef2, doubleRef, d4));
            return RangesKt.coerceAtLeast(i4, (int) Math.max(doubleRef2.element, doubleRef.element));
        }
        kg8.c("Codec#ImageResizeUtil", 3, new nxa(i6, i3));
        return RangesKt.coerceAtLeast(i4, i5);
    }

    @JvmStatic
    public static final Bitmap b(Bitmap bitmap, int i, int i2, boolean z) {
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Bitmap bitmap2;
        Object obj;
        boolean z6;
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        if (i <= 0 || i2 <= 0) {
            f96.f(kg8.f6299a, "Codec#ImageResizeUtil", a.INSTANCE);
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = width;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = height;
        float f2 = (float) i;
        float f3 = (float) width;
        float f4 = f2 / f3;
        float f5 = (float) i2;
        float f6 = (float) height;
        float f7 = f5 / f6;
        if (z) {
            f = RangesKt.coerceAtLeast(f4, f7);
        } else {
            f = RangesKt.coerceAtMost(f4, f7);
        }
        float coerceAtLeast = RangesKt.coerceAtLeast(f, RangesKt.coerceAtMost(f2 / f6, f5 / f3));
        boolean z7 = false;
        if (coerceAtLeast < 1.0f) {
            intRef.element = tgc.n((int) (f3 * coerceAtLeast));
            intRef2.element = tgc.n((int) (f6 * coerceAtLeast));
        } else {
            if (!tgc.o(width) || !tgc.o(height)) {
                z6 = false;
            } else {
                z6 = true;
            }
            if (!z6) {
                intRef.element = tgc.n(width);
                intRef2.element = tgc.n(height);
            }
        }
        if (intRef.element == width && intRef2.element == height) {
            z2 = false;
        } else {
            z2 = true;
        }
        f96.e(kg8.f6299a, "Codec#ImageResizeUtil", new b(intRef, intRef2, z2));
        if (!z2) {
            return bitmap;
        }
        int i3 = intRef.element;
        int i4 = intRef2.element;
        Lazy lazy = op4.f8149a;
        Intrinsics.checkNotNullParameter(bitmap, MapBundleKey.MapObjKey.OBJ_SRC);
        Matrix matrix = new Matrix();
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        if (!(width2 == i3 && height2 == i4)) {
            matrix.setScale(((float) i3) / ((float) width2), ((float) i4) / ((float) height2));
        }
        Intrinsics.checkNotNullParameter(bitmap, "source");
        if (width2 + 0 <= bitmap.getWidth()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (height2 + 0 <= bitmap.getHeight()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                throw new IllegalArgumentException("y + height must be <= bitmap.height()".toString());
            } else if (!bitmap.isRecycled()) {
                if (bitmap.isMutable() || width2 != bitmap.getWidth() || height2 != bitmap.getHeight() || !matrix.isIdentity()) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    bitmap2 = bitmap;
                } else {
                    long j = ((long) width2) * ((long) height2);
                    if (((long) bitmap.getWidth()) * ((long) bitmap.getHeight()) > 64000000 || j > 64000000) {
                        z7 = true;
                    }
                    if (!z7) {
                        kg8.e("ConcurrentBitmapUtil", "[createBitmap] using native Bitmap.createBitmap", null);
                        bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmap2, "createBitmap(...)");
                    } else if (bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                        kg8.K("ConcurrentBitmapUtil", "[createBitmap] hardware bitmap, fallback to native", null);
                        bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix, true);
                        Intrinsics.checkNotNullExpressionValue(bitmap2, "createBitmap(...)");
                    } else {
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.m99constructorimpl((Bitmap) BuildersKt__BuildersKt.runBlocking$default(null, new pp4(bitmap, 0, 0, width2, height2, matrix, true, null), 1, null));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                        if (r1 != null) {
                            kg8.o("ConcurrentBitmapUtil", "[createBitmap] createBitmapWithTileDrawing failed", r1);
                        }
                        Throwable r12 = Result.m102exceptionOrNullimpl(obj);
                        Object obj2 = obj;
                        if (r12 != null) {
                            obj2 = bitmap;
                        }
                        bitmap2 = (Bitmap) obj2;
                    }
                }
                bitmap.recycle();
                return bitmap2;
            } else {
                throw new IllegalArgumentException("cannot use a recycled source in createBitmap".toString());
            }
        } else {
            throw new IllegalArgumentException("x + width must be <= bitmap.width()".toString());
        }
    }
}
