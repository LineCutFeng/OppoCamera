package com.oplus.aiunit.core.callback;

/* loaded from: classes6.dex */
public interface ConnectionCallback {
    void onServiceConnect();

    void onServiceConnectFailed(int i);

    default void onServiceConnecting() {
    }

    default void onServiceDisconnect() {
    }
}
