package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.fsk;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hel;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.r22;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class BiConsumerSingleObserver<T> extends AtomicReference<mm5> implements fsk<T>, mm5 {
    private static final long serialVersionUID = 4943102778943297569L;
    final r22<? super T, ? super Throwable> onCallback;

    public BiConsumerSingleObserver(r22<? super T, ? super Throwable> r22) {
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
            throw null;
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
            throw null;
        } catch (Throwable th) {
            hel.i(th);
            h8j.a(th);
        }
    }
}
