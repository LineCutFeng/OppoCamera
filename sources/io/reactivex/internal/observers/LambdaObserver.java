package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.vsd;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class LambdaObserver<T> extends AtomicReference<mm5> implements vsd<T>, mm5 {
    private static final long serialVersionUID = -7251123623727029452L;
    final ns onComplete;
    final zr4<? super Throwable> onError;
    final zr4<? super T> onNext;
    final zr4<? super mm5> onSubscribe;

    public LambdaObserver(zr4<? super T> zr4, zr4<? super Throwable> zr42, ns nsVar, zr4<? super mm5> zr43) {
        this.onNext = zr4;
        this.onError = zr42;
        this.onComplete = nsVar;
        this.onSubscribe = zr43;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        if (get() == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onComplete() {
        if (!isDisposed()) {
            dispose();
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
        if (!isDisposed()) {
            dispose();
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                hel.i(th2);
                h8j.a(new CompositeException(th, th2));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onNext(T t) {
        if (!isDisposed()) {
            try {
                this.onNext.accept(t);
            } catch (Throwable th) {
                hel.i(th);
                onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        if (DisposableHelper.setOnce(this, mm5)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                hel.i(th);
                onError(th);
            }
        }
    }
}
