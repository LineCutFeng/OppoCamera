package org.apache.commons.io.function;

import com.oplus.aiunit.vision.xac;
import java.util.function.Supplier;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOSupplier<T> {
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$asSupplier$0() {
        return Uncheck.get(this);
    }

    default Supplier<T> asSupplier() {
        return new xac(this, 1);
    }

    T get();
}
