package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeData.java */
/* loaded from: classes7.dex */
public final class c5k {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f2654a;
    public PointF b;
    public boolean c;

    public c5k(PointF pointF, boolean z, List<i05> list) {
        this.b = pointF;
        this.c = z;
        this.f2654a = new ArrayList(list);
    }

    public final void a(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        u4c.b(this.f2654a, sb, "closed=");
        return lg2.c(sb, this.c, '}');
    }

    public c5k() {
        this.f2654a = new ArrayList();
    }
}
