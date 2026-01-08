package io.reactivex.internal.operators.flowable;

import com.oplus.aiunit.vision.ag9;
import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.x38;
import com.oplus.aiunit.vision.x4l;
import com.oplus.aiunit.vision.zc8;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<ag9<K, V>> implements pgl<T> {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final pgl<? super ag9<K, V>> actual;
    final int bufferSize;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final zc8<? super T, ? extends K> keySelector;
    boolean outputFused;
    final x4l<ag9<K, V>> queue;
    qgl s;
    final zc8<? super T, ? extends V> valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger groupCount = new AtomicInteger(1);
    final Map<Object, x38<K, V>> groups = new ConcurrentHashMap();

    public FlowableGroupBy$GroupBySubscriber(pgl<? super ag9<K, V>> pgl, zc8<? super T, ? extends K> zc8, zc8<? super T, ? extends V> zc82, int i, boolean z) {
        this.actual = pgl;
        this.keySelector = zc8;
        this.valueSelector = zc82;
        this.bufferSize = i;
        this.delayError = z;
        this.queue = new x4l<>(i);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.qgl
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true) && this.groupCount.decrementAndGet() == 0) {
            this.s.cancel();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, pgl<?> pgl, x4l<?> x4l) {
        if (this.cancelled.get()) {
            x4l.a();
            return true;
        } else if (this.delayError) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                pgl.onError(th);
            } else {
                pgl.onComplete();
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th2 = this.error;
            if (th2 != null) {
                x4l.a();
                pgl.onError(th2);
                return true;
            } else if (!z2) {
                return false;
            } else {
                pgl.onComplete();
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
        x4l<ag9<K, V>> x4l = this.queue;
        pgl<? super ag9<K, V>> pgl = this.actual;
        int i = 1;
        while (!this.cancelled.get()) {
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
                } else {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            } else {
                x4l.a();
                pgl.onError(th);
                return;
            }
        }
        x4l.a();
    }

    public void drainNormal() {
        int i;
        boolean z;
        x4l<ag9<K, V>> x4l = this.queue;
        pgl<? super ag9<K, V>> pgl = this.actual;
        int i2 = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i == 0) {
                    break;
                }
                boolean z2 = this.done;
                ag9<K, V> d = x4l.d();
                if (d == null) {
                    z = true;
                } else {
                    z = false;
                }
                if (!checkTerminated(z2, z, pgl, x4l)) {
                    if (z) {
                        break;
                    }
                    pgl.onNext(d);
                    j2++;
                } else {
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.done, x4l.b(), pgl, x4l)) {
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.s.request(j2);
                }
                i2 = addAndGet(-i2);
            } else {
                return;
            }
        } while (i2 != 0);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.b();
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        if (!this.done) {
            for (x38<K, V> x38 : this.groups.values()) {
                x38.c.onComplete();
            }
            this.groups.clear();
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        if (this.done) {
            h8j.a(th);
            return;
        }
        for (x38<K, V> x38 : this.groups.values()) {
            x38.c.onError(th);
        }
        this.groups.clear();
        this.error = th;
        this.done = true;
        drain();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: io.reactivex.internal.operators.flowable.a<V, K> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        Object obj;
        boolean z;
        if (!this.done) {
            x4l<ag9<K, V>> x4l = this.queue;
            try {
                Object apply = this.keySelector.apply(t);
                if (apply != null) {
                    obj = apply;
                } else {
                    obj = NULL_KEY;
                }
                x38<K, V> x38 = this.groups.get(obj);
                if (x38 != null) {
                    z = false;
                } else if (!this.cancelled.get()) {
                    int i = this.bufferSize;
                    boolean z2 = this.delayError;
                    int i2 = x38.d;
                    x38 = new x38<>(apply, new a(i, this, apply, z2));
                    this.groups.put(obj, x38);
                    this.groupCount.getAndIncrement();
                    z = true;
                } else {
                    return;
                }
                try {
                    Object apply2 = this.valueSelector.apply(t);
                    if (apply2 != null) {
                        x38.c.onNext(apply2);
                        if (z) {
                            x4l.c(x38);
                            drain();
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("The valueSelector returned null");
                } catch (Throwable th) {
                    hel.i(th);
                    this.s.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                hel.i(th2);
                this.s.cancel();
                onError(th2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.validate(this.s, qgl)) {
            this.s = qgl;
            this.actual.onSubscribe(this);
            qgl.request((long) this.bufferSize);
        }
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

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public ag9<K, V> poll() {
        return this.queue.d();
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (this.groupCount.decrementAndGet() == 0) {
            this.s.cancel();
            if (getAndIncrement() == 0) {
                this.queue.a();
            }
        }
    }
}
