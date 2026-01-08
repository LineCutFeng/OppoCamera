package org.apache.commons.io.function;

import java.util.function.LongSupplier;
import org.apache.commons.io.function.IOLongSupplier;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOLongSupplier {
    /* access modifiers changed from: private */
    /* synthetic */ default long lambda$asSupplier$0() {
        return Uncheck.getAsLong(this);
    }

    default LongSupplier asSupplier() {
        return new LongSupplier() { // from class: com.oplus.aiunit.vision.afa
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return IOLongSupplier.this.lambda$asSupplier$0();
            }
        };
    }

    long getAsLong();
}
