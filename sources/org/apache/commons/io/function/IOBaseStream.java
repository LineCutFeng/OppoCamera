package org.apache.commons.io.function;

import com.oplus.aiunit.vision.g31;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Spliterator;
import java.util.stream.BaseStream;
import org.apache.commons.io.function.IOBaseStream;

/* loaded from: classes3.dex */
public interface IOBaseStream<T, S extends IOBaseStream<T, S, B>, B extends BaseStream<T, B>> extends Closeable {
    default BaseStream<T, B> asBaseStream() {
        return new UncheckedIOBaseStream(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    default void close() {
        unwrap().close();
    }

    default boolean isParallel() {
        return unwrap().isParallel();
    }

    default IOIterator<T> iterator() {
        return IOIteratorAdapter.adapt((Iterator) unwrap().iterator());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: org.apache.commons.io.function.IOBaseStream<T, S extends org.apache.commons.io.function.IOBaseStream<T, S, B>, B extends java.util.stream.BaseStream<T, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    default S onClose(IORunnable iORunnable) {
        return (S) wrap(unwrap().onClose(new g31(iORunnable, 10)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: org.apache.commons.io.function.IOBaseStream<T, S extends org.apache.commons.io.function.IOBaseStream<T, S, B>, B extends java.util.stream.BaseStream<T, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    default S parallel() {
        if (isParallel()) {
            return this;
        }
        return (S) wrap(unwrap().parallel());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: org.apache.commons.io.function.IOBaseStream<T, S extends org.apache.commons.io.function.IOBaseStream<T, S, B>, B extends java.util.stream.BaseStream<T, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    default S sequential() {
        if (isParallel()) {
            return (S) wrap(unwrap().sequential());
        }
        return this;
    }

    default IOSpliterator<T> spliterator() {
        return IOSpliteratorAdapter.adapt((Spliterator) unwrap().spliterator());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: org.apache.commons.io.function.IOBaseStream<T, S extends org.apache.commons.io.function.IOBaseStream<T, S, B>, B extends java.util.stream.BaseStream<T, B>> */
    /* JADX WARN: Multi-variable type inference failed */
    default S unordered() {
        return (S) wrap(unwrap().unordered());
    }

    B unwrap();

    S wrap(B b);
}
