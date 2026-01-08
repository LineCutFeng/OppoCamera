package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.kci;
import com.oplus.aiunit.vision.pgl;

/* loaded from: classes4.dex */
public enum EmptySubscription implements kci<Object> {
    INSTANCE;

    public static void complete(pgl<?> pgl) {
        pgl.onSubscribe(INSTANCE);
        pgl.onComplete();
    }

    public static void error(Throwable th, pgl<?> pgl) {
        pgl.onSubscribe(INSTANCE);
        pgl.onError(th);
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // com.oplus.aiunit.vision.ici
    public int requestFusion(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
    }

    public void clear() {
    }
}
