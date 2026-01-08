package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.vsd;

/* loaded from: classes4.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final vsd<? super T> actual;
    protected T value;

    public DeferredScalarDisposable(vsd<? super T> vsd) {
        this.actual = vsd;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t) {
        int i = get();
        if ((i & 54) == 0) {
            if (i == 8) {
                this.value = t;
                lazySet(16);
            } else {
                lazySet(2);
            }
            vsd<? super T> vsd = this.actual;
            vsd.onNext(t);
            if (get() != 4) {
                vsd.onComplete();
            }
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.mm5
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            h8j.a(th);
            return;
        }
        lazySet(2);
        this.actual.onError(th);
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isDisposed() {
        if (get() == 4) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isEmpty() {
        if (get() != 16) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final T poll() {
        if (get() != 16) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.ici
    public final int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        if (getAndSet(4) != 4) {
            return true;
        }
        return false;
    }

    public final void complete() {
        if ((get() & 54) == 0) {
            lazySet(2);
            this.actual.onComplete();
        }
    }
}
