package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.layer.a;

/* compiled from: ShapePath.java */
/* loaded from: classes.dex */
public final class u5k implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f10654a;
    public final int b;
    public final hw0 c;
    public final boolean d;

    public u5k(String str, int i, hw0 hw0, boolean z) {
        this.f10654a = str;
        this.b = i;
        this.c = hw0;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new b5k(g1c, aVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f10654a);
        sb.append(", index=");
        return kj1.a(sb, this.b, '}');
    }
}
