package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.util.Size;
import android.view.animation.PathInterpolator;
import com.oplus.aiunit.vision.wp4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransitionVM.kt */
/* loaded from: classes10.dex */
public final class tvm extends ea6 {
    public final tj1 d = new tj1(new xx0(0, 0, new Integer[]{Integer.valueOf(wp4.d.f11805a), Integer.valueOf(wp4.d.b)}, null, null, null, null, 0.0f, 0.0f, 0, 1019));
    public final v5m e;

    public tvm(Rect rect, Rect rect2, Size size) {
        Rect rect3;
        float f;
        int i;
        int i2;
        PathInterpolator pathInterpolator = this.c;
        Rect[] rectArr = new Rect[2];
        rectArr[0] = rect;
        int width = size.getWidth();
        int height = size.getHeight();
        Intrinsics.checkNotNullParameter(rect2, "limitDisplayRect");
        if (rect2.isEmpty()) {
            kg8.P("EditingTransitionMaker", null, y96.INSTANCE, 2);
            rect3 = new Rect();
        } else if (width * height <= 0) {
            kg8.P("EditingTransitionMaker", null, new z96(width, height), 2);
            rect3 = new Rect();
        } else {
            int width2 = rect2.width();
            int height2 = rect2.height();
            float f2 = (float) width;
            float f3 = (float) height;
            float f4 = (float) width2;
            float f5 = (float) height2;
            float j = oya.j(f2, f3, f4, f5, 2);
            if (j <= 0.0f) {
                kg8.P("EditingTransitionMaker", null, new da6(j), 2);
                rect3 = new Rect();
            } else {
                float f6 = f2 * j;
                float f7 = f3 * j;
                float min = Math.min(wp4.d.d, f4);
                float min2 = Math.min(wp4.d.e, f5);
                float f8 = min * f7;
                float f9 = f6 * min2;
                if (f8 > f9 && f6 < min) {
                    f = min / f6;
                    kg8.i("EditingTransitionMaker", new ba6(f), 2);
                } else if (f8 >= f9 || f7 >= min2) {
                    f = 1.0f;
                } else {
                    f = min2 / f7;
                    kg8.i("EditingTransitionMaker", new ca6(f), 2);
                }
                int i3 = (int) (f6 * f);
                int i4 = (int) (f7 * f);
                if (i4 > height2) {
                    i = rect2.top + (i4 >> 1);
                } else {
                    i = rect2.centerY();
                }
                if (i3 > width2) {
                    i2 = rect2.left + (i3 >> 1);
                } else {
                    i2 = rect2.centerX();
                }
                int i5 = i3 >> 1;
                int i6 = i4 >> 1;
                Rect rect4 = new Rect(i2 - i5, i - i6, i2 + i5, i + i6);
                kg8.i("EditingTransitionMaker", new aa6(rect2, width, height, rect4), 2);
                rect3 = rect4;
            }
        }
        rectArr[1] = rect3;
        this.e = new v5m(new xx0(333, 0, rectArr, null, pathInterpolator, null, null, 0.0f, 0.0f, 0, 1000));
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final tj1 a() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.ea6
    public final v5m d() {
        return this.e;
    }
}
