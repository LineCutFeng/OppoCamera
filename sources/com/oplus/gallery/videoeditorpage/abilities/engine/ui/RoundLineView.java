package com.oplus.gallery.videoeditorpage.abilities.engine.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class RoundLineView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final float f15624a;
    public final Paint b = new Paint();
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public int e = R$color.editor_caption_select_line_color;
    public boolean f = true;

    public RoundLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundLineView);
        try {
            this.f15624a = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundLineView_line_height, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.b;
        paint.setAntiAlias(true);
        paint.setColor(getContext().getColor(this.e));
        RectF rectF = this.c;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        float f = this.f15624a;
        rectF.right = f;
        rectF.bottom = (float) getHeight();
        RectF rectF2 = this.d;
        rectF2.left = f;
        rectF2.top = (((float) getHeight()) / 2.0f) - (f / 2.0f);
        rectF2.right = (float) getWidth();
        rectF2.bottom = (f / 2.0f) + (((float) getHeight()) / 2.0f);
        if (this.f) {
            canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, paint);
        }
        canvas.drawRoundRect(rectF2, f / 2.0f, f / 2.0f, paint);
    }

    public void setBoundLineColor(int i) {
        this.e = i;
        postInvalidate();
    }

    public void setIsDrawLeftRoundRect(boolean z) {
        this.f = z;
        postInvalidate();
    }
}
