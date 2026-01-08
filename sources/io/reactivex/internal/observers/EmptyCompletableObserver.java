package io.reactivex.internal.observers;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hn4;
import com.oplus.aiunit.vision.mm5;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class EmptyCompletableObserver extends AtomicReference<mm5> implements hn4, mm5 {
    private static final long serialVersionUID = -7545121636549663526L;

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
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // com.oplus.aiunit.vision.hn4
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        h8j.a(th);
    }

    @Override // com.oplus.aiunit.vision.hn4
    public void onSubscribe(mm5 mm5) {
        DisposableHelper.setOnce(this, mm5);
    }
}
