package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.qgl;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class SubscriptionArbiter extends AtomicInteger implements qgl {
    private static final long serialVersionUID = -2189523197179400958L;
    qgl actual;
    volatile boolean cancelled;
    long requested;
    protected boolean unbounded;
    final AtomicReference<qgl> missedSubscription = new AtomicReference<>();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicLong missedProduced = new AtomicLong();

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            drain();
        }
    }

    final void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    final void drainLoop() {
        int i = 1;
        long j = 0;
        qgl qgl = null;
        do {
            qgl qgl2 = this.missedSubscription.get();
            if (qgl2 != null) {
                qgl2 = this.missedSubscription.getAndSet(null);
            }
            long j2 = this.missedRequested.get();
            if (j2 != 0) {
                j2 = this.missedRequested.getAndSet(0);
            }
            long j3 = this.missedProduced.get();
            if (j3 != 0) {
                j3 = this.missedProduced.getAndSet(0);
            }
            qgl qgl3 = this.actual;
            if (this.cancelled) {
                if (qgl3 != null) {
                    qgl3.cancel();
                    this.actual = null;
                }
                if (qgl2 != null) {
                    qgl2.cancel();
                }
            } else {
                long j4 = this.requested;
                if (j4 != Long.MAX_VALUE) {
                    j4 = h19.f(j4, j2);
                    if (j4 != Long.MAX_VALUE) {
                        j4 -= j3;
                        if (j4 < 0) {
                            SubscriptionHelper.reportMoreProduced(j4);
                            j4 = 0;
                        }
                    }
                    this.requested = j4;
                }
                if (qgl2 != null) {
                    if (qgl3 != null) {
                        qgl3.cancel();
                    }
                    this.actual = qgl2;
                    if (j4 != 0) {
                        j = h19.f(j, j4);
                        qgl = qgl2;
                    }
                } else if (!(qgl3 == null || j2 == 0)) {
                    j = h19.f(j, j2);
                    qgl = qgl3;
                }
            }
            i = addAndGet(-i);
        } while (i != 0);
        if (j != 0) {
            qgl.request(j);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j) {
        if (!this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                h19.e(this.missedProduced, j);
                drain();
                return;
            }
            long j2 = this.requested;
            if (j2 != Long.MAX_VALUE) {
                long j3 = j2 - j;
                if (j3 < 0) {
                    SubscriptionHelper.reportMoreProduced(j3);
                    j3 = 0;
                }
                this.requested = j3;
            }
            if (decrementAndGet() != 0) {
                drainLoop();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qgl
    public final void request(long j) {
        if (SubscriptionHelper.validate(j) && !this.unbounded) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                h19.e(this.missedRequested, j);
                drain();
                return;
            }
            long j2 = this.requested;
            if (j2 != Long.MAX_VALUE) {
                long f = h19.f(j2, j);
                this.requested = f;
                if (f == Long.MAX_VALUE) {
                    this.unbounded = true;
                }
            }
            qgl qgl = this.actual;
            if (decrementAndGet() != 0) {
                drainLoop();
            }
            if (qgl != null) {
                qgl.request(j);
            }
        }
    }

    public final void setSubscription(qgl qgl) {
        if (this.cancelled) {
            qgl.cancel();
        } else if (qgl == null) {
            throw new NullPointerException("s is null");
        } else if (get() != 0 || !compareAndSet(0, 1)) {
            qgl andSet = this.missedSubscription.getAndSet(qgl);
            if (andSet != null) {
                andSet.cancel();
            }
            drain();
        } else {
            qgl qgl2 = this.actual;
            if (qgl2 != null) {
                qgl2.cancel();
            }
            this.actual = qgl;
            long j = this.requested;
            if (decrementAndGet() != 0) {
                drainLoop();
            }
            if (j != 0) {
                qgl.request(j);
            }
        }
    }
}
