package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeData.java */
/* loaded from: classes.dex */
public final class d5k {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3122a;
    public PointF b;
    public boolean c;

    public d5k(PointF pointF, boolean z, List<j05> list) {
        this.b = pointF;
        this.c = z;
        this.f3122a = new ArrayList(list);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        u4c.b(this.f3122a, sb, "closed=");
        return lg2.c(sb, this.c, '}');
    }

    public d5k() {
        this.f3122a = new ArrayList();
    }
}
