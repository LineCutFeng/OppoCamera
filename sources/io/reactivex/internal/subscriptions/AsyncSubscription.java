package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.qgl;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class AsyncSubscription extends AtomicLong implements qgl, mm5 {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<qgl> actual;
    final AtomicReference<mm5> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        dispose();
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    public boolean isDisposed() {
        if (this.actual.get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    public boolean replaceResource(mm5 mm5) {
        return DisposableHelper.replace(this.resource, mm5);
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.actual, this, j);
    }

    public boolean setResource(mm5 mm5) {
        return DisposableHelper.set(this.resource, mm5);
    }

    public void setSubscription(qgl qgl) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, qgl);
    }

    public AsyncSubscription(mm5 mm5) {
        this();
        this.resource.lazySet(mm5);
    }
}
