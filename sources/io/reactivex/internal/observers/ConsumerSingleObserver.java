package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.fsk;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.zr4;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ConsumerSingleObserver<T> extends AtomicReference<mm5> implements fsk<T>, mm5 {
    private static final long serialVersionUID = -7012088219455310787L;
    final zr4<? super Throwable> onError;
    final zr4<? super T> onSuccess;

    public ConsumerSingleObserver(zr4<? super T> zr4, zr4<? super Throwable> zr42) {
        this.onSuccess = zr4;
        this.onError = zr42;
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

    @Override // com.oplus.aiunit.vision.fsk
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            hel.i(th2);
            h8j.a(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.fsk
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }

    public void onSuccess(T t) {
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            hel.i(th);
            h8j.a(th);
        }
    }
}
