package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.layer.a;
import java.util.Arrays;
import java.util.List;

/* compiled from: ShapeGroup.java */
/* loaded from: classes.dex */
public final class l5k implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6628a;
    public final List<ys4> b;
    public final boolean c;

    public l5k(String str, List<ys4> list, boolean z) {
        this.f6628a = str;
        this.b = list;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new ns4(g1c, aVar, this);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f6628a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
