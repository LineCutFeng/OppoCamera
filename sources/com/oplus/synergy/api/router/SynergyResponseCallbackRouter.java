package com.oplus.synergy.api.router;

import android.util.Log;
import com.oplus.synergy.api.ISynergyResponseCallback;
import com.oplus.synergy.api.Response;
import com.oplus.synergy.sdk.listener.SynergyResponseCallback;

/* loaded from: classes9.dex */
public class SynergyResponseCallbackRouter extends ISynergyResponseCallback.Stub {
    private static final String TAG = "SynergyResponseCallbackRouter";
    private SynergyResponseCallback mCallback;

    @Override // com.oplus.synergy.api.ISynergyResponseCallback
    public void onCallback(Response response) {
        Log.d(TAG, "onCallback");
        SynergyResponseCallback synergyResponseCallback = this.mCallback;
        if (synergyResponseCallback != null) {
            synergyResponseCallback.onCallback(response);
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyResponseCallback
    public void onWebSocketConnected() {
        Log.d(TAG, "onWebSocketConnected ");
        SynergyResponseCallback synergyResponseCallback = this.mCallback;
        if (synergyResponseCallback != null) {
            synergyResponseCallback.onWebSocketConnected();
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    @Override // com.oplus.synergy.api.ISynergyResponseCallback
    public void onWebSocketDisConnected() {
        Log.d(TAG, "onWebSocketDisConnected ");
        SynergyResponseCallback synergyResponseCallback = this.mCallback;
        if (synergyResponseCallback != null) {
            synergyResponseCallback.onWebSocketDisConnected();
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    public void setCallback(SynergyResponseCallback synergyResponseCallback) {
        Log.d(TAG, "setCallback " + synergyResponseCallback);
        this.mCallback = synergyResponseCallback;
    }
}
