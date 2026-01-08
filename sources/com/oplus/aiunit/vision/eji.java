package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.model.layer.a;

/* compiled from: RectangleShape.java */
/* loaded from: classes.dex */
public final class eji implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3713a;
    public final ww0<PointF, PointF> b;
    public final ww0<PointF, PointF> c;
    public final uv0 d;
    public final boolean e;

    public eji(String str, ww0 ww0, dw0 dw0, uv0 uv0, boolean z) {
        this.f3713a = str;
        this.b = ww0;
        this.c = dw0;
        this.d = uv0;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new cji(g1c, aVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
