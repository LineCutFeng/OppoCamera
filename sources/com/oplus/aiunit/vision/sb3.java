package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.airbnb.lottie.model.layer.a;

/* compiled from: CircleShape.java */
/* loaded from: classes.dex */
public final class sb3 implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9832a;
    public final ww0<PointF, PointF> b;
    public final dw0 c;
    public final boolean d;
    public final boolean e;

    public sb3(String str, ww0<PointF, PointF> ww0, dw0 dw0, boolean z, boolean z2) {
        this.f9832a = str;
        this.b = ww0;
        this.c = dw0;
        this.d = z;
        this.e = z2;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new x57(g1c, aVar, this);
    }
}
