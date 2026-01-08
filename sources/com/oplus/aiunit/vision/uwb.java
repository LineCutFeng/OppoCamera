package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.l62;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LocalMediaXqipResourceKey.kt */
/* loaded from: classes9.dex */
public final class uwb extends sxi {

    /* renamed from: a  reason: collision with root package name */
    public final String f11003a;
    public final int b;
    public final qwb c;
    public final abb d;

    public uwb() {
        this("default", -1, null);
    }

    public uwb(String str, int i, qwb qwb) {
        abb abb;
        Intrinsics.checkNotNullParameter(str, "uniqueScopeToken");
        this.f11003a = str;
        this.b = i;
        this.c = qwb;
        if (qwb != null) {
            int i2 = qwb.e0;
            long a2 = l62.c.a(qwb.p(), qwb.x(), qwb.z(), "");
            g5a.g.K.getClass();
            abb = new abb(g5a.g.a.d, i2, a2, -1, -1);
        } else {
            abb = null;
        }
        this.d = abb;
    }
}
