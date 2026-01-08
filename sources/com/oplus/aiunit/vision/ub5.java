package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultSlotDrawable.kt */
/* loaded from: classes8.dex */
public final class ub5 extends zvk {
    public Bitmap e;

    public ub5(Bitmap bitmap) {
        super(bitmap);
        this.b.setShader(a42.u(bitmap));
    }

    @Override // com.oplus.aiunit.vision.zvk
    public final void b() {
        d();
    }

    public final void d() {
        BitmapShader bitmapShader;
        BitmapShader bitmapShader2;
        int width = getBounds().width();
        Paint paint = this.b;
        Shader shader = null;
        if (width <= 0 || getBounds().height() <= 0) {
            paint.setShader(null);
            return;
        }
        Bitmap bitmap = this.f13158a;
        if (bitmap == null || (bitmapShader = a42.u(bitmap)) == null) {
            bitmapShader = null;
        } else {
            Matrix matrix = new Matrix();
            mce.b(matrix, bitmap.getWidth(), bitmap.getHeight(), getBounds().width(), getBounds().height(), this.c);
            bitmapShader.setLocalMatrix(matrix);
        }
        Bitmap bitmap2 = this.e;
        if (bitmap2 != null) {
            bitmapShader2 = new BitmapShader(bitmap2, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP);
            Matrix matrix2 = new Matrix();
            mce.b(matrix2, (getBounds().width() * bitmap2.getHeight()) / getBounds().height(), bitmap2.getHeight(), getBounds().width(), getBounds().height(), 0);
            bitmapShader2.setLocalMatrix(matrix2);
        } else {
            bitmapShader2 = null;
        }
        if (bitmapShader != null && bitmapShader2 != null) {
            shader = new ComposeShader(bitmapShader, bitmapShader2, BlendMode.SRC_OVER);
        } else if (bitmapShader != null) {
            shader = bitmapShader;
        } else if (bitmapShader2 != null) {
            shader = bitmapShader2;
        }
        paint.setShader(shader);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Object obj;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Paint paint = this.b;
        if (paint.getShader() != null) {
            Bitmap bitmap = this.f13158a;
            if (!a42.n(bitmap)) {
                try {
                    Result.Companion companion = Result.Companion;
                    if (tgc.j(this.d, 0.0f, 1.0E-7f)) {
                        canvas.drawRect(getBounds(), paint);
                    } else {
                        Rect bounds = getBounds();
                        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                        canvas.drawPath(j6j.b(bounds, this.d), paint);
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r4 = Result.m102exceptionOrNullimpl(obj);
                if (r4 != null) {
                    kg8.o("DefaultSlotDrawable", "draw bitmap:" + bitmap + " error:", r4);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Bitmap bitmap = this.f13158a;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Bitmap bitmap = this.f13158a;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        d();
    }
}
