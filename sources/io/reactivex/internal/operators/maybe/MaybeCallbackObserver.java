package io.reactivex.internal.operators.maybe;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.jhc;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<mm5> implements jhc<T>, mm5 {
    private static final long serialVersionUID = -6076952298809384986L;
    final ns onComplete;
    final zr4<? super Throwable> onError;
    final zr4<? super T> onSuccess;

    public MaybeCallbackObserver(zr4<? super T> zr4, zr4<? super Throwable> zr42, ns nsVar) {
        this.onSuccess = zr4;
        this.onError = zr42;
        this.onComplete = nsVar;
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.jhc
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.getClass();
        } catch (Throwable th) {
            hel.i(th);
            h8j.a(th);
        }
    }

    @Override // com.oplus.aiunit.vision.jhc
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hel.i(th2);
            h8j.a(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.jhc
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }

    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            hel.i(th);
            h8j.a(th);
        }
    }
}
