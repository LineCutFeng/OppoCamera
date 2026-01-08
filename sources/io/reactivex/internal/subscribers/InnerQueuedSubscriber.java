package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.kci;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.sqk;
import com.oplus.aiunit.vision.x4l;
import com.oplus.aiunit.vision.y1b;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<qgl> implements pgl<T>, qgl {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final y1b<T> parent;
    final int prefetch;
    long produced;
    volatile sqk<T> queue;

    public InnerQueuedSubscriber(y1b<T> y1b, int i) {
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            throw null;
        }
        throw null;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        sqk<T> sqk;
        if (SubscriptionHelper.setOnce(this, qgl)) {
            long j = Long.MAX_VALUE;
            if (qgl instanceof kci) {
                kci kci = (kci) qgl;
                int requestFusion = kci.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = kci;
                    this.done = true;
                    throw null;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = kci;
                    int i = this.prefetch;
                    if (i >= 0) {
                        j = (long) i;
                    }
                    qgl.request(j);
                    return;
                }
            }
            int i2 = this.prefetch;
            if (i2 < 0) {
                sqk = new x4l<>(-i2);
            } else {
                sqk = new SpscArrayQueue<>(i2);
            }
            this.queue = sqk;
            int i3 = this.prefetch;
            if (i3 >= 0) {
                j = (long) i3;
            }
            qgl.request(j);
        }
    }

    public sqk<T> queue() {
        return this.queue;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 >= ((long) this.limit)) {
                this.produced = 0;
                get().request(j2);
                return;
            }
            this.produced = j2;
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j = this.produced + 1;
            if (j == ((long) this.limit)) {
                this.produced = 0;
                get().request(j);
                return;
            }
            this.produced = j;
        }
    }

    public void setDone() {
        this.done = true;
    }
}
