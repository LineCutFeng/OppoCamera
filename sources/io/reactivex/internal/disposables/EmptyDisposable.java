package io.reactivex.internal.disposables;

import com.oplus.aiunit.vision.fsk;
import com.oplus.aiunit.vision.hci;
import com.oplus.aiunit.vision.hn4;
import com.oplus.aiunit.vision.jhc;
import com.oplus.aiunit.vision.vsd;

/* loaded from: classes4.dex */
public enum EmptyDisposable implements hci<Object> {
    INSTANCE,
    NEVER;

    public static void complete(vsd<?> vsd) {
        vsd.onSubscribe(INSTANCE);
        vsd.onComplete();
    }

    public static void error(Throwable th, vsd<?> vsd) {
        vsd.onSubscribe(INSTANCE);
        vsd.onError(th);
    }

    public boolean isDisposed() {
        if (this == INSTANCE) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ici
    public int requestFusion(int i) {
        return i & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(jhc<?> jhc) {
        jhc.onSubscribe(INSTANCE);
        jhc.onComplete();
    }

    public static void error(Throwable th, hn4 hn4) {
        hn4.onSubscribe(INSTANCE);
        hn4.onError(th);
    }

    public static void complete(hn4 hn4) {
        hn4.onSubscribe(INSTANCE);
        hn4.onComplete();
    }

    public static void error(Throwable th, fsk<?> fsk) {
        fsk.onSubscribe(INSTANCE);
        fsk.onError(th);
    }

    public static void error(Throwable th, jhc<?> jhc) {
        jhc.onSubscribe(INSTANCE);
        jhc.onError(th);
    }

    public void clear() {
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
    }
}
