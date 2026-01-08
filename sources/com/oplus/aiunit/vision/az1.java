package com.oplus.aiunit.vision;

/* compiled from: BasicThreadDependentObject.java */
/* loaded from: classes9.dex */
public abstract class az1 {
    public final String p = getClass().getSimpleName();
    public final Thread q = Thread.currentThread();

    public final void a() {
        if (this.q != Thread.currentThread()) {
            throw new RuntimeException("Cross-thread access.");
        }
    }
}
