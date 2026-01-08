package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.hci;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.sqk;
import com.oplus.aiunit.vision.vsd;
import com.oplus.aiunit.vision.x1b;
import com.oplus.aiunit.vision.x4l;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<mm5> implements vsd<T>, mm5 {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final x1b<T> parent;
    final int prefetch;
    sqk<T> queue;

    public InnerQueuedObserver(x1b<T> x1b, int i) {
        this.prefetch = i;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onError(Throwable th) {
        throw null;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            throw null;
        }
        throw null;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        sqk<T> sqk;
        if (DisposableHelper.setOnce(this, mm5)) {
            if (mm5 instanceof hci) {
                hci hci = (hci) mm5;
                int requestFusion = hci.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = hci;
                    this.done = true;
                    throw null;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = hci;
                    return;
                }
            }
            int i = -this.prefetch;
            if (i < 0) {
                sqk = new x4l<>(-i);
            } else {
                sqk = new SpscArrayQueue<>(i);
            }
            this.queue = sqk;
        }
    }

    public sqk<T> queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
