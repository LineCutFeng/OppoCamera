package com.oplus.linker.api.router;

import android.util.Log;
import com.oplus.aiunit.vision.iol;
import com.oplus.linker.api.ISynergyResponseCallback;
import com.oplus.linker.api.Response;

/* loaded from: classes11.dex */
public class SynergyResponseCallbackRouter extends ISynergyResponseCallback.Stub {
    private static final String TAG = "SynergyResponseCallbackRouter";
    private iol mCallback;

    @Override // com.oplus.linker.api.ISynergyResponseCallback
    public void onCallback(Response response) {
        Log.d(TAG, "onCallback");
        Log.e(TAG, "mCallback is null");
    }

    @Override // com.oplus.linker.api.ISynergyResponseCallback
    public void onWebSocketConnected() {
        Log.d(TAG, "onWebSocketConnected ");
        Log.e(TAG, "mCallback is null");
    }

    @Override // com.oplus.linker.api.ISynergyResponseCallback
    public void onWebSocketDisConnected() {
        Log.d(TAG, "onWebSocketDisConnected ");
        Log.e(TAG, "mCallback is null");
    }

    public void setCallback(iol iol) {
        Log.d(TAG, "setCallback " + iol);
    }
}
