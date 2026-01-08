package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.model.layer.a;

/* compiled from: RectangleShape.java */
/* loaded from: classes7.dex */
public final class dji implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f3306a;
    public final uw0<PointF, PointF> b;
    public final uw0<PointF, PointF> c;
    public final tv0 d;
    public final boolean e;

    public dji(String str, uw0 uw0, cw0 cw0, tv0 tv0, boolean z) {
        this.f3306a = str;
        this.b = uw0;
        this.c = cw0;
        this.d = tv0;
        this.e = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new bji(az6, aVar, this);
    }

    public final String toString() {
        return "RectangleShape{position=" + this.b + ", size=" + this.c + '}';
    }
}
