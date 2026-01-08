package com.heytap.synergy.api.router;

import android.util.Log;
import com.heytap.synergy.api.ISynergyResponseCallback;
import com.heytap.synergy.api.Response;
import com.oplus.aiunit.vision.jol;

/* loaded from: classes6.dex */
public class SynergyResponseCallbackRouter extends ISynergyResponseCallback.Stub {
    private static final String TAG = "SynergyResponseCallbackRouter";
    private jol mCallback;

    @Override // com.heytap.synergy.api.ISynergyResponseCallback
    public void onCallback(Response response) {
        Log.d(TAG, "onCallback");
        jol jol = this.mCallback;
        if (jol != null) {
            jol.onCallback(response);
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyResponseCallback
    public void onWebSocketConnected() {
        Log.d(TAG, "onWebSocketConnected ");
        jol jol = this.mCallback;
        if (jol != null) {
            jol.onWebSocketConnected();
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    @Override // com.heytap.synergy.api.ISynergyResponseCallback
    public void onWebSocketDisConnected() {
        Log.d(TAG, "onWebSocketDisConnected ");
        jol jol = this.mCallback;
        if (jol != null) {
            jol.onWebSocketDisConnected();
        } else {
            Log.e(TAG, "mCallback is null");
        }
    }

    public void setCallback(jol jol) {
        Log.d(TAG, "setCallback " + jol);
        this.mCallback = jol;
    }
}
