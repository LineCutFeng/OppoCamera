package io.reactivex.internal.operators.flowable;

import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.j8i;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.x4l;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableGroupBy.java */
/* loaded from: classes4.dex */
public final class a<T, K> extends BasicIntQueueSubscription<T> implements j8i<T> {
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final x4l<T> queue;
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicReference<pgl<? super T>> actual = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public a(int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new x4l<>(i);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.qgl
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, pgl<? super T> pgl, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.a();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.a();
                    pgl.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    pgl.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                Throwable th2 = this.error;
                if (th2 != null) {
                    pgl.onError(th2);
                } else {
                    pgl.onComplete();
                }
                return true;
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.a();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }
    }

    public void drainFused() {
        Throwable th;
        x4l<T> x4l = this.queue;
        pgl<? super T> pgl = this.actual.get();
        int i = 1;
        while (true) {
            if (pgl != null) {
                if (this.cancelled.get()) {
                    x4l.a();
                    return;
                }
                boolean z = this.done;
                if (!z || this.delayError || (th = this.error) == null) {
                    pgl.onNext(null);
                    if (z) {
                        Throwable th2 = this.error;
                        if (th2 != null) {
                            pgl.onError(th2);
                            return;
                        } else {
                            pgl.onComplete();
                            return;
                        }
                    }
                } else {
                    x4l.a();
                    pgl.onError(th);
                    return;
                }
            }
            i = addAndGet(-i);
            if (i != 0) {
                if (pgl == null) {
                    pgl = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    public void drainNormal() {
        int i;
        boolean z;
        x4l<T> x4l = this.queue;
        boolean z2 = this.delayError;
        pgl<? super T> pgl = this.actual.get();
        int i2 = 1;
        while (true) {
            if (pgl != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z3 = this.done;
                    Object obj = (T) x4l.d();
                    if (obj == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!checkTerminated(z3, z, pgl, z2)) {
                        if (z) {
                            break;
                        }
                        pgl.onNext(obj);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (i == 0 && checkTerminated(this.done, x4l.b(), pgl, z2)) {
                    return;
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.parent.s.request(j2);
                }
            }
            i2 = addAndGet(-i2);
            if (i2 != 0) {
                if (pgl == null) {
                    pgl = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.b();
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

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public T poll() {
        T d = this.queue.d();
        if (d != null) {
            this.produced++;
            return d;
        }
        int i = this.produced;
        if (i == 0) {
            return null;
        }
        this.produced = 0;
        this.parent.s.request((long) i);
        return null;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.qgl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            h19.e(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ici
    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public void subscribe(pgl<? super T> pgl) {
        if (this.once.compareAndSet(false, true)) {
            pgl.onSubscribe(this);
            this.actual.lazySet(pgl);
            drain();
            return;
        }
        EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), pgl);
    }
}
