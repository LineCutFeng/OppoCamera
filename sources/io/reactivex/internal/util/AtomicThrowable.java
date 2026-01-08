package io.reactivex.internal.util;

import com.oplus.aiunit.vision.ed7;
import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        Throwable th2;
        Throwable th3;
        ed7.a aVar = ed7.f3643a;
        do {
            th2 = get();
            if (th2 == ed7.f3643a) {
                return false;
            }
            if (th2 == null) {
                th3 = th;
            } else {
                th3 = new CompositeException(th2, th);
            }
        } while (!compareAndSet(th2, th3));
        return true;
    }

    public boolean isTerminated() {
        if (get() == ed7.f3643a) {
            return true;
        }
        return false;
    }

    public Throwable terminate() {
        ed7.a aVar = ed7.f3643a;
        Throwable th = get();
        ed7.a aVar2 = ed7.f3643a;
        if (th != aVar2) {
            return getAndSet(aVar2);
        }
        return th;
    }
}
