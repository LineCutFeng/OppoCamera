package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* loaded from: classes4.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements pgl<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    protected boolean hasValue;
    protected qgl s;

    public DeferredScalarSubscriber(pgl<? super R> pgl) {
        super(pgl);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.qgl
    public void cancel() {
        super.cancel();
        this.s.cancel();
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        if (this.hasValue) {
            complete(this.value);
        } else {
            this.actual.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        this.value = null;
        this.actual.onError(th);
    }

    @Override // com.oplus.aiunit.vision.pgl
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.validate(this.s, qgl)) {
            this.s = qgl;
            this.actual.onSubscribe(this);
            qgl.request(Long.MAX_VALUE);
        }
    }
}
