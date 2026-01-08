package org.apache.commons.io.function;

import com.oplus.aiunit.vision.uea;
import com.oplus.aiunit.vision.yw7;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.apache.commons.io.function.IOConsumer;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOConsumer<T> {
    public static final IOConsumer<?> NOOP_IO_CONSUMER = new yw7(1);

    static <T> void forAll(IOConsumer<T> iOConsumer, Iterable<T> iterable) {
        IOStreams.forAll(IOStreams.of(iterable), iOConsumer);
    }

    static <T> void forEach(Iterable<T> iterable, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(IOStreams.of(iterable), iOConsumer);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$1(IOConsumer iOConsumer, Object obj) {
        accept(obj);
        iOConsumer.accept(obj);
    }

    /* access modifiers changed from: private */
    /* synthetic */ default void lambda$asConsumer$2(Object obj) {
        Uncheck.accept(this, obj);
    }

    static <T> IOConsumer<T> noop() {
        return (IOConsumer<T>) NOOP_IO_CONSUMER;
    }

    void accept(T t);

    default IOConsumer<T> andThen(IOConsumer<? super T> iOConsumer) {
        Objects.requireNonNull(iOConsumer, TtmlNode.RUBY_AFTER);
        return new IOConsumer(iOConsumer) { // from class: com.oplus.aiunit.vision.tea
            public final /* synthetic */ IOConsumer b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                IOConsumer.this.lambda$andThen$1(this.b, obj);
            }
        };
    }

    default Consumer<T> asConsumer() {
        return new Consumer() { // from class: com.oplus.aiunit.vision.sea
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                IOConsumer.this.lambda$asConsumer$2(obj);
            }
        };
    }

    static <T> void forAll(IOConsumer<T> iOConsumer, Stream<T> stream) {
        IOStreams.forAll(stream, iOConsumer, new uea());
    }

    static <T> void forEach(Stream<T> stream, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(stream, iOConsumer);
    }

    @SafeVarargs
    static <T> void forAll(IOConsumer<T> iOConsumer, T... tArr) {
        IOStreams.forAll(IOStreams.of(tArr), iOConsumer);
    }

    static <T> void forEach(T[] tArr, IOConsumer<T> iOConsumer) {
        IOStreams.forEach(IOStreams.of(tArr), iOConsumer);
    }

    /* access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(Object obj) {
    }
}
