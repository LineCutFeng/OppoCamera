package com.heytap.usercenter.accountsdk.http;

import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class AccountNameTask {

    @Keep
    /* loaded from: classes6.dex */
    public interface onReqAccountCallback<T> {
        void onReqFinish(T t);

        void onReqLoading();

        void onReqStart();
    }
}
