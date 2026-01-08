package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: RectAnimator.kt */
/* loaded from: classes8.dex */
public class wii {

    /* renamed from: a  reason: collision with root package name */
    public float f11710a;
    public float b = 1.0f;
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF e = new RectF();
    public float f = 1.0f;
    public float g = 1.0f;
    public float h;
    public float i;
    public float j;

    public static void a(RectF rectF, RectF rectF2, float f, RectF rectF3) {
        Intrinsics.checkNotNullParameter(rectF, "start");
        Intrinsics.checkNotNullParameter(rectF2, "end");
        Intrinsics.checkNotNullParameter(rectF3, "outRect");
        float f2 = rectF.left;
        rectF3.left = kw5.a(rectF2.left, f2, f, f2);
        float f3 = rectF.top;
        rectF3.top = kw5.a(rectF2.top, f3, f, f3);
        float f4 = rectF.right;
        rectF3.right = kw5.a(rectF2.right, f4, f, f4);
        float f5 = rectF.bottom;
        rectF3.bottom = kw5.a(rectF2.bottom, f5, f, f5);
    }

    public void b(float f) {
        RectF rectF = this.c;
        RectF rectF2 = this.d;
        RectF rectF3 = this.e;
        a(rectF, rectF2, f, rectF3);
        this.f = rectF3.width() / RangesKt.coerceAtLeast(rectF.width(), 1.0f);
        this.g = rectF3.height() / RangesKt.coerceAtLeast(rectF.height(), 1.0f);
        float f2 = this.h;
        this.j = kw5.a(this.i, f2, f, f2);
    }

    public final void c(float f) {
        this.b = ((Number) tgc.f(Float.valueOf(f), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
    }

    public final void d(float f) {
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        this.f11710a = f;
        b(f);
    }
}
