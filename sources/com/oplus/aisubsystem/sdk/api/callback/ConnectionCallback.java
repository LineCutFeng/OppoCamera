package com.oplus.aisubsystem.sdk.api.callback;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lcom/oplus/aisubsystem/sdk/api/callback/ConnectionCallback;", "", "onBinderDied", "", "onServiceConnectFailed", "errCode", "", "errMsg", "", "onServiceConnected", "onServiceDisconnected", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ConnectionCallback {
    void onBinderDied();

    void onServiceConnectFailed(int i, String str);

    void onServiceConnected();

    void onServiceDisconnected();
}
