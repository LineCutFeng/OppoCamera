package io.reactivex.internal.disposables;

import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.mm5;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public enum DisposableHelper implements mm5 {
    DISPOSED;

    public static boolean replace(AtomicReference<mm5> atomicReference, mm5 mm5) {
        mm5 mm52;
        do {
            mm52 = atomicReference.get();
            if (mm52 == DISPOSED) {
                if (mm5 == null) {
                    return false;
                }
                mm5.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(mm52, mm5));
        return true;
    }

    public static void reportDisposableSet() {
        h8j.a(new IllegalStateException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<mm5> atomicReference, mm5 mm5) {
        mm5 mm52;
        do {
            mm52 = atomicReference.get();
            if (mm52 == DISPOSED) {
                if (mm5 == null) {
                    return false;
                }
                mm5.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(mm52, mm5));
        if (mm52 == null) {
            return true;
        }
        mm52.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<mm5> atomicReference, mm5 mm5) {
        if (mm5 == null) {
            throw new NullPointerException("d is null");
        } else if (atomicReference.compareAndSet(null, mm5)) {
            return true;
        } else {
            mm5.dispose();
            if (atomicReference.get() == DISPOSED) {
                return false;
            }
            reportDisposableSet();
            return false;
        }
    }

    public static boolean validate(mm5 mm5, mm5 mm52) {
        if (mm52 == null) {
            h8j.a(new NullPointerException("next is null"));
            return false;
        } else if (mm5 == null) {
            return true;
        } else {
            mm52.dispose();
            reportDisposableSet();
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
    }

    public boolean isDisposed() {
        return true;
    }

    public static boolean dispose(AtomicReference<mm5> atomicReference) {
        mm5 andSet;
        mm5 mm5 = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (mm5 == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(mm5 mm5) {
        return mm5 == DISPOSED;
    }
}
