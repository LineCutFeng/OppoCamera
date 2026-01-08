package com.oplus.aiunit.vision;

import com.oplus.anim.model.layer.a;

/* compiled from: ShapePath.java */
/* loaded from: classes7.dex */
public final class t5k implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f10221a;
    public final int b;
    public final gw0 c;
    public final boolean d;

    public t5k(String str, int i, gw0 gw0, boolean z) {
        this.f10221a = str;
        this.b = i;
        this.c = gw0;
        this.d = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new a5k(az6, aVar, this);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapePath{name=");
        sb.append(this.f10221a);
        sb.append(", index=");
        return kj1.a(sb, this.b, '}');
    }
}
