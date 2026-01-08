package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: TransitionStateDrawer.kt */
/* loaded from: classes10.dex */
public final class ovm extends jw1 {
    public final float g = 0.3f;
    public final FastOutSlowInInterpolator h = new FastOutSlowInInterpolator();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ovm(long j, View view) {
        super(j, view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.aiunit.vision.jw1
    public final void a(Canvas canvas, RectF rectF) {
        float f;
        float f2;
        int i;
        ovm ovm = this;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Pair<Integer, Float> b = ovm.b(rectF);
        int intValue = b.component1().intValue();
        float floatValue = b.component2().floatValue();
        float f3 = 1.0f;
        float interpolation = ovm.h.getInterpolation(RangesKt.coerceIn(((float) (System.currentTimeMillis() - ovm.b)) / ((float) 1500), 0.0f, 1.0f));
        View view = ovm.f6068a;
        float f4 = ovm.c;
        float height = (((float) view.getHeight()) - f4) / ((float) 2);
        float f5 = ((float) intValue) * ovm.f;
        float f6 = f5 * interpolation;
        if (intValue >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                float f7 = ((float) i3) * ovm.f;
                float f8 = f7 + floatValue;
                if (f7 < f6) {
                    f2 = f8;
                    i = 255;
                } else {
                    f2 = f8;
                    i = (int) ((((float) 1) - interpolation) * ((float) RangesKt.coerceIn((int) ((Math.sin(((double) RangesKt.coerceIn(((f7 - f6) / f5) / ovm.g, -1.0f, f3)) * 3.141592653589793d) + ((double) 1)) * ((double) 127.5f)), i2, 255)));
                }
                Paint paint = ovm.e;
                paint.setAlpha(i);
                canvas.drawLine(f2, height, f2, height + f4, paint);
                if (i3 == intValue) {
                    break;
                }
                i3++;
                ovm = this;
                i2 = i2;
                f3 = 1.0f;
            }
            f = 1.0f;
        } else {
            f = 1.0f;
        }
        if (interpolation < f) {
            view.invalidate();
        }
    }
}
