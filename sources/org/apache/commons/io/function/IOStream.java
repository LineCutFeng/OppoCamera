package org.apache.commons.io.function;

import com.oplus.aiunit.vision.gdc;
import com.oplus.aiunit.vision.h5l;
import com.oplus.aiunit.vision.hfa;
import com.oplus.aiunit.vision.l3o;
import com.oplus.aiunit.vision.mwi;
import com.oplus.aiunit.vision.um9;
import com.oplus.aiunit.vision.w0b;
import com.oplus.aiunit.vision.yai;
import com.oplus.aiunit.vision.ze0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collector;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.commons.io.IOExceptionList;
import org.apache.commons.io.function.Erase;
import org.apache.commons.io.function.IOBiConsumer;
import org.apache.commons.io.function.IOBiFunction;
import org.apache.commons.io.function.IOBinaryOperator;
import org.apache.commons.io.function.IOComparator;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOPredicate;
import org.apache.commons.io.function.IOStream;
import org.apache.commons.io.function.IOSupplier;

/* loaded from: classes3.dex */
public interface IOStream<T> extends IOBaseStream<T, IOStream<T>, Stream<T>> {
    static <T> IOStream<T> adapt(Stream<T> stream) {
        return IOStreamAdapter.adapt(stream);
    }

    static <T> IOStream<T> empty() {
        return IOStreamAdapter.adapt(Stream.empty());
    }

    static <T> IOStream<T> iterate(final T t, final IOUnaryOperator<T> iOUnaryOperator) {
        Objects.requireNonNull(iOUnaryOperator);
        return adapt(StreamSupport.stream(Spliterators.spliteratorUnknownSize(new Iterator<T>() { // from class: org.apache.commons.io.function.IOStream.1
            T t = (T) IOStreams.NONE;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return true;
            }

            @Override // java.util.Iterator
            public T next() {
                T t2;
                try {
                    T t3 = this.t;
                    if (t3 == IOStreams.NONE) {
                        t2 = (T) t;
                    } else {
                        t2 = iOUnaryOperator.apply(t3);
                    }
                    this.t = t2;
                    return t2;
                } catch (IOException e) {
                    NoSuchElementException noSuchElementException = new NoSuchElementException();
                    noSuchElementException.initCause(e);
                    throw noSuchElementException;
                }
            }
        }, 1040), false));
    }

    static /* synthetic */ Stream lambda$flatMap$6(IOFunction iOFunction, Object obj) {
        return ((IOStream) Erase.apply(iOFunction, obj)).unwrap();
    }

    static /* synthetic */ DoubleStream lambda$flatMapToDouble$7(IOFunction iOFunction, Object obj) {
        return (DoubleStream) Erase.apply(iOFunction, obj);
    }

    static /* synthetic */ IntStream lambda$flatMapToInt$8(IOFunction iOFunction, Object obj) {
        return (IntStream) Erase.apply(iOFunction, obj);
    }

    static /* synthetic */ LongStream lambda$flatMapToLong$9(IOFunction iOFunction, Object obj) {
        return (LongStream) Erase.apply(iOFunction, obj);
    }

    static /* synthetic */ void lambda$forAll$11(IOConsumer iOConsumer, AtomicReference atomicReference, BiFunction biFunction, AtomicInteger atomicInteger, Object obj) {
        try {
            iOConsumer.accept(obj);
        } catch (IOException e) {
            if (atomicReference.get() == null) {
                atomicReference.set(new ArrayList());
            }
            if (biFunction != null) {
                ((List) atomicReference.get()).add((IOException) biFunction.apply(Integer.valueOf(atomicInteger.get()), e));
            }
        }
        atomicInteger.incrementAndGet();
    }

    static <T> IOStream<T> of(Iterable<T> iterable) {
        return iterable == null ? empty() : adapt(StreamSupport.stream(iterable.spliterator(), false));
    }

    default boolean allMatch(IOPredicate<? super T> iOPredicate) {
        return unwrap().allMatch(new yai(iOPredicate, 2));
    }

    default boolean anyMatch(IOPredicate<? super T> iOPredicate) {
        return unwrap().anyMatch(new Predicate() { // from class: com.oplus.aiunit.vision.dfa
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Erase.test(IOPredicate.this, obj);
            }
        });
    }

    default <R, A> R collect(Collector<? super T, A, R> collector) {
        return (R) unwrap().collect(collector);
    }

    default long count() {
        return unwrap().count();
    }

    default IOStream<T> distinct() {
        return adapt(unwrap().distinct());
    }

    default IOStream<T> filter(IOPredicate<? super T> iOPredicate) {
        return adapt(unwrap().filter(new mwi(iOPredicate, 2)));
    }

    default Optional<T> findAny() {
        return unwrap().findAny();
    }

    default Optional<T> findFirst() {
        return unwrap().findFirst();
    }

    default <R> IOStream<R> flatMap(IOFunction<? super T, ? extends IOStream<? extends R>> iOFunction) {
        return adapt(unwrap().flatMap(new ze0(iOFunction, 2)));
    }

    default DoubleStream flatMapToDouble(IOFunction<? super T, ? extends DoubleStream> iOFunction) {
        return unwrap().flatMapToDouble(new Function() { // from class: com.oplus.aiunit.vision.ifa
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return IOStream.lambda$flatMapToDouble$7(IOFunction.this, obj);
            }
        });
    }

    default IntStream flatMapToInt(IOFunction<? super T, ? extends IntStream> iOFunction) {
        return unwrap().flatMapToInt(new l3o(iOFunction, 1));
    }

    default LongStream flatMapToLong(IOFunction<? super T, ? extends LongStream> iOFunction) {
        return unwrap().flatMapToLong(new gdc(iOFunction, 1));
    }

    default void forAll(IOConsumer<T> iOConsumer) {
        forAll(iOConsumer, new hfa());
    }

    default void forEach(IOConsumer<? super T> iOConsumer) {
        unwrap().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.nfa
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Erase.accept(IOConsumer.this, obj);
            }
        });
    }

    default void forEachOrdered(IOConsumer<? super T> iOConsumer) {
        unwrap().forEachOrdered(new w0b(iOConsumer, 2));
    }

    default IOStream<T> limit(long j) {
        return adapt(unwrap().limit(j));
    }

    default <R> IOStream<R> map(IOFunction<? super T, ? extends R> iOFunction) {
        return adapt(unwrap().map(new um9(iOFunction, 1)));
    }

    default DoubleStream mapToDouble(ToDoubleFunction<? super T> toDoubleFunction) {
        return unwrap().mapToDouble(toDoubleFunction);
    }

    default IntStream mapToInt(ToIntFunction<? super T> toIntFunction) {
        return unwrap().mapToInt(toIntFunction);
    }

    default LongStream mapToLong(ToLongFunction<? super T> toLongFunction) {
        return unwrap().mapToLong(toLongFunction);
    }

    default Optional<T> max(IOComparator<? super T> iOComparator) {
        return unwrap().max(new Comparator() { // from class: com.oplus.aiunit.vision.kfa
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Erase.compare(IOComparator.this, obj, obj2);
            }
        });
    }

    default Optional<T> min(IOComparator<? super T> iOComparator) {
        return unwrap().min(new Comparator() { // from class: com.oplus.aiunit.vision.ffa
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Erase.compare(IOComparator.this, obj, obj2);
            }
        });
    }

    default boolean noneMatch(IOPredicate<? super T> iOPredicate) {
        return unwrap().noneMatch(new h5l(iOPredicate, 5));
    }

    default IOStream<T> peek(IOConsumer<? super T> iOConsumer) {
        return adapt(unwrap().peek(new Consumer() { // from class: com.oplus.aiunit.vision.gfa
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Erase.accept(IOConsumer.this, obj);
            }
        }));
    }

    default Optional<T> reduce(IOBinaryOperator<T> iOBinaryOperator) {
        return unwrap().reduce(new BinaryOperator() { // from class: com.oplus.aiunit.vision.jfa
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Erase.apply(IOBinaryOperator.this, obj, obj2);
            }
        });
    }

    default IOStream<T> skip(long j) {
        return adapt(unwrap().skip(j));
    }

    default IOStream<T> sorted() {
        return adapt(unwrap().sorted());
    }

    default Object[] toArray() {
        return unwrap().toArray();
    }

    @SafeVarargs
    static <T> IOStream<T> of(T... tArr) {
        return (tArr == null || tArr.length == 0) ? empty() : adapt(Arrays.stream(tArr));
    }

    default <R> R collect(IOSupplier<R> iOSupplier, IOBiConsumer<R, ? super T> iOBiConsumer, IOBiConsumer<R, R> iOBiConsumer2) {
        return (R) unwrap().collect(new Supplier() { // from class: com.oplus.aiunit.vision.rfa
            @Override // java.util.function.Supplier
            public final Object get() {
                return Erase.get(IOSupplier.this);
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.sfa
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Erase.accept(IOBiConsumer.this, obj, obj2);
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.efa
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Erase.accept(IOBiConsumer.this, obj, obj2);
            }
        });
    }

    default void forAll(IOConsumer<T> iOConsumer, BiFunction<Integer, IOException, IOException> biFunction) {
        AtomicReference atomicReference = new AtomicReference();
        AtomicInteger atomicInteger = new AtomicInteger();
        unwrap().forEach(new Consumer(atomicReference, biFunction, atomicInteger) { // from class: com.oplus.aiunit.vision.pfa
            public final /* synthetic */ AtomicReference b;
            public final /* synthetic */ BiFunction c;
            public final /* synthetic */ AtomicInteger d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IOStream.lambda$forAll$11(IOConsumer.this, this.b, this.c, this.d, obj);
            }
        });
        IOExceptionList.checkEmpty((List) atomicReference.get(), null);
    }

    default T reduce(T t, IOBinaryOperator<T> iOBinaryOperator) {
        return unwrap().reduce(t, new BinaryOperator() { // from class: com.oplus.aiunit.vision.ofa
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Erase.apply(IOBinaryOperator.this, obj, obj2);
            }
        });
    }

    default IOStream<T> sorted(IOComparator<? super T> iOComparator) {
        return adapt(unwrap().sorted(new Comparator() { // from class: com.oplus.aiunit.vision.qfa
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Erase.compare(IOComparator.this, obj, obj2);
            }
        }));
    }

    default <A> A[] toArray(IntFunction<A[]> intFunction) {
        return (A[]) unwrap().toArray(intFunction);
    }

    static <T> IOStream<T> of(T t) {
        return adapt(Stream.of(t));
    }

    default <U> U reduce(U u, IOBiFunction<U, ? super T, U> iOBiFunction, IOBinaryOperator<U> iOBinaryOperator) {
        return (U) unwrap().reduce(u, new BiFunction() { // from class: com.oplus.aiunit.vision.lfa
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Erase.apply(IOBiFunction.this, obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.mfa
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Erase.apply(IOBinaryOperator.this, obj, obj2);
            }
        });
    }

    static /* synthetic */ IOException lambda$forAll$10(Integer num, IOException iOException) {
        return iOException;
    }
}
