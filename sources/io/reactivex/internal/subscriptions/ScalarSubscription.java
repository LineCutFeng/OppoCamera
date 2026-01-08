package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.kci;
import com.oplus.aiunit.vision.pgl;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements kci<T> {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final pgl<? super T> subscriber;
    final T value;

    public ScalarSubscription(pgl<? super T> pgl, T t) {
        this.subscriber = pgl;
        this.value = t;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        lazySet(2);
    }

    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        if (get() == 2) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        if (get() != 0) {
            return true;
        }
        return false;
    }

    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: T, ? super T */
    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            pgl<? super T> pgl = this.subscriber;
            pgl.onNext((T) this.value);
            if (get() != 2) {
                pgl.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ici
    public int requestFusion(int i) {
        return i & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
