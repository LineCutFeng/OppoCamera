package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.s9n;

/* compiled from: PathKeyframe.java */
/* loaded from: classes7.dex */
public final class mue extends efb<PointF> {
    @Nullable
    public Path q;
    public final efb<PointF> r;

    public mue(ky6 ky6, efb<PointF> efb) {
        super(ky6, efb.b, efb.c, efb.d, efb.e, efb.f, efb.g, efb.h);
        this.r = efb;
        d();
    }

    public final void d() {
        boolean z;
        T t;
        T t2 = this.c;
        T t3 = this.b;
        if (t2 == 0 || t3 == 0 || !((PointF) t3).equals(((PointF) t2).x, ((PointF) t2).y)) {
            z = false;
        } else {
            z = true;
        }
        if (t3 != 0 && (t = this.c) != 0 && !z) {
            PointF pointF = (PointF) t3;
            PointF pointF2 = (PointF) t;
            efb<PointF> efb = this.r;
            PointF pointF3 = efb.o;
            PointF pointF4 = efb.p;
            s9n.a aVar = s9n.f9815a;
            Path path = new Path();
            path.moveTo(pointF.x, pointF.y);
            if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
                path.lineTo(pointF2.x, pointF2.y);
            } else {
                float f = pointF.x;
                float f2 = pointF2.x;
                float f3 = pointF2.y;
                path.cubicTo(pointF3.x + f, pointF.y + pointF3.y, f2 + pointF4.x, f3 + pointF4.y, f2, f3);
            }
            this.q = path;
        }
    }
}
