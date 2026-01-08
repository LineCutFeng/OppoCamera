package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class BaseExpendRequestData<T> {
    private T request;

    public BaseExpendRequestData(T t) {
        this.request = t;
    }

    public final T getRequest() {
        return this.request;
    }

    public final void setRequest(T t) {
        this.request = t;
    }
}
