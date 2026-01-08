package com.oplus.dmp.sdk.connector.api;

/* loaded from: classes5.dex */
public interface IResponse<T> {

    /* loaded from: classes5.dex */
    public interface IWrapper<R> {
        IResponse<R> error(int i);

        IResponse<R> exception(int i, Exception exc);

        IResponse<R> wrap(R r);
    }

    T getBody();

    int getCode();

    String getMessage();
}
