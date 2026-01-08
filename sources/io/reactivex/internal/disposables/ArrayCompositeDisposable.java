package io.reactivex.internal.disposables;

import com.oplus.aiunit.vision.mm5;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes4.dex */
public final class ArrayCompositeDisposable extends AtomicReferenceArray<mm5> implements mm5 {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeDisposable(int i) {
        super(i);
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
        mm5 andSet;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                mm5 mm5 = get(i);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (!(mm5 == disposableHelper || (andSet = getAndSet(i, disposableHelper)) == disposableHelper || andSet == null)) {
                    andSet.dispose();
                }
            }
        }
    }

    public boolean isDisposed() {
        if (get(0) == DisposableHelper.DISPOSED) {
            return true;
        }
        return false;
    }

    public mm5 replaceResource(int i, mm5 mm5) {
        mm5 mm52;
        do {
            mm52 = get(i);
            if (mm52 == DisposableHelper.DISPOSED) {
                mm5.dispose();
                return null;
            }
        } while (!compareAndSet(i, mm52, mm5));
        return mm52;
    }

    public boolean setResource(int i, mm5 mm5) {
        mm5 mm52;
        do {
            mm52 = get(i);
            if (mm52 == DisposableHelper.DISPOSED) {
                mm5.dispose();
                return false;
            }
        } while (!compareAndSet(i, mm52, mm5));
        if (mm52 == null) {
            return true;
        }
        mm52.dispose();
        return true;
    }
}
