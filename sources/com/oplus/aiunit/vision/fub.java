package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: LoadingStateDrawer.kt */
/* loaded from: classes10.dex */
public final class fub extends jw1 {
    public final float g = 0.3f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fub(long j, View view) {
        super(j, view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.oplus.aiunit.vision.jw1
    public final void a(Canvas canvas, RectF rectF) {
        fub fub = this;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        Pair<Integer, Float> b = fub.b(rectF);
        int intValue = b.component1().intValue();
        float floatValue = b.component2().floatValue();
        float currentTimeMillis = ((float) ((System.currentTimeMillis() - fub.b) % 1500)) / ((float) 1500);
        View view = fub.f6068a;
        float f = fub.c;
        float height = (((float) view.getHeight()) / 2.0f) - (f / 2.0f);
        if (intValue >= 0) {
            int i = 0;
            while (true) {
                float f2 = (float) i;
                float f3 = (fub.f * f2) + floatValue;
                float f4 = (float) intValue;
                float f5 = fub.g;
                Paint paint = fub.e;
                paint.setAlpha(RangesKt.coerceIn((int) ((Math.sin(((double) (RangesKt.coerceIn((((((f4 * f5) + f2) / (((((float) 2) * f5) + ((float) 1)) * f4)) - currentTimeMillis) % 1.0f) / f5, -1.0f, 1.0f) - 0.5f)) * 3.141592653589793d) + ((double) 1)) * ((double) 127.5f)), 0, 255));
                canvas.drawLine(f3, height, f3, height + f, paint);
                if (i == intValue) {
                    break;
                }
                i++;
                fub = this;
                floatValue = floatValue;
            }
        }
        view.invalidate();
    }
}
