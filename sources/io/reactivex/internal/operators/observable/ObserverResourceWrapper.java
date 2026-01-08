package io.reactivex.internal.operators.observable;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.vsd;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<mm5> implements vsd<T>, mm5 {
    private static final long serialVersionUID = -8612022020200669122L;
    final vsd<? super T> actual;
    final AtomicReference<mm5> subscription = new AtomicReference<>();

    public ObserverResourceWrapper(vsd<? super T> vsd) {
        this.actual = vsd;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this.subscription);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        if (this.subscription.get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        dispose();
        this.actual.onComplete();
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onError(Throwable th) {
        dispose();
        this.actual.onError(th);
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onNext(T t) {
        this.actual.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        if (DisposableHelper.setOnce(this.subscription, mm5)) {
            this.actual.onSubscribe(this);
        }
    }

    public void setResource(mm5 mm5) {
        DisposableHelper.set(this, mm5);
    }
}
