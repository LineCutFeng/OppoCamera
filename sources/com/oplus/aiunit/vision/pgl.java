package com.oplus.aiunit.vision;

/* compiled from: Subscriber.java */
/* loaded from: classes3.dex */
public interface pgl<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(qgl qgl);
}
