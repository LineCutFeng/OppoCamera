package io.reactivex.internal.operators.observable;

import com.oplus.aiunit.vision.hci;
import com.oplus.aiunit.vision.vsd;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public final class ObservableScalarXMap$ScalarDisposable<T> extends AtomicInteger implements hci<T>, Runnable {
    static final int FUSED = 1;
    static final int ON_COMPLETE = 3;
    static final int ON_NEXT = 2;
    static final int START = 0;
    private static final long serialVersionUID = 3880992722410194083L;
    final vsd<? super T> observer;
    final T value;

    public ObservableScalarXMap$ScalarDisposable(vsd<? super T> vsd, T t) {
        this.observer = vsd;
        this.value = t;
    }

    public void clear() {
        lazySet(3);
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        set(3);
    }

    public boolean isDisposed() {
        if (get() == 3) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        if (get() != 1) {
            return true;
        }
        return false;
    }

    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public T poll() {
        if (get() != 1) {
            return null;
        }
        lazySet(3);
        return this.value;
    }

    @Override // com.oplus.aiunit.vision.ici
    public int requestFusion(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        lazySet(1);
        return 1;
    }

    /* JADX DEBUG: Type inference failed for r2v0. Raw type applied. Possible types: T, ? super T */
    @Override // java.lang.Runnable
    public void run() {
        if (get() == 0 && compareAndSet(0, 2)) {
            this.observer.onNext((T) this.value);
            if (get() == 2) {
                lazySet(3);
                this.observer.onComplete();
            }
        }
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
