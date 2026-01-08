package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: SlotDrawable.kt */
/* loaded from: classes8.dex */
public abstract class zvk extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f13158a;
    public final Paint b;
    public int c;
    public float d;

    public zvk(Bitmap bitmap) {
        int i;
        int i2;
        this.f13158a = bitmap;
        Paint paint = new Paint(5);
        paint.setAlpha(255);
        this.b = paint;
        if (bitmap != null) {
            i = bitmap.getWidth();
        } else {
            i = 0;
        }
        if (bitmap != null) {
            i2 = bitmap.getHeight();
        } else {
            i2 = 0;
        }
        setBounds(0, 0, i, i2);
    }

    public Rect a() {
        return null;
    }

    public final void c(float f) {
        boolean z;
        if (this.d == f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.d = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.b.getAlpha();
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

    public void b() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
