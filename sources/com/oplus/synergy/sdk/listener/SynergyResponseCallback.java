package com.oplus.synergy.sdk.listener;

import com.oplus.synergy.api.Response;

/* loaded from: classes9.dex */
public interface SynergyResponseCallback {
    void onCallback(Response response);

    void onWebSocketConnected();

    void onWebSocketDisConnected();
}
