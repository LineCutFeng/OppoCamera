package io.reactivex.internal.subscribers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.jmh;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<qgl> implements pgl<T>, mm5 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final ns onComplete;
    final zr4<? super Throwable> onError;
    final jmh<? super T> onNext;

    public ForEachWhileSubscriber(jmh<? super T> jmh, zr4<? super Throwable> zr4, ns nsVar) {
        this.onNext = jmh;
        this.onError = zr4;
        this.onComplete = nsVar;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return SubscriptionHelper.isCancelled(get());
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
        if (!this.done) {
            this.done = true;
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
        if (this.done) {
            h8j.a(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hel.i(th2);
            h8j.a(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(T t) {
        if (!this.done) {
            try {
                if (!this.onNext.a()) {
                    dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                hel.i(th);
                dispose();
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        if (SubscriptionHelper.setOnce(this, qgl)) {
            qgl.request(Long.MAX_VALUE);
        }
    }
}
