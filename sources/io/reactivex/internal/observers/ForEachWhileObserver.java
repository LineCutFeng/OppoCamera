package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.jmh;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.vsd;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<mm5> implements vsd<T>, mm5 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final ns onComplete;
    final zr4<? super Throwable> onError;
    final jmh<? super T> onNext;

    public ForEachWhileObserver(jmh<? super T> jmh, zr4<? super Throwable> zr4, ns nsVar) {
        this.onNext = jmh;
        this.onError = zr4;
        this.onComplete = nsVar;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.vsd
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

    @Override // com.oplus.aiunit.vision.vsd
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

    @Override // com.oplus.aiunit.vision.vsd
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

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }
}
