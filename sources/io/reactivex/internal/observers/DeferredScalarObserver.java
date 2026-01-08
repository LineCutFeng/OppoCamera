package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.vsd;
import io.reactivex.internal.disposables.DisposableHelper;

/* loaded from: classes4.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements vsd<T> {
    private static final long serialVersionUID = -266195175408988651L;
    protected mm5 s;

    public DeferredScalarObserver(vsd<? super R> vsd) {
        super(vsd);
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, com.oplus.aiunit.vision.mm5
    public void dispose() {
        super.dispose();
        this.s.dispose();
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        T t = this.value;
        if (t != null) {
            this.value = null;
            complete(t);
            return;
        }
        complete();
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onError(Throwable th) {
        this.value = null;
        error(th);
    }

    @Override // com.oplus.aiunit.vision.vsd
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        if (DisposableHelper.validate(this.s, mm5)) {
            this.s = mm5;
            this.actual.onSubscribe(this);
        }
    }
}
