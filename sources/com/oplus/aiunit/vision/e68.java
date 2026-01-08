package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameDrawable.kt */
/* loaded from: classes8.dex */
public final class e68 extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Paint f3561a;
    public int b;
    public int c;
    public float d;
    public boolean e;
    public final Rect f = new Rect();
    public final RectF g = new RectF();

    public e68() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        this.f3561a = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b > 0) {
            boolean z = this.e;
            Paint paint = this.f3561a;
            if (z) {
                RectF rectF = this.g;
                rectF.set(getBounds());
                float f = ((float) this.b) / 2.0f;
                rectF.inset(f, f);
                float f2 = this.d;
                canvas.drawRoundRect(rectF, f2, f2, paint);
                return;
            }
            Rect bounds = getBounds();
            Rect rect = this.f;
            rect.set(bounds);
            int i = this.b / 2;
            rect.inset(i, i);
            canvas.drawPath(j6j.b(rect, this.d), paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
