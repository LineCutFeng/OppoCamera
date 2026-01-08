package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.aw;
import com.oplus.aiunit.vision.h19;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements pgl<T>, qgl {
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    protected final pgl<? super R> actual;
    protected long produced;
    protected qgl s;
    protected R value;

    public SinglePostCompleteSubscriber(pgl<? super R> pgl) {
        this.actual = pgl;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        this.s.cancel();
    }

    public final void complete(R r) {
        long j;
        long j2;
        long j3 = this.produced;
        if (j3 != 0) {
            do {
                j = get();
                if (j == Long.MAX_VALUE) {
                    break;
                }
                j2 = j - j3;
                if (j2 < 0) {
                    h8j.a(new IllegalStateException(aw.a("More produced than requested: ", j2)));
                    j2 = 0;
                }
            } while (!compareAndSet(j, j2));
        }
        while (true) {
            long j4 = get();
            if ((j4 & Long.MIN_VALUE) != 0) {
                onDrop(r);
                return;
            } else if ((j4 & Long.MAX_VALUE) != 0) {
                lazySet(-9223372036854775807L);
                this.actual.onNext(r);
                this.actual.onComplete();
                return;
            } else {
                this.value = r;
                if (!compareAndSet(0, Long.MIN_VALUE)) {
                    this.value = null;
                } else {
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public abstract /* synthetic */ void onComplete();

    @Override // com.oplus.aiunit.vision.pgl
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // com.oplus.aiunit.vision.pgl
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.validate(this.s, qgl)) {
            this.s = qgl;
            this.actual.onSubscribe(this);
        }
    }

    /* JADX DEBUG: Type inference failed for r10v0. Raw type applied. Possible types: R, ? super R */
    @Override // com.oplus.aiunit.vision.qgl
    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, -9223372036854775807L)) {
                        this.actual.onNext((R) this.value);
                        this.actual.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, h19.f(j2, j)));
            this.s.request(j);
        }
    }

    public void onDrop(R r) {
    }
}
