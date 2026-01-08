package org.apache.commons.io.function;

import java.util.function.IntSupplier;
import org.apache.commons.io.function.IOIntSupplier;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOIntSupplier {
    /* access modifiers changed from: private */
    /* synthetic */ default int lambda$asIntSupplier$0() {
        return Uncheck.getAsInt(this);
    }

    default IntSupplier asIntSupplier() {
        return new IntSupplier() { // from class: com.oplus.aiunit.vision.yea
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return IOIntSupplier.this.lambda$asIntSupplier$0();
            }
        };
    }

    int getAsInt();
}
