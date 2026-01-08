package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.pwh;
import com.oplus.cast.service.sdk.IPrivacyAndPermissionListener;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class OCPrivacyAndPermissionListener extends IPrivacyAndPermissionListener.Stub {
    public static final String TAG = "OCPrivacyAndPermissionResultListener";
    private pwh mListener;

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPartialPermissionsAllowed(List<String> list) {
        if (this.mListener != null) {
            Log.d(TAG, "onPartialPermissionsAllowed " + this.mListener + "/" + this);
            ArrayList arrayList = (ArrayList) list;
            this.mListener.a();
            return;
        }
        Log.e(TAG, "onPartialPermissionsAllowed is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPartialPermissionsCanceled(List<String> list) {
        if (this.mListener != null) {
            Log.d(TAG, "onPartialPermissionsCanceled " + this.mListener + "/" + this);
            ArrayList arrayList = (ArrayList) list;
            this.mListener.d();
            return;
        }
        Log.e(TAG, "onPartialPermissionsCanceled is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPartialPermissionsDisallowed(List<String> list) {
        if (this.mListener != null) {
            Log.d(TAG, "onPartialPermissionsDisallowed " + this.mListener + "/" + this);
            ArrayList arrayList = (ArrayList) list;
            this.mListener.b();
            return;
        }
        Log.e(TAG, "onPartialPermissionsDisallowed is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPartialPermissionsGotoGuard(List<String> list) {
        if (this.mListener != null) {
            Log.d(TAG, "onPartialPermissionsGotoGuard " + this.mListener + "/" + this);
            ArrayList arrayList = (ArrayList) list;
            this.mListener.c();
            return;
        }
        Log.e(TAG, "onPartialPermissionsGotoGuard is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPrivacyAllowed() {
        if (this.mListener != null) {
            Log.d(TAG, "onPrivacyAllowed " + this.mListener + "/" + this);
            this.mListener.onPrivacyAllowed();
            return;
        }
        Log.e(TAG, "onPrivacyAllowed is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPrivacyCanceled() {
        if (this.mListener != null) {
            Log.d(TAG, "onPrivacyCanceled " + this.mListener + "/" + this);
            this.mListener.onPrivacyCanceled();
            return;
        }
        Log.e(TAG, "onPrivacyCanceled is null");
    }

    @Override // com.oplus.cast.service.sdk.IPrivacyAndPermissionListener
    public void onPrivacyDisallowed() {
        if (this.mListener != null) {
            Log.d(TAG, "onPrivacyDisallowed " + this.mListener + "/" + this);
            this.mListener.onPrivacyDisallowed();
            return;
        }
        Log.e(TAG, "onPrivacyDisallowed is null");
    }

    public void setPrivacyAndPermissionListener(pwh pwh) {
        Log.d(TAG, "setPrivacyAndPermissionListener:" + pwh);
        this.mListener = pwh;
    }
}
