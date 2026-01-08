package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class kan<K, A> extends oq1<K, A> {
    public final A i;

    public kan(r1c<A> r1c, @Nullable A a2) {
        super(Collections.emptyList());
        k(r1c);
        this.i = a2;
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final float c() {
        return 1.0f;
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final A f() {
        r1c<A> r1c = this.e;
        A a2 = this.i;
        return (A) r1c.a(a2, a2);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final A g(ffb<K> ffb, float f) {
        return f();
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final void i() {
        if (this.e != null) {
            super.i();
        }
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final void j(float f) {
        this.d = f;
    }
}
