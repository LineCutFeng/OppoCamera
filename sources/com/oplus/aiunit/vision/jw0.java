package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: AnimatableSplitDimensionPathValue.java */
/* loaded from: classes.dex */
public final class jw0 implements ww0<PointF, PointF> {

    /* renamed from: a  reason: collision with root package name */
    public final uv0 f6067a;
    public final uv0 b;

    public jw0(uv0 uv0, uv0 uv02) {
        this.f6067a = uv0;
        this.b = uv02;
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final oq1<PointF, PointF> a() {
        return new b4l((e38) this.f6067a.a(), (e38) this.b.a());
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final List<ffb<PointF>> b() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }

    @Override // com.oplus.aiunit.vision.ww0
    public final boolean isStatic() {
        if (!this.f6067a.isStatic() || !this.b.isStatic()) {
            return false;
        }
        return true;
    }
}
