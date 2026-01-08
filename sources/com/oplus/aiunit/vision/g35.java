package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Damper.kt */
/* loaded from: classes10.dex */
public final class g35 {

    /* renamed from: a  reason: collision with root package name */
    public final Function0<Float> f4401a;
    public final Function0<Float> b;
    public final Function0<Float> c;
    public final Function0<Boolean> d;
    public final Function0<Boolean> e;
    public final Function0<Boolean> f;
    public final Function0<Boolean> g;
    public final Function0<Boolean> h;
    public final Function0<Boolean> i;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;
    public float m = 1.0f;
    public float n = 1.0f;

    public g35(oy8 oy8, py8 py8, qy8 qy8, ry8 ry8, sy8 sy8, ty8 ty8, uy8 uy8, vy8 vy8, wy8 wy8) {
        Intrinsics.checkNotNullParameter(oy8, "overScrollDistance");
        Intrinsics.checkNotNullParameter(py8, "overZoomOutScale");
        Intrinsics.checkNotNullParameter(qy8, "overZoomInScale");
        Intrinsics.checkNotNullParameter(ry8, "isOverScrollLeftEnabled");
        Intrinsics.checkNotNullParameter(sy8, "isOverScrollTopEnabled");
        Intrinsics.checkNotNullParameter(ty8, "isOverScrollRightEnabled");
        Intrinsics.checkNotNullParameter(uy8, "isOverScrollBottomEnabled");
        Intrinsics.checkNotNullParameter(vy8, "isScrollDampingEnabled");
        Intrinsics.checkNotNullParameter(wy8, "isScaleDampingEnabled");
        this.f4401a = oy8;
        this.b = py8;
        this.c = qy8;
        this.d = ry8;
        this.e = sy8;
        this.f = ty8;
        this.g = uy8;
        this.h = vy8;
        this.i = wy8;
    }
}
