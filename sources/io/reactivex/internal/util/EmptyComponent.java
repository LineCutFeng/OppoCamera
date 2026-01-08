package io.reactivex.internal.util;

import com.oplus.aiunit.vision.fsk;
import com.oplus.aiunit.vision.h8j;
import com.oplus.aiunit.vision.hn4;
import com.oplus.aiunit.vision.jhc;
import com.oplus.aiunit.vision.mm5;
import com.oplus.aiunit.vision.pgl;
import com.oplus.aiunit.vision.qgl;
import com.oplus.aiunit.vision.vsd;

/* loaded from: classes4.dex */
public enum EmptyComponent implements pgl<Object>, vsd<Object>, jhc<Object>, fsk<Object>, hn4, qgl, mm5 {
    INSTANCE;

    public static <T> vsd<T> asObserver() {
        return INSTANCE;
    }

    public static <T> pgl<T> asSubscriber() {
        return INSTANCE;
    }

    public boolean isDisposed() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onError(Throwable th) {
        h8j.a(th);
    }

    @Override // com.oplus.aiunit.vision.vsd
    public void onSubscribe(mm5 mm5) {
        mm5.dispose();
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onSubscribe(qgl qgl) {
        qgl.cancel();
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.mm5
    public void dispose() {
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onComplete() {
    }

    @Override // com.oplus.aiunit.vision.pgl
    public void onNext(Object obj) {
    }

    public void onSuccess(Object obj) {
    }

    @Override // com.oplus.aiunit.vision.qgl
    public void request(long j) {
    }
}
