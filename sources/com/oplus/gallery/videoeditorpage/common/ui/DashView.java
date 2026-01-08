package com.oplus.gallery.videoeditorpage.common.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$styleable;

/* loaded from: classes11.dex */
public class DashView extends View {

    /* renamed from: a  reason: collision with root package name */
    public final float f15634a;
    public final float b;
    public final float c;
    public final int d;
    public final Paint e;
    public int f;
    public int g;

    public DashView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.f15634a;
        Paint paint = this.e;
        float f2 = this.b;
        float f3 = this.c;
        if (this.d == 1) {
            canvas.save();
            float[] fArr = {0.0f, 0.0f, 0.0f, f3};
            canvas.translate(f2 / 2.0f, 0.0f);
            float f4 = 0.0f;
            while (f4 <= ((float) this.g)) {
                canvas.drawLines(fArr, paint);
                float f5 = f3 + f;
                canvas.translate(0.0f, f5);
                f4 += f5;
            }
            canvas.restore();
            return;
        }
        canvas.save();
        float[] fArr2 = {0.0f, 0.0f, f3, 0.0f};
        canvas.translate(0.0f, f2 / 2.0f);
        float f6 = 0.0f;
        while (f6 <= ((float) this.f)) {
            canvas.drawLines(fArr2, paint);
            float f7 = f3 + f;
            canvas.translate(f7, 0.0f);
            f6 += f7;
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size = View.MeasureSpec.getSize((i2 - getPaddingTop()) - getPaddingBottom());
        this.g = size;
        int i3 = this.d;
        float f = this.b;
        if (i3 == 0) {
            setMeasuredDimension(this.f, (int) f);
        } else {
            setMeasuredDimension((int) f, size);
        }
    }

    public DashView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.e = paint;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DashView);
        this.f15634a = obtainStyledAttributes.getDimension(R$styleable.DashView_dashWidth, 100.0f);
        float dimension = obtainStyledAttributes.getDimension(R$styleable.DashView_lineHeight, 10.0f);
        this.b = dimension;
        this.c = obtainStyledAttributes.getDimension(R$styleable.DashView_lineWidth, 100.0f);
        int color = obtainStyledAttributes.getColor(R$styleable.DashView_lineColor, 10395294);
        this.d = obtainStyledAttributes.getInteger(R$styleable.DashView_dashOrientation, 0);
        paint.setColor(color);
        paint.setStrokeWidth(dimension);
        obtainStyledAttributes.recycle();
    }
}
