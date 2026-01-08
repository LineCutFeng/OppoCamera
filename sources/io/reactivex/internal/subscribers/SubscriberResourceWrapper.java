package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<mm5> implements pgl<T>, mm5, qgl {
    private static final long serialVersionUID = -8612022020200669122L;
    final pgl<? super T> actual;
    final AtomicReference<qgl> subscription = new AtomicReference<>();

    public SubscriberResourceWrapper(pgl<? super T> pgl) {
        this.actual = pgl;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        dispose();
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        SubscriptionHelper.cancel(this.subscription);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        if (this.subscription.get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        dispose();
        this.actual.onComplete();
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        dispose();
        this.actual.onError(th);
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        this.actual.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        do {
            qgl qgl2 = this.subscription.get();
            if (qgl2 == SubscriptionHelper.CANCELLED) {
                qgl.cancel();
                return;
            } else if (qgl2 != null) {
                qgl.cancel();
                SubscriptionHelper.reportSubscriptionSet();
                return;
            }
        } while (!this.subscription.compareAndSet(null, qgl));
        this.actual.onSubscribe(this);
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.subscription.get().request(j);
        }
    }

    public void setResource(mm5 mm5) {
        DisposableHelper.set(this, mm5);
    }
}
