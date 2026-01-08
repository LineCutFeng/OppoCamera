package com.oplus.cast.service.sdk.router;

import android.os.Bundle;
import android.util.Log;
import com.oplus.aiunit.vision.ry9;
import com.oplus.cast.service.sdk.IHeySinkListener;

/* loaded from: classes7.dex */
public class OCHeySinkListener extends IHeySinkListener.Stub {
    private static final String TAG = "OCHeySinkListener";
    private ry9 mHeySinkListener;

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onDisplayChanged(int i, int i2, int i3, float f) {
        Log.i(TAG, "onDisplayChanged");
    }

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onErrorNotify(int i, int i2, String str) {
        Log.i(TAG, "onErrorNotify");
    }

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onInfo(int i, Bundle bundle) {
        Log.i(TAG, "onPlayerVideoSizeChanged");
    }

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onPlayerVideoSizeChanged(int i, int i2, int i3) {
        Log.i(TAG, "onPlayerVideoSizeChanged");
    }

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onRotationChanged(int i, int i2) {
        Log.i(TAG, "onRotationChanged");
    }

    @Override // com.oplus.cast.service.sdk.IHeySinkListener
    public void onStateChanged(int i, int i2) {
        Log.i(TAG, "onStateChanged");
    }

    public void setHeySinkListener(ry9 ry9) {
    }
}
