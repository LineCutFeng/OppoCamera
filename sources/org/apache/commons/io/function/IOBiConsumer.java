package org.apache.commons.io.function;

import com.oplus.aiunit.vision.y2e;
import java.util.Objects;
import java.util.function.BiConsumer;
import org.apache.commons.io.function.IOBiConsumer;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOBiConsumer<T, U> {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default void lambda$andThen$0(IOBiConsumer iOBiConsumer, Object obj, Object obj2) {
        accept(obj, obj2);
        iOBiConsumer.accept(obj, obj2);
    }

    /* synthetic */ default void lambda$asBiConsumer$1(Object obj, Object obj2) {
        Uncheck.accept(this, obj, obj2);
    }

    static <T, U> IOBiConsumer<T, U> noop() {
        return Constants.IO_BI_CONSUMER;
    }

    void accept(T t, U u);

    default IOBiConsumer<T, U> andThen(IOBiConsumer<? super T, ? super U> iOBiConsumer) {
        Objects.requireNonNull(iOBiConsumer);
        return new y2e(this, iOBiConsumer);
    }

    default BiConsumer<T, U> asBiConsumer() {
        return new BiConsumer() { // from class: com.oplus.aiunit.vision.jea
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                IOBiConsumer.this.lambda$asBiConsumer$1(obj, obj2);
            }
        };
    }
}
