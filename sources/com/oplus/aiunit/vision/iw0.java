package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* loaded from: classes7.dex */
public final class iw0 implements uw0<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    public final tv0 f5651a;
    public final tv0 b;

    public iw0(tv0 tv0, tv0 tv02) {
        this.f5651a = tv0;
        this.b = tv02;
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final pq1<PointF, PointF> a() {
        return new a4l((d38) this.f5651a.a(), (d38) this.b.a());
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final List<efb<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final boolean isStatic() {
        if (!this.f5651a.isStatic() || !this.b.isStatic()) {
            return false;
        }
        return true;
    }
}
