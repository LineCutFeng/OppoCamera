package org.apache.commons.io.function;

import com.oplus.aiunit.vision.t6d;
import java.util.Objects;

@FunctionalInterface
/* loaded from: classes3.dex */
public interface IOTriConsumer<T, U, V> {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$0(IOTriConsumer iOTriConsumer, Object obj, Object obj2, Object obj3) {
        accept(obj, obj2, obj3);
        iOTriConsumer.accept(obj, obj2, obj3);
    }

    static <T, U, V> IOTriConsumer<T, U, V> noop() {
        return Constants.IO_TRI_CONSUMER;
    }

    void accept(T t, U u, V v);

    default IOTriConsumer<T, U, V> andThen(IOTriConsumer<? super T, ? super U, ? super V> iOTriConsumer) {
        Objects.requireNonNull(iOTriConsumer);
        return new t6d(this, iOTriConsumer);
    }
}
