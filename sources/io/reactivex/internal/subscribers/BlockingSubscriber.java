package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class BlockingSubscriber<T> extends AtomicReference<qgl> implements pgl<T>, qgl {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    public BlockingSubscriber(Queue<Object> queue) {
        this.queue = queue;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isCancelled() {
        if (get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        this.queue.offer(NotificationLite.error(th));
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        this.queue.offer(NotificationLite.next(t));
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.setOnce(this, qgl)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        get().request(j);
    }
}
