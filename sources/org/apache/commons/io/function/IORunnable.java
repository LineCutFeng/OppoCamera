package org.apache.commons.io.function;

import com.oplus.aiunit.vision.b21;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IORunnable {
    /* synthetic */ default void lambda$asRunnable$0() {
        Uncheck.run(this);
    }

    static IORunnable noop() {
        return Constants.IO_RUNNABLE;
    }

    default Runnable asRunnable() {
        return new b21(this, 9);
    }

    void run();
}
