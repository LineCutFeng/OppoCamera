package com.oplus.aiunit.vision;

import com.oplus.anim.model.layer.a;
import java.util.Arrays;
import java.util.List;

/* compiled from: ShapeGroup.java */
/* loaded from: classes7.dex */
public final class k5k implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6161a;
    public final List<xs4> b;
    public final boolean c;

    public k5k(String str, List<xs4> list, boolean z) {
        this.f6161a = str;
        this.b = list;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new ms4(az6, aVar, this, ky6);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f6161a + "' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}
