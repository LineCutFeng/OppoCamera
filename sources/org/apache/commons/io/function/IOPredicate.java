package org.apache.commons.io.function;

import com.oplus.aiunit.vision.cfa;
import com.oplus.aiunit.vision.db2;
import com.oplus.aiunit.vision.tnk;
import com.oplus.aiunit.vision.u54;
import com.oplus.aiunit.vision.unk;
import java.util.Objects;
import java.util.function.Predicate;
import org.apache.commons.io.function.IOPredicate;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOPredicate<T> {
    static <T> IOPredicate<T> alwaysFalse() {
        return (IOPredicate<T>) Constants.IO_PREDICATE_FALSE;
    }

    static <T> IOPredicate<T> alwaysTrue() {
        return (IOPredicate<T>) Constants.IO_PREDICATE_TRUE;
    }

    static <T> IOPredicate<T> isEqual(Object obj) {
        if (obj == null) {
            return new cfa();
        }
        return new tnk(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$and$1(IOPredicate iOPredicate, Object obj) {
        if (!test(obj) || !iOPredicate.test(obj)) {
            return false;
        }
        return true;
    }

    /* synthetic */ default boolean lambda$asPredicate$2(Object obj) {
        return Uncheck.test(this, obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$negate$3(Object obj) {
        return !test(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default boolean lambda$or$4(IOPredicate iOPredicate, Object obj) {
        if (test(obj) || iOPredicate.test(obj)) {
            return true;
        }
        return false;
    }

    default IOPredicate<T> and(IOPredicate<? super T> iOPredicate) {
        Objects.requireNonNull(iOPredicate);
        return new db2(this, iOPredicate);
    }

    default Predicate<T> asPredicate() {
        return new Predicate() { // from class: com.oplus.aiunit.vision.bfa
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return IOPredicate.this.lambda$asPredicate$2(obj);
            }
        };
    }

    default IOPredicate<T> negate() {
        return new unk(this);
    }

    default IOPredicate<T> or(IOPredicate<? super T> iOPredicate) {
        Objects.requireNonNull(iOPredicate);
        return new u54(this, iOPredicate);
    }

    boolean test(T t);
}
