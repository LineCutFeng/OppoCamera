package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: CropAlgorithm.kt */
/* loaded from: classes10.dex */
public final class fy4 {

    /* compiled from: CropAlgorithm.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<Integer, Integer, Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        public final Integer invoke(int i, int i2) {
            if (Math.abs(i) <= Math.abs(i2)) {
                i = i2;
            }
            return Integer.valueOf(i);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, Integer num2) {
            return invoke(num.intValue(), num2.intValue());
        }
    }

    /* compiled from: CropAlgorithm.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function6<Matrix, Integer, Integer, Integer, Integer, Float, Rect> {
        final /* synthetic */ Function2<Integer, Integer, Integer> $absMax;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function2<? super Integer, ? super Integer, Integer> function2) {
            super(6);
            this.$absMax = function2;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function6
        public /* bridge */ /* synthetic */ Rect invoke(Matrix matrix, Integer num, Integer num2, Integer num3, Integer num4, Float f) {
            return invoke(matrix, num.intValue(), num2.intValue(), num3.intValue(), num4.intValue(), f.floatValue());
        }

        public final Rect invoke(Matrix matrix, int i, int i2, int i3, int i4, float f) {
            Intrinsics.checkNotNullParameter(matrix, "transform");
            float[] fArr = {0.0f, 0.0f, (float) i3, (float) i4};
            Matrix matrix2 = new Matrix();
            matrix.invert(matrix2);
            matrix2.mapPoints(fArr);
            float f2 = fArr[2];
            float f3 = fArr[0];
            float f4 = f2 - f3;
            float f5 = fArr[3];
            float f6 = fArr[1];
            float f7 = (float) 2;
            float f8 = (f4 / f7) + f3;
            float f9 = (f5 - f6) / f7;
            float f10 = f6 + f9;
            float f11 = (f4 * f) / f7;
            Rect rect = new Rect((int) (f8 - f11), (int) (f10 - f9), (int) (f8 + f11), (int) (f10 + f9));
            if (rect.height() > i2) {
                throw new IllegalArgumentException("crop area out of image, check transform matrix: " + rect);
            } else if (rect.width() > i) {
                float width = (((float) rect.width()) / ((float) i)) * ((float) i2);
                float f12 = width / f7;
                Rect rect2 = new Rect(0, (int) (((float) rect.centerY()) - f12), i, (int) (((float) rect.centerY()) + f12));
                kg8.e("CropAlgorithm", "case for width of image is less than crop rect, scale height to " + width + " to fit width", null);
                return rect2;
            } else {
                int intValue = this.$absMax.invoke(Integer.valueOf(-RangesKt.coerceAtMost(rect.left, 0)), Integer.valueOf(-RangesKt.coerceAtLeast(rect.right - i, 0))).intValue();
                Rect rect3 = new Rect(rect.left + intValue, rect.top, rect.right + intValue, rect.bottom);
                sum.a("case for only one side of width need to offset: ", intValue, "CropAlgorithm", null);
                return rect3;
            }
        }
    }

    public static final Bitmap a(Drawable drawable, Matrix matrix, int i, int i2, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(drawable, "image");
        Intrinsics.checkNotNullParameter(matrix, "transform");
        if (f >= 1.0f) {
            boolean z2 = true;
            if (i <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (i2 > 0) {
                z2 = false;
            }
            if (!z2 && !z) {
                Rect invoke = new b(a.INSTANCE).invoke((b) matrix, (Matrix) Integer.valueOf(drawable.getIntrinsicWidth()), Integer.valueOf(drawable.getIntrinsicHeight()), Integer.valueOf(i), Integer.valueOf(i2), (Integer) Float.valueOf(f));
                StringBuilder sb = new StringBuilder("cropWallpaper: srcArea: ");
                sb.append(invoke);
                sb.append(", transform: ");
                sb.append(matrix);
                sb.append(", screenWidth: ");
                u61.b(sb, i, ", screenHeight: ", i2, ", imgWidth:");
                sb.append(drawable.getIntrinsicWidth());
                sb.append(", imgHeight: ");
                sb.append(drawable.getIntrinsicHeight());
                kg8.e("CropAlgorithm", sb.toString(), null);
                Bitmap createBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                drawable.draw(new Canvas(createBitmap));
                Intrinsics.checkNotNullExpressionValue(createBitmap, "let(...)");
                Bitmap createBitmap2 = Bitmap.createBitmap((int) (((float) i) * f), i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(createBitmap2, "createBitmap(...)");
                Canvas canvas = new Canvas(createBitmap2);
                canvas.drawBitmap(createBitmap, invoke, new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), new Paint(2));
                return createBitmap2;
            }
            throw new IllegalArgumentException("screen size should not be empty");
        }
        throw new IllegalArgumentException("pages should not less than 1");
    }
}
