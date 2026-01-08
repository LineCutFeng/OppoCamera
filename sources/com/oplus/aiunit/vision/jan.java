package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class jan<K, A> extends pq1<K, A> {
    public final A i;

    public jan(a07<A> a07, @Nullable A a2) {
        super(Collections.emptyList());
        k(a07);
        this.i = a2;
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final float c() {
        return 1.0f;
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final A f() {
        a07<A> a07 = this.e;
        A a2 = this.i;
        float f = this.d;
        return a07.b(0.0f, 0.0f, a2, a2, f, f, f);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final A g(efb<K> efb, float f) {
        return f();
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final void i() {
        if (this.e != null) {
            super.i();
        }
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final void j(float f) {
        this.d = f;
    }
}
