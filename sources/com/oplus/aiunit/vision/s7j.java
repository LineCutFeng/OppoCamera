package com.oplus.aiunit.vision;

import org.junit.runner.Description;

/* compiled from: Runner.java */
/* loaded from: classes3.dex */
public abstract class s7j {
    public abstract Description getDescription();

    public abstract void run(r7j r7j);

    public int testCount() {
        return getDescription().testCount();
    }
}
