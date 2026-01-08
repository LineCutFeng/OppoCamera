package com.oplus.aiunit.vision;

import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.ObservableGroupBy$GroupByObserver;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableGroupBy.java */
/* loaded from: classes4.dex */
public final class msd<T, K> extends AtomicInteger implements mm5 {
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final ObservableGroupBy$GroupByObserver<?, K, T> parent;
    final x4l<T> queue;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicBoolean once = new AtomicBoolean();
    final AtomicReference<vsd<? super T>> actual = new AtomicReference<>();

    public msd(int i, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, K k, boolean z) {
        this.queue = new x4l<>(i);
        this.parent = observableGroupBy$GroupByObserver;
        this.key = k;
        this.delayError = z;
    }

    public boolean checkTerminated(boolean z, boolean z2, vsd<? super T> vsd, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.a();
            this.parent.cancel(this.key);
            this.actual.lazySet(null);
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.a();
                    this.actual.lazySet(null);
                    vsd.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.actual.lazySet(null);
                    vsd.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                this.actual.lazySet(null);
                if (th2 != null) {
                    vsd.onError(th2);
                } else {
                    vsd.onComplete();
                }
                return true;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.actual.lazySet(null);
            this.parent.cancel(this.key);
        }
    }

    public void drain() {
        boolean z;
        if (getAndIncrement() == 0) {
            x4l<T> x4l = this.queue;
            boolean z2 = this.delayError;
            vsd<? super T> vsd = this.actual.get();
            int i = 1;
            while (true) {
                if (vsd != null) {
                    while (true) {
                        boolean z3 = this.done;
                        Object obj = (T) x4l.d();
                        if (obj == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!checkTerminated(z3, z, vsd, z2)) {
                            if (z) {
                                break;
                            }
                            vsd.onNext(obj);
                        } else {
                            return;
                        }
                    }
                }
                i = addAndGet(-i);
                if (i != 0) {
                    if (vsd == null) {
                        vsd = this.actual.get();
                    }
                } else {
                    return;
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        this.queue.c(t);
        drain();
    }

    public void subscribe(vsd<? super T> vsd) {
        if (this.once.compareAndSet(false, true)) {
            vsd.onSubscribe(this);
            this.actual.lazySet(vsd);
            if (this.cancelled.get()) {
                this.actual.lazySet(null);
            } else {
                drain();
            }
        } else {
            EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), vsd);
        }
    }
}
