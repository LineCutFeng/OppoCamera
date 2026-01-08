package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: FitTopBitmapDrawable.kt */
/* loaded from: classes8.dex */
public final class b28 extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f2194a;
    public final int b;
    public final BitmapShader d;
    public final Rect f;
    public final Rect g;
    public final Paint c = new Paint(5);
    public final Paint e = new Paint(5);
    public final Paint h = new Paint();

    public b28(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f2194a = bitmap;
        this.b = i;
        int i2 = 0;
        this.f = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.g = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int[] iArr = new int[bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, (bitmap.getHeight() - 1) - 3, bitmap.getWidth(), 1);
        int i3 = iArr[i];
        int i4 = iArr[ArraysKt.getLastIndex(iArr) - i];
        if (i >= 0) {
            while (true) {
                iArr[i2] = i3;
                iArr[ArraysKt.getLastIndex(iArr) - i2] = i4;
                if (i2 == i) {
                    break;
                }
                i2++;
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(this.f2194a.getWidth(), 1, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, createBitmap.getWidth(), 0, 0, createBitmap.getWidth(), 1);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        this.d = bitmapShader;
        this.c.setShader(bitmapShader);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, (float) getBounds().width(), (float) getBounds().height(), this.h);
        try {
            canvas.drawBitmap(this.f2194a, (Rect) null, this.g, this.e);
            Paint paint = this.c;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
            canvas.drawRect(this.f, paint);
            paint.setXfermode(null);
        } finally {
            canvas.restoreToCount(saveLayer);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.h.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.h.getAlpha() < 255) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (bounds.width() > 0 && bounds.height() > 0) {
            int width = bounds.width();
            Bitmap bitmap = this.f2194a;
            int height = (bitmap.getHeight() * width) / bitmap.getWidth();
            this.g.set(0, 0, bounds.width(), height);
            Matrix matrix = new Matrix();
            float width2 = ((float) bounds.width()) / ((float) bitmap.getWidth());
            matrix.setScale(width2, width2);
            this.f.set(0, MathKt.roundToInt((((float) (bitmap.getHeight() - this.b)) * width2) - ((float) 3)), bounds.width(), bounds.height());
            BitmapShader bitmapShader = this.d;
            if (bitmapShader != null) {
                bitmapShader.setLocalMatrix(matrix);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.h;
        if (paint.getAlpha() != i) {
            this.c.setAlpha(i);
            this.e.setAlpha(i);
            paint.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
