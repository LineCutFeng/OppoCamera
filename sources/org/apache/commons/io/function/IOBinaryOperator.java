package org.apache.commons.io.function;

import java.util.Objects;
import java.util.function.BinaryOperator;
import org.apache.commons.io.function.IOBinaryOperator;
import org.apache.commons.io.function.IOComparator;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOBinaryOperator<T> extends IOBiFunction<T, T, T> {
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$asBinaryOperator$2(Object obj, Object obj2) {
        return Uncheck.apply(this, obj, obj2);
    }

    /* access modifiers changed from: private */
    static /* synthetic */ Object lambda$maxBy$0(IOComparator iOComparator, Object obj, Object obj2) {
        if (iOComparator.compare(obj, obj2) >= 0) {
            return obj;
        }
        return obj2;
    }

    /* access modifiers changed from: private */
    static /* synthetic */ Object lambda$minBy$1(IOComparator iOComparator, Object obj, Object obj2) {
        if (iOComparator.compare(obj, obj2) <= 0) {
            return obj;
        }
        return obj2;
    }

    static <T> IOBinaryOperator<T> maxBy(IOComparator<? super T> iOComparator) {
        Objects.requireNonNull(iOComparator);
        return new IOBinaryOperator() { // from class: com.oplus.aiunit.vision.oea
            @Override // org.apache.commons.io.function.IOBiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOBinaryOperator.lambda$maxBy$0(IOComparator.this, obj, obj2);
            }
        };
    }

    static <T> IOBinaryOperator<T> minBy(IOComparator<? super T> iOComparator) {
        Objects.requireNonNull(iOComparator);
        return new IOBinaryOperator() { // from class: com.oplus.aiunit.vision.mea
            @Override // org.apache.commons.io.function.IOBiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOBinaryOperator.lambda$minBy$1(IOComparator.this, obj, obj2);
            }
        };
    }

    default BinaryOperator<T> asBinaryOperator() {
        return new BinaryOperator() { // from class: com.oplus.aiunit.vision.nea
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return IOBinaryOperator.this.lambda$asBinaryOperator$2(obj, obj2);
            }
        };
    }
}
