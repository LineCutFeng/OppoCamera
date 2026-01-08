package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.oplus.gallery.photoeditor.R$dimen;

/* loaded from: classes10.dex */
public class ThickSizeView extends BaseShapeView {
    public float r;
    public Paint s;
    public float u;
    public float v;
    public int y;
    public float w = (float) getResources().getDimensionPixelSize(R$dimen.picture3d_thick_size_view_shadow_offset);
    public float x = (float) getResources().getDimensionPixelSize(R$dimen.picture3d_thick_size_view_shadow_size);
    public int t = 255;

    public ThickSizeView(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setAlpha(255);
        this.s.setColor(-1);
        this.s.setShadowLayer(this.x, 0.0f, this.w, this.y);
        setShowDuration(0);
        setHideDuration(300);
        setGestureEnable(false);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.u = ((float) getWidth()) / 2.0f;
        this.v = ((float) getHeight()) / 2.0f;
    }

    public void setCircleColor(int i) {
        this.s.setColor(i);
    }

    public void setSize(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.r = f;
        invalidate();
    }

    @Override // com.oplus.gallery.photoeditor.widget.BaseShapeView
    public final void u(Canvas canvas) {
        this.y = Color.argb(this.h * 0.06f, 0.0f, 0.0f, 0.0f);
        this.s.setAlpha((int) (((float) this.t) * this.h));
        this.s.setShadowLayer(this.x, 0.0f, this.w, this.y);
        canvas.drawCircle(this.u, this.v, this.r + 3.0f, this.s);
    }
}
