package com.oplus.aiunit.vision;

/* compiled from: Observer.java */
/* loaded from: classes4.dex */
public interface vsd<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(mm5 mm5);
}
