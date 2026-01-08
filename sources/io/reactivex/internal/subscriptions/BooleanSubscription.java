package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.qgl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class BooleanSubscription extends AtomicBoolean implements qgl {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean, java.lang.Object
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }
}
