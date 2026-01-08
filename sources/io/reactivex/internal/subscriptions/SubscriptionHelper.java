package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.qgl;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public enum SubscriptionHelper implements qgl {
    CANCELLED;

    public static void deferredRequest(AtomicReference<qgl> atomicReference, AtomicLong atomicLong, long j) {
        qgl qgl = atomicReference.get();
        if (qgl != null) {
            qgl.request(j);
        } else if (validate(j)) {
            h19.e(atomicLong, j);
            qgl qgl2 = atomicReference.get();
            if (qgl2 != null) {
                long andSet = atomicLong.getAndSet(0);
                if (andSet != 0) {
                    qgl2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<qgl> atomicReference, AtomicLong atomicLong, qgl qgl) {
        if (!setOnce(atomicReference, qgl)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0);
        if (andSet == 0) {
            return true;
        }
        qgl.request(andSet);
        return true;
    }

    public static boolean isCancelled(qgl qgl) {
        if (qgl == CANCELLED) {
            return true;
        }
        return false;
    }

    public static boolean replace(AtomicReference<qgl> atomicReference, qgl qgl) {
        qgl qgl2;
        do {
            qgl2 = atomicReference.get();
            if (qgl2 == CANCELLED) {
                if (qgl == null) {
                    return false;
                }
                qgl.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(qgl2, qgl));
        return true;
    }

    public static void reportMoreProduced(long j) {
        h8j.a(new IllegalStateException(aw.a("More produced than requested: ", j)));
    }

    public static void reportSubscriptionSet() {
        h8j.a(new IllegalStateException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<qgl> atomicReference, qgl qgl) {
        qgl qgl2;
        do {
            qgl2 = atomicReference.get();
            if (qgl2 == CANCELLED) {
                if (qgl == null) {
                    return false;
                }
                qgl.cancel();
                return false;
            }
        } while (!atomicReference.compareAndSet(qgl2, qgl));
        if (qgl2 == null) {
            return true;
        }
        qgl2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<qgl> atomicReference, qgl qgl) {
        if (qgl == null) {
            throw new NullPointerException("d is null");
        } else if (atomicReference.compareAndSet(null, qgl)) {
            return true;
        } else {
            qgl.cancel();
            if (atomicReference.get() == CANCELLED) {
                return false;
            }
            reportSubscriptionSet();
            return false;
        }
    }

    public static boolean validate(qgl qgl, qgl qgl2) {
        if (qgl2 == null) {
            h8j.a(new NullPointerException("next is null"));
            return false;
        } else if (qgl == null) {
            return true;
        } else {
            qgl2.cancel();
            reportSubscriptionSet();
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
    }

    public static boolean cancel(AtomicReference<qgl> atomicReference) {
        qgl andSet;
        qgl qgl = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (qgl == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        h8j.a(new IllegalArgumentException(aw.a("n > 0 required but it was ", j)));
        return false;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
    }
}
