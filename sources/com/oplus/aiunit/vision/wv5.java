package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.oplus.gallery.foundation.util.ext.DrawType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: DrawableExt.kt */
/* loaded from: classes9.dex */
public final class wv5 {
    public static final void a(Canvas canvas, Drawable drawable, float f, float f2, float f3, DrawType drawType) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        Intrinsics.checkNotNullParameter(canvas, "<this>");
        Intrinsics.checkNotNullParameter(drawType, "drawType");
        if (drawable != null && !c(drawable)) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, f, f2);
            canvas.rotate(f3, f / 2.0f, f2 / 2.0f);
            if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                drawable.setBounds(0, 0, (int) f, (int) f2);
            } else {
                double d8 = (((double) f3) * 3.141592653589793d) / ((double) 180);
                double intrinsicWidth = (double) drawable.getIntrinsicWidth();
                double intrinsicHeight = (double) drawable.getIntrinsicHeight();
                double d9 = (double) f2;
                if (drawType == DrawType.CENTER_CROP) {
                    double d10 = (double) f;
                    double hypot = Math.hypot(d10, d9);
                    double atan2 = Math.atan2(d9, d10);
                    int i = ((d8 % 3.141592653589793d) > 1.5707963267948966d ? 1 : ((d8 % 3.141592653589793d) == 1.5707963267948966d ? 0 : -1));
                    if (i < 0) {
                        d6 = Math.sin((d8 % 1.5707963267948966d) + (1.5707963267948966d - atan2));
                    } else {
                        d6 = Math.sin((d8 % 1.5707963267948966d) + atan2);
                    }
                    double abs = Math.abs((d6 * hypot) / intrinsicWidth);
                    if (i < 0) {
                        d7 = Math.sin((d8 % 1.5707963267948966d) + atan2);
                    } else {
                        d7 = Math.sin((d8 % 1.5707963267948966d) + (1.5707963267948966d - atan2));
                    }
                    d = Math.max(abs, Math.abs((d7 * hypot) / intrinsicHeight));
                } else if (drawType == DrawType.CENTER_INSIDE) {
                    double d11 = (double) f;
                    double atan22 = Math.atan2(d9, d11);
                    int i2 = ((d8 % 3.141592653589793d) > 1.5707963267948966d ? 1 : ((d8 % 3.141592653589793d) == 1.5707963267948966d ? 0 : -1));
                    if (i2 < 0) {
                        d3 = d9 / Math.sin((d8 % 1.5707963267948966d) + atan22);
                        d2 = Math.cos(atan22);
                    } else {
                        double d12 = 1.5707963267948966d - atan22;
                        d3 = d9 / Math.sin((d8 % 1.5707963267948966d) + d12);
                        d2 = Math.sin(d12);
                    }
                    double abs2 = Math.abs((d2 * d3) / intrinsicWidth);
                    if (i2 < 0) {
                        double d13 = 1.5707963267948966d - atan22;
                        d5 = d11 / Math.sin((d8 % 1.5707963267948966d) + d13);
                        d4 = Math.cos(d13);
                    } else {
                        d5 = d11 / Math.sin((d8 % 1.5707963267948966d) + atan22);
                        d4 = Math.sin(atan22);
                    }
                    d = Math.min(abs2, Math.abs((d4 * d5) / intrinsicHeight));
                } else {
                    DrawType drawType2 = DrawType.CENTER_CROP;
                    d = 1.0d;
                }
                float f4 = (float) (intrinsicWidth * d);
                float f5 = (float) (intrinsicHeight * d);
                float f6 = (float) 2;
                canvas.translate((f - f4) / f6, (f2 - f5) / f6);
                drawable.setBounds(0, 0, MathKt.roundToInt(f4), MathKt.roundToInt(f5));
            }
            drawable.draw(canvas);
            canvas.restore();
        }
    }

    public static final boolean c(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (!(drawable instanceof BitmapDrawable)) {
            return false;
        }
        BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
        if (bitmapDrawable.getBitmap() == null) {
            kg8.l("DrawableExt", 3, "isInvalidDrawable bitmap is null", null);
            return true;
        } else if (!bitmapDrawable.getBitmap().isRecycled()) {
            return false;
        } else {
            kg8.l("DrawableExt", 3, "isInvalidDrawable bitmap is isRecycled", null);
            return true;
        }
    }

    public static final Drawable d(int i, Context context) {
        Drawable drawable;
        if (context == null || (drawable = context.getDrawable(i)) == null) {
            return null;
        }
        return drawable.mutate();
    }

    public static final Drawable e(Drawable drawable, int i) {
        Drawable newDrawable;
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState == null || (newDrawable = constantState.newDrawable()) == null)) {
            drawable = newDrawable;
        }
        Drawable mutate = DrawableCompat.wrap(drawable).mutate();
        Intrinsics.checkNotNullExpressionValue(mutate, "mutate(...)");
        DrawableCompat.setTint(mutate, i);
        return mutate;
    }
}
