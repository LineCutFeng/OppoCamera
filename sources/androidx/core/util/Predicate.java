package androidx.core.util;

import android.annotation.SuppressLint;
import androidx.core.util.Predicate;
import com.oplus.aiunit.vision.fmh;
import java.util.Objects;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public interface Predicate<T> {
    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> isEqual(@SuppressLint({"MissingNullability"}) Object obj) {
        if (obj == null) {
            return new fmh();
        }
        return new Predicate(obj) { // from class: com.oplus.aiunit.vision.gmh

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Object f4656a;

            {
                this.f4656a = r1;
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj2) {
                return this.f4656a.equals(obj2);
            }
        };
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default boolean lambda$and$0(Predicate predicate, Object obj) {
        if (!test(obj) || !predicate.test(obj)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default boolean lambda$negate$1(Object obj) {
        return !test(obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default boolean lambda$or$2(Predicate predicate, Object obj) {
        if (test(obj) || predicate.test(obj)) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Type inference failed for r0v1. Raw type applied. Possible types: androidx.core.util.Predicate<? super T>, androidx.core.util.Predicate<T> */
    @SuppressLint({"MissingNullability"})
    static <T> Predicate<T> not(@SuppressLint({"MissingNullability"}) Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return (Predicate<? super T>) predicate.negate();
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> and(@SuppressLint({"MissingNullability"}) Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate(predicate) { // from class: com.oplus.aiunit.vision.hmh
            public final /* synthetic */ Predicate b;

            {
                this.b = r2;
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.this.lambda$and$0(this.b, obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> negate() {
        return new Predicate() { // from class: com.oplus.aiunit.vision.imh
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.this.lambda$negate$1(obj);
            }
        };
    }

    @SuppressLint({"MissingNullability"})
    default Predicate<T> or(@SuppressLint({"MissingNullability"}) Predicate<? super T> predicate) {
        Objects.requireNonNull(predicate);
        return new Predicate(predicate) { // from class: com.oplus.aiunit.vision.emh
            public final /* synthetic */ Predicate b;

            {
                this.b = r2;
            }

            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return Predicate.this.lambda$or$2(this.b, obj);
            }
        };
    }

    boolean test(T t);
}
