package org.apache.commons.io.function;

import com.oplus.aiunit.vision.v83;
import java.util.function.UnaryOperator;
import org.apache.commons.io.function.IOUnaryOperator;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOUnaryOperator<T> extends IOFunction<T, T> {
    static <T> IOUnaryOperator<T> identity() {
        return new v83();
    }

    /* synthetic */ default Object lambda$asUnaryOperator$1(Object obj) {
        return Uncheck.apply(this, obj);
    }

    default UnaryOperator<T> asUnaryOperator() {
        return new UnaryOperator() { // from class: com.oplus.aiunit.vision.tfa
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IOUnaryOperator.this.lambda$asUnaryOperator$1(obj);
            }
        };
    }

    static /* synthetic */ Object lambda$identity$0(Object obj) {
        return obj;
    }
}
