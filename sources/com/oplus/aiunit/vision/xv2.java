package com.oplus.aiunit.vision;

import okhttp3.Request;

/* compiled from: Call.java */
/* loaded from: classes3.dex */
public interface xv2<T> extends Cloneable {
    void W7(ax2<T> ax2);

    void cancel();

    @Override // java.lang.Object
    /* renamed from: clone */
    xv2<T> mo54clone();

    nyi<T> execute();

    boolean isCanceled();

    Request request();
}
