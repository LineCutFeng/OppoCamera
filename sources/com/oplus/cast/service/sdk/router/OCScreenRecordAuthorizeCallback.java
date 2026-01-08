package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.lgj;
import com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback;

/* loaded from: classes7.dex */
public class OCScreenRecordAuthorizeCallback extends IScreenRecordAuthorizeCallback.Stub {
    private static final String TAG = "OCScreenRecordAuthorizeCallback";
    private lgj mCallback;

    @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
    public void onAllow() {
        Log.e(TAG, "callback is null");
    }

    @Override // com.oplus.cast.service.sdk.IScreenRecordAuthorizeCallback
    public void onDisAllow() {
        Log.e(TAG, "callback is null");
    }

    public void setCallback(lgj lgj) {
    }
}
