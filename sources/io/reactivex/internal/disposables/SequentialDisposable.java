package io.reactivex.internal.disposables;

import com.oplus.aiunit.vision.mm5;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class SequentialDisposable extends AtomicReference<mm5> implements mm5 {
    private static final long serialVersionUID = -754898800686245608L;

    public SequentialDisposable() {
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean replace(mm5 mm5) {
        return DisposableHelper.replace(this, mm5);
    }

    public boolean update(mm5 mm5) {
        return DisposableHelper.set(this, mm5);
    }

    public SequentialDisposable(mm5 mm5) {
        lazySet(mm5);
    }
}
