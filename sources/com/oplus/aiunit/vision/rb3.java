package com.oplus.aiunit.vision;

import android.graphics.PointF;
import com.oplus.anim.model.layer.a;

/* compiled from: CircleShape.java */
/* loaded from: classes7.dex */
public final class rb3 implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9354a;
    public final uw0<PointF, PointF> b;
    public final cw0 c;
    public final boolean d;
    public final boolean e;

    public rb3(String str, uw0<PointF, PointF> uw0, cw0 cw0, boolean z, boolean z2) {
        this.f9354a = str;
        this.b = uw0;
        this.c = cw0;
        this.d = z;
        this.e = z2;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new w57(az6, aVar, this);
    }
}
