package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.qgl;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<qgl> implements mm5 {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        qgl andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                qgl qgl = get(i);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (!(qgl == subscriptionHelper || (andSet = getAndSet(i, subscriptionHelper)) == subscriptionHelper || andSet == null)) {
                    andSet.cancel();
                }
            }
        }
    }

    public boolean isDisposed() {
        if (get(0) == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    public qgl replaceResource(int i, qgl qgl) {
        qgl qgl2;
        do {
            qgl2 = get(i);
            if (qgl2 == SubscriptionHelper.CANCELLED) {
                if (qgl == null) {
                    return null;
                }
                qgl.cancel();
                return null;
            }
        } while (!compareAndSet(i, qgl2, qgl));
        return qgl2;
    }

    public boolean setResource(int i, qgl qgl) {
        qgl qgl2;
        do {
            qgl2 = get(i);
            if (qgl2 == SubscriptionHelper.CANCELLED) {
                if (qgl == null) {
                    return false;
                }
                qgl.cancel();
                return false;
            }
        } while (!compareAndSet(i, qgl2, qgl));
        if (qgl2 == null) {
            return true;
        }
        qgl2.cancel();
        return true;
    }
}
