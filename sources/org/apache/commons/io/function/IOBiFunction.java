package org.apache.commons.io.function;

import java.util.Objects;
import java.util.function.BiFunction;
import org.apache.commons.io.function.IOBiFunction;
import org.apache.commons.io.function.IOFunction;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOBiFunction<T, U, R> {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$andThen$0(IOFunction iOFunction, Object obj, Object obj2) {
        return iOFunction.apply(apply(obj, obj2));
    }

    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$asBiFunction$1(Object obj, Object obj2) {
        return Uncheck.apply(this, obj, obj2);
    }

    default <V> IOBiFunction<T, U, V> andThen(IOFunction<? super R, ? extends V> iOFunction) {
        Objects.requireNonNull(iOFunction);
        return new IOBiFunction(iOFunction) { // from class: com.oplus.aiunit.vision.lea
            public final /* synthetic */ IOFunction b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOBiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOBiFunction.this.lambda$andThen$0(this.b, obj, obj2);
            }
        };
    }

    R apply(T t, U u);

    default BiFunction<T, U, R> asBiFunction() {
        return new BiFunction() { // from class: com.oplus.aiunit.vision.kea
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOBiFunction.this.lambda$asBiFunction$1(obj, obj2);
            }
        };
    }
}
