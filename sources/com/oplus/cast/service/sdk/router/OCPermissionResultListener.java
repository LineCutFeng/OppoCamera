package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.pwe;
import com.oplus.cast.service.sdk.IHeyCastPermissionResultListener;

/* loaded from: classes7.dex */
public class OCPermissionResultListener extends IHeyCastPermissionResultListener.Stub {
    public static final String TAG = "OCPermissionResultListener";
    private pwe mPermissionResultListener;

    @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
    public void onPermissionAllowed() {
        Log.e(TAG, "onPermissionAllowed is null");
    }

    @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
    public void onPermissionCanceled() {
        Log.e(TAG, "onPermissionCanceled is null");
    }

    @Override // com.oplus.cast.service.sdk.IHeyCastPermissionResultListener
    public void onPermissionDisallowed() {
        Log.e(TAG, "onPermissionDisallowed is null");
    }

    public void setPermissionResultListener(pwe pwe) {
    }
}
