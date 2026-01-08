package com.heytap.cloudkit.libsync.metadata.repository;

/* loaded from: classes6.dex */
public class RequestParam<T> {
    private T mParam;

    public RequestParam() {
    }

    public T getParam() {
        return this.mParam;
    }

    public void setParam(T t) {
        this.mParam = t;
    }

    public RequestParam(T t) {
        this.mParam = t;
    }
}
