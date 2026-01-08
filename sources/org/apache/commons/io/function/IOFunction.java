package org.apache.commons.io.function;

import com.oplus.aiunit.vision.bfc;
import com.oplus.aiunit.vision.c6d;
import com.oplus.aiunit.vision.kw2;
import com.oplus.aiunit.vision.n64;
import com.oplus.aiunit.vision.rw2;
import com.oplus.aiunit.vision.v5d;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOFunction;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOFunction<T, R> {
    static <T> IOFunction<T, T> identity() {
        return Constants.IO_FUNCTION_ID;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$0(Consumer consumer, Object obj) {
        consumer.accept(apply(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$andThen$1(Function function, Object obj) {
        return function.apply(apply(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$2(IOConsumer iOConsumer, Object obj) {
        iOConsumer.accept(apply(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$andThen$3(IOFunction iOFunction, Object obj) {
        return iOFunction.apply(apply(obj));
    }

    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$asFunction$4(Object obj) {
        return Uncheck.apply(this, obj);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: org.apache.commons.io.function.IOFunction<T, R> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$compose$5(Function function, Object obj) {
        return apply(function.apply(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: org.apache.commons.io.function.IOFunction<T, R> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$compose$6(IOFunction iOFunction, Object obj) {
        return apply(iOFunction.apply(obj));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: org.apache.commons.io.function.IOFunction<T, R> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$compose$7(IOSupplier iOSupplier) {
        return apply(iOSupplier.get());
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: org.apache.commons.io.function.IOFunction<T, R> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default Object lambda$compose$8(Supplier supplier) {
        return apply(supplier.get());
    }

    default IOConsumer<T> andThen(Consumer<? super R> consumer) {
        Objects.requireNonNull(consumer, TtmlNode.RUBY_AFTER);
        return new IOConsumer(consumer) { // from class: com.oplus.aiunit.vision.wea
            public final /* synthetic */ Consumer b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                IOFunction.this.lambda$andThen$0(this.b, obj);
            }
        };
    }

    R apply(T t);

    default Function<T, R> asFunction() {
        return new bfc(this, 2);
    }

    default <V> IOFunction<V, R> compose(Function<? super V, ? extends T> function) {
        Objects.requireNonNull(function, TtmlNode.RUBY_BEFORE);
        return new v5d(this, function);
    }

    default <V> IOFunction<T, V> andThen(Function<? super R, ? extends V> function) {
        Objects.requireNonNull(function, TtmlNode.RUBY_AFTER);
        return new kw2(this, function);
    }

    default <V> IOFunction<V, R> compose(IOFunction<? super V, ? extends T> iOFunction) {
        Objects.requireNonNull(iOFunction, TtmlNode.RUBY_BEFORE);
        return new n64(3, this, iOFunction);
    }

    default IOConsumer<T> andThen(IOConsumer<? super R> iOConsumer) {
        Objects.requireNonNull(iOConsumer, TtmlNode.RUBY_AFTER);
        return new IOConsumer(iOConsumer) { // from class: com.oplus.aiunit.vision.xea
            public final /* synthetic */ IOConsumer b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOConsumer
            public final void accept(Object obj) {
                IOFunction.this.lambda$andThen$2(this.b, obj);
            }
        };
    }

    default IOSupplier<R> compose(IOSupplier<? extends T> iOSupplier) {
        Objects.requireNonNull(iOSupplier, TtmlNode.RUBY_BEFORE);
        return new c6d(this, iOSupplier);
    }

    default <V> IOFunction<T, V> andThen(IOFunction<? super R, ? extends V> iOFunction) {
        Objects.requireNonNull(iOFunction, TtmlNode.RUBY_AFTER);
        return new rw2(this, iOFunction);
    }

    default IOSupplier<R> compose(Supplier<? extends T> supplier) {
        Objects.requireNonNull(supplier, TtmlNode.RUBY_BEFORE);
        return new IOSupplier(supplier) { // from class: com.oplus.aiunit.vision.vea
            public final /* synthetic */ Supplier b;

            {
                this.b = r2;
            }

            @Override // org.apache.commons.io.function.IOSupplier
            public final Object get() {
                return IOFunction.this.lambda$compose$8(this.b);
            }
        };
    }
}
