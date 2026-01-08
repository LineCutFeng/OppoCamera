package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: NormalStateDrawer.kt */
/* loaded from: classes10.dex */
public final class lld extends jw1 {
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public String k;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public final Paint q;
    public final Paint r;
    public final Paint s;
    public Paint t;
    public a v;
    public float l = 1.0f;
    public final FastOutSlowInInterpolator u = new FastOutSlowInInterpolator();

    /* compiled from: NormalStateDrawer.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lld(long j, View view) {
        super(j, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.g = view.getResources().getDimension(R$dimen.olive_edit_range_bar_selector_length);
        this.h = view.getResources().getDimension(R$dimen.olive_edit_range_bar_indicator_line_padding);
        this.i = view.getResources().getDimension(R$dimen.olive_edit_range_bar_indicator_min_text_padding);
        this.j = view.getResources().getDimension(R$dimen.olive_edit_range_bar_indicator_touch_slop);
        String string = view.getResources().getString(R$string.photoeditorpage_olive_slow_motion_scope);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.k = string;
        Paint paint = new Paint();
        paint.setColor(-1);
        Resources resources = view.getResources();
        int i = R$dimen.olive_edit_range_bar_selector_width;
        paint.setStrokeWidth(resources.getDimension(i));
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.q = paint;
        Paint paint2 = new Paint();
        paint2.setColor(view.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_select_area_color));
        paint2.setStrokeWidth(view.getResources().getDimension(i));
        this.r = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(view.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_select_indicator_color));
        paint3.setStrokeWidth(view.getResources().getDimension(R$dimen.olive_edit_range_bar_indicator_line_width));
        this.s = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(view.getResources().getColor(R$color.picture3d_olive_slow_motion_range_bar_select_text_color));
        paint4.setTextSize(view.getResources().getDimension(R$dimen.olive_edit_range_bar_selector_text_size));
        paint4.setTextAlign(Paint.Align.CENTER);
        this.t = paint4;
    }

    @Override // com.oplus.aiunit.vision.jw1
    public final void a(Canvas canvas, RectF rectF) {
        Paint paint;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.b;
        float coerceIn = RangesKt.coerceIn(((float) (currentTimeMillis - j)) / ((float) 300), 0.0f, 1.0f);
        FastOutSlowInInterpolator fastOutSlowInInterpolator = this.u;
        float interpolation = fastOutSlowInInterpolator.getInterpolation(coerceIn);
        float interpolation2 = fastOutSlowInInterpolator.getInterpolation(RangesKt.coerceIn(((float) (System.currentTimeMillis() - j)) / ((float) 500), 0.0f, 1.0f));
        View view = this.f6068a;
        float height = ((float) view.getHeight()) / 2.0f;
        int i3 = (interpolation > 1.0f ? 1 : (interpolation == 1.0f ? 0 : -1));
        float f = this.c;
        if (i3 < 0) {
            float f2 = height - (f / ((float) 2));
            height = kw5.a(height, f2, interpolation, f2);
        }
        Pair<Integer, Float> b = b(rectF);
        int intValue = b.component1().intValue();
        float floatValue = b.component2().floatValue();
        Paint paint2 = this.e;
        paint2.setAlpha(255);
        if (intValue >= 0) {
            int i4 = 0;
            while (true) {
                float f3 = (((float) i4) * this.f) + floatValue;
                paint = paint2;
                canvas.drawLine(f3, height, f3, height + f, paint2);
                if (i4 == intValue) {
                    break;
                }
                i4++;
                paint2 = paint;
            }
        } else {
            paint = paint2;
        }
        float f4 = ((float) intValue) * this.f;
        Pair pair = new Pair(Float.valueOf((this.m * f4) + floatValue), Float.valueOf((f4 * this.n) + floatValue));
        float floatValue2 = ((Number) pair.component1()).floatValue();
        float floatValue3 = ((Number) pair.component2()).floatValue();
        float f5 = f + height;
        float f6 = (float) 2;
        RectF rectF2 = new RectF(floatValue2, height, floatValue3, (paint.getStrokeWidth() / f6) + f5);
        Paint paint3 = this.r;
        paint3.setAlpha(255);
        canvas.drawRect(rectF2, paint3);
        float f7 = (floatValue2 + floatValue3) / f6;
        float f8 = (float) 1;
        float a2 = kw5.a(this.l, f8, interpolation2, f8);
        float f9 = this.d;
        float max = Math.max(a2 * f9, f9);
        float f10 = floatValue3 - floatValue2;
        int i5 = 0;
        for (int roundToInt = MathKt.roundToInt(Math.abs(f10) / max); i5 < roundToInt; roundToInt = i) {
            float f11 = ((float) i5) * max;
            float f12 = f7 + f11;
            float f13 = f7 - f11;
            if (f13 >= floatValue2) {
                i2 = i5;
                i = roundToInt;
                canvas.drawLine(f13, height, f13, f5, paint);
            } else {
                i2 = i5;
                i = roundToInt;
            }
            if (f12 <= floatValue3) {
                canvas.drawLine(f12, height, f12, f5, paint);
            }
            i5 = i2 + 1;
        }
        float f14 = this.g;
        float height2 = ((float) (view.getHeight() / 2)) - (f14 / f6);
        Paint paint4 = this.q;
        float f15 = interpolation2 * ((float) 255);
        paint4.setAlpha((int) f15);
        float f16 = height2 + f14;
        canvas.drawLine(floatValue2, height2, floatValue2, f16, paint4);
        canvas.drawLine(floatValue3, height2, floatValue3, f16, paint4);
        int i6 = (int) (f15 * 0.45f);
        this.t.setAlpha(i6);
        Rect rect = new Rect();
        Paint paint5 = this.t;
        String str = this.k;
        paint5.getTextBounds(str, 0, str.length(), rect);
        if (f10 >= (this.i * f6) + ((float) rect.width())) {
            float f17 = (f10 / f6) + floatValue2;
            float height3 = height2 + ((float) rect.height());
            canvas.drawText(this.k, f17, height3, this.t);
            Paint paint6 = this.s;
            paint6.setAlpha(i6);
            float strokeWidth = (paint6.getStrokeWidth() / f6) + ((this.t.descent() + this.t.ascent()) / f6) + height3;
            float f18 = this.h;
            canvas.drawLine((f17 - ((float) (rect.width() / 2))) - f18, strokeWidth, floatValue2, strokeWidth, paint6);
            canvas.drawLine(f17 + ((float) (rect.width() / 2)) + f18, strokeWidth, floatValue3, strokeWidth, paint6);
        }
        if (i3 < 0 || interpolation2 < 1.0f) {
            view.invalidate();
        }
    }
}
