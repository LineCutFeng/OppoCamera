package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.hn4;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.ns;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class CallbackCompletableObserver extends AtomicReference<mm5> implements hn4, mm5, zr4<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;
    final ns onComplete;
    final zr4<? super Throwable> onError;

    public CallbackCompletableObserver(ns nsVar) {
        this.onError = this;
        this.onComplete = nsVar;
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

    @Override // com.oplus.aiunit.vision.hn4
    public void onComplete() {
        try {
            this.onComplete.getClass();
            lazySet(DisposableHelper.DISPOSED);
        } catch (Throwable th) {
            hel.i(th);
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.hn4
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hel.i(th2);
            h8j.a(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // com.oplus.aiunit.vision.hn4
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }

    public void accept(Throwable th) {
        h8j.a(th);
    }

    public CallbackCompletableObserver(zr4<? super Throwable> zr4, ns nsVar) {
        this.onError = zr4;
        this.onComplete = nsVar;
    }
}
