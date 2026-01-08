package com.heytap.usercenter.accountsdk.http;

import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public interface UCRequestCallBack<T> {
    void onReqFinish(T t);

    Object onReqLoading(byte[] bArr);

    void onReqStart();
}
