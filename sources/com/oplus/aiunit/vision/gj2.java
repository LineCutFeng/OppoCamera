package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.style.ReplacementSpan;
import com.coui.appcompat.animation.COUIInEaseInterpolator;

/* compiled from: COUIAnimateSpan.java */
/* loaded from: classes8.dex */
public final class gj2 extends ReplacementSpan {
    public static final COUIInEaseInterpolator m = new COUIInEaseInterpolator();
    public static final ArgbEvaluator n = new ArgbEvaluator();

    /* renamed from: a  reason: collision with root package name */
    public final float f4602a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public long f;
    public long g;
    public float h;
    public int i;
    public float j = 0.0f;
    public long k = -1;
    public final Runnable l;

    public gj2(long j, long j2, float f, float f2, int i, int i2, int i3, int i4, yv yvVar) {
        this.f = j;
        this.g = j2;
        this.f4602a = f;
        this.h = f2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.b = i4;
        this.l = yvVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        int intValue;
        float f3;
        if (this.k != -1) {
            long uptimeMillis = (SystemClock.uptimeMillis() - this.k) - this.g;
            if (uptimeMillis <= 0) {
                this.j = 0.0f;
            } else {
                long j = this.f;
                if (uptimeMillis >= j) {
                    this.j = 1.0f;
                    this.k = -1;
                    this.l.run();
                } else {
                    float f4 = (((float) uptimeMillis) * 1.0f) / ((float) j);
                    if (f4 <= 0.0f || f4 >= 1.0f) {
                        f3 = 1.0f;
                    } else {
                        f3 = m.getInterpolation(f4);
                    }
                    this.j = f3;
                }
            }
            if (!(this.g == 0 || this.j != 0.0f || (this.i & 1) == 0)) {
                return;
            }
        }
        paint.setTextSize(this.f4602a);
        float f5 = this.j;
        int i6 = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        int i7 = this.b;
        if (i6 != 0 && (this.i & 2) != 0 && f5 > 0.0f && f5 < 1.0f) {
            int i8 = (f5 > 0.33f ? 1 : (f5 == 0.33f ? 0 : -1));
            ArgbEvaluator argbEvaluator = n;
            int i9 = this.d;
            if (i8 <= 0) {
                intValue = ((Integer) argbEvaluator.evaluate(f5, Integer.valueOf(this.c), Integer.valueOf(i9))).intValue();
            } else {
                int i10 = (f5 > 0.66f ? 1 : (f5 == 0.66f ? 0 : -1));
                int i11 = this.e;
                if (i10 <= 0) {
                    intValue = ((Integer) argbEvaluator.evaluate(f5 - 0.33f, Integer.valueOf(i9), Integer.valueOf(i11))).intValue();
                } else {
                    intValue = ((Integer) argbEvaluator.evaluate((f5 - 0.66f) * 2.0f, Integer.valueOf(i11), Integer.valueOf(i7))).intValue();
                }
            }
            i7 = intValue;
        }
        paint.setColor(i7);
        String charSequence2 = charSequence.subSequence(i, i2).toString();
        if ((this.i & 4) != 0) {
            f2 = ((1.0f - this.j) * this.h) + ((float) i4);
        } else {
            f2 = (float) i4;
        }
        canvas.drawText(charSequence2, f, f2, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return (int) paint.measureText(charSequence, i, i2);
    }
}
