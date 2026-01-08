package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.TiltTransform;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* compiled from: TiltTransformDrawable.kt */
@SourceDebugExtension({"SMAP\nTiltTransformDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TiltTransformDrawable.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/TiltTransformDrawable\n+ 2 Canvas.kt\nandroidx/core/graphics/CanvasKt\n*L\n1#1,139:1\n121#2,8:140\n*S KotlinDebug\n*F\n+ 1 TiltTransformDrawable.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/ui/TiltTransformDrawable\n*L\n100#1:140,8\n*E\n"})
/* loaded from: classes10.dex */
public final class h9m extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f4984a;
    public final RectF c;
    public final Matrix d;
    public final Paint b = new Paint(5);
    public final Matrix e = new Matrix();

    public h9m(Bitmap bitmap, RectF rectF, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rectF, "cropRatio");
        this.f4984a = bitmap;
        RectF rectF2 = new RectF();
        this.c = rectF2;
        Matrix matrix = new Matrix();
        this.d = matrix;
        RectF rectF3 = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        AABBBox aABBBox = new AABBBox(rectF3);
        com.oplus.gallery.foundation.opengl.transform.Matrix matrix2 = new com.oplus.gallery.foundation.opengl.transform.Matrix();
        matrix2.postConcat(new TiltTransform(f, f2, rectF3.width(), rectF3.height(), false, 16, null).getTransform());
        matrix2.rotate(f3, 0.0f, 0.0f);
        aABBBox.mapByMatrix(matrix2);
        float f4 = rectF3.left;
        float f5 = rectF3.top;
        float f6 = rectF3.right;
        float f7 = rectF3.bottom;
        matrix.setPolyToPoly(new float[]{f4, f5, f6, f5, f4, f7, f6, f7}, 0, new float[]{aABBBox.get(0), aABBBox.get(1), aABBBox.get(6), aABBBox.get(7), aABBBox.get(3), aABBBox.get(4), aABBBox.get(9), aABBBox.get(10)}, 0, 4);
        RectF outBound = aABBBox.getOutBound();
        Intrinsics.checkNotNullExpressionValue(outBound, "getOutBound(...)");
        rectF2.set(ix.a(outBound, rectF));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.f4984a;
        if (!bitmap.isRecycled() && !getBounds().isEmpty()) {
            RectF rectF = this.c;
            float width = ((float) getBounds().width()) / rectF.width();
            float centerX = ((float) getBounds().centerX()) - rectF.centerX();
            float centerY = ((float) getBounds().centerY()) - rectF.centerY();
            Matrix matrix = this.e;
            matrix.set(this.d);
            matrix.postTranslate(centerX, centerY);
            matrix.postScale(width, width, (float) getBounds().centerX(), (float) getBounds().centerY());
            int save = canvas.save();
            canvas.concat(matrix);
            try {
                canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
            } finally {
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return MathKt.roundToInt(this.c.height());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return MathKt.roundToInt(this.c.width());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.b.getAlpha() < 255) {
            return -3;
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.b;
        if (paint.getAlpha() != i) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
