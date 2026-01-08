package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class LambdaSubscriber<T> extends AtomicReference<qgl> implements pgl<T>, qgl, mm5 {
    private static final long serialVersionUID = -7251123623727029452L;
    final ns onComplete;
    final zr4<? super Throwable> onError;
    final zr4<? super T> onNext;
    final zr4<? super qgl> onSubscribe;

    public LambdaSubscriber(zr4<? super T> zr4, zr4<? super Throwable> zr42, ns nsVar, zr4<? super qgl> zr43) {
        this.onNext = zr4;
        this.onError = zr42;
        this.onComplete = nsVar;
        this.onSubscribe = zr43;
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        cancel();
    }

    public boolean isDisposed() {
        if (get() == SubscriptionHelper.CANCELLED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        qgl qgl = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (qgl != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                hel.i(th);
                h8j.a(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        qgl qgl = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (qgl != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                hel.i(th2);
                h8j.a(new CompositeException(th, th2));
            }
        } else {
            h8j.a(th);
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                hel.i(th);
                get().cancel();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.setOnce(this, qgl)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                hel.i(th);
                qgl.cancel();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
        get().request(j);
    }
}
