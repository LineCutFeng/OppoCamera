package io.reactivex.internal.subscriptions;

import com.oplus.aiunit.vision.kci;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class BasicIntQueueSubscription<T> extends AtomicInteger implements kci<T> {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // com.oplus.aiunit.vision.qgl
    public abstract /* synthetic */ void cancel();

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ boolean isEmpty();

    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public abstract /* synthetic */ Object poll();

    @Override // com.oplus.aiunit.vision.qgl
    public abstract /* synthetic */ void request(long j);

    @Override // com.oplus.aiunit.vision.ici
    public abstract /* synthetic */ int requestFusion(int i);

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
