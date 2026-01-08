package org.apache.commons.io.function;

import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.Objects;
import java.util.Spliterator;

/* loaded from: classes3.dex */
public interface IOSpliterator<T> {
    static <E> IOSpliterator<E> adapt(Spliterator<E> spliterator) {
        return IOSpliteratorAdapter.adapt((Spliterator) spliterator);
    }

    default Spliterator<T> asSpliterator() {
        return new UncheckedIOSpliterator(this);
    }

    default int characteristics() {
        return unwrap().characteristics();
    }

    default long estimateSize() {
        return unwrap().estimateSize();
    }

    default void forEachRemaining(IOConsumer<? super T> iOConsumer) {
        do {
        } while (tryAdvance(iOConsumer));
    }

    default IOComparator<? super T> getComparator() {
        return (IOComparator) unwrap().getComparator();
    }

    default long getExactSizeIfKnown() {
        return unwrap().getExactSizeIfKnown();
    }

    default boolean hasCharacteristics(int i) {
        return unwrap().hasCharacteristics(i);
    }

    default boolean tryAdvance(IOConsumer<? super T> iOConsumer) {
        Spliterator<T> unwrap = unwrap();
        Objects.requireNonNull(iOConsumer, TrackHelper.KEY_ACTION_NAME);
        return unwrap.tryAdvance(iOConsumer.asConsumer());
    }

    default IOSpliterator<T> trySplit() {
        return adapt(unwrap().trySplit());
    }

    Spliterator<T> unwrap();
}
