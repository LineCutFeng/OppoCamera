package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: GxAbsResource.kt */
/* loaded from: classes8.dex */
public abstract class bh9 implements uj9 {
    public final AtomicInteger c;

    public bh9(int i) {
        this.c = new AtomicInteger(i);
    }

    @Override // com.oplus.aiunit.vision.uj9
    public final boolean isValid() {
        if (u() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.uj9
    public final int u() {
        return this.c.get();
    }

    public final int z() {
        return this.c.getAndSet(0);
    }
}
