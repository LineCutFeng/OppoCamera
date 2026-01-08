package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.aiunit.vision.xj2;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class RoundProgressView extends View {

    /* renamed from: a  reason: collision with root package name */
    public Paint f15891a;
    public Paint b;
    public Paint c;
    public final float d;
    public final float e;
    public int f;
    public int g;
    public final boolean h;

    public RoundProgressView(Context context) {
        this(context, null);
    }

    public int getMax() {
        return this.f;
    }

    public int getProgress() {
        return this.g;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f = (float) width;
        int i = (int) (f - this.e);
        canvas.drawCircle(f, f, (float) i, this.b);
        int i2 = (int) ((((float) this.g) / ((float) this.f)) * 100.0f);
        Paint paint = this.f15891a;
        float measureText = paint.measureText(i2 + "%");
        if (!this.h) {
            canvas.drawText(xj2.b(i2, "%"), f - (measureText / 2.0f), (this.d / 2.0f) + f, this.f15891a);
        }
        float f2 = (float) (width - i);
        float f3 = (float) (width + i);
        canvas.drawArc(new RectF(f2, f2, f3, f3), -90.0f, (float) ((this.g * 360) / this.f), false, this.c);
    }

    public void setMax(int i) {
        if (i < 0) {
            this.f = 100;
        } else {
            this.f = i;
        }
    }

    public void setProgress(int i) {
        if (i >= 0) {
            int i2 = this.f;
            if (i > i2) {
                i = i2;
            }
            if (i <= i2) {
                this.g = i;
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("progress value less than 0");
    }

    public RoundProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundProgressView);
        int color = obtainStyledAttributes.getColor(R$styleable.RoundProgressView_roundColor, -65536);
        int color2 = obtainStyledAttributes.getColor(R$styleable.RoundProgressView_roundProgressColor, -16711936);
        int color3 = obtainStyledAttributes.getColor(R$styleable.RoundProgressView_progressTextColor, -16711936);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.RoundProgressView_progressTextSize, 15.0f);
        this.d = dimension;
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.RoundProgressView_roundWidth, 5.0f);
        this.e = dimension2;
        this.f = obtainStyledAttributes.getInteger(R$styleable.RoundProgressView_roundMax, 100);
        this.h = obtainStyledAttributes.getBoolean(R$styleable.RoundProgressView_progressTextHidden, true);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(color);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(dimension2);
        this.b.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f15891a = paint2;
        paint2.setStrokeWidth(0.0f);
        this.f15891a.setColor(color3);
        this.f15891a.setTextSize(dimension);
        this.f15891a.setAntiAlias(true);
        this.f15891a.setTypeface(Typeface.DEFAULT_BOLD);
        Paint paint3 = new Paint();
        this.c = paint3;
        paint3.setStrokeWidth(dimension2);
        this.c.setColor(color2);
        this.c.setAntiAlias(true);
        this.c.setStyle(Paint.Style.STROKE);
    }
}
