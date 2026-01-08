package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.vsd;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class BlockingObserver<T> extends AtomicReference<mm5> implements vsd<T>, mm5 {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    public BlockingObserver(Queue<Object> queue) {
        this.queue = queue;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        if (DisposableHelper.dispose(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onError(Throwable th) {
        this.queue.offer(NotificationLite.error(th));
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onNext(T t) {
        this.queue.offer(NotificationLite.next(t));
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }
}
