package com.oplus.aiunit.aikit.base.http.callback;

import com.oplus.aiunit.aikit.base.data.ResponseRspData;

/* loaded from: classes6.dex */
public interface HttpDataCallback {
    void onError(int i, String str);

    void onSuccess(ResponseRspData responseRspData);
}
