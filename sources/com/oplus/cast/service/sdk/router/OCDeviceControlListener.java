package com.oplus.cast.service.sdk.router;

import android.os.Bundle;
import android.util.Log;
import com.oplus.aiunit.vision.qh5;
import com.oplus.cast.service.sdk.ErrorInfo;
import com.oplus.cast.service.sdk.IDeviceControlListener;

/* loaded from: classes7.dex */
public class OCDeviceControlListener extends IDeviceControlListener.Stub {
    private static final String TAG = "OCDeviceControlListener";
    private qh5 mDeviceControlListener;

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onCompletion() {
        Log.d(TAG, "onCompletion " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onCompletion();
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onError(ErrorInfo errorInfo) {
        Log.d(TAG, "onError " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.a(ErrorInfo.copyFromErrorInfo(errorInfo));
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onInfo(Bundle bundle) {
        Log.d(TAG, "onInfo " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.b();
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onLoading() {
        Log.d(TAG, "onLoading " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onLoading();
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onPause() {
        Log.d(TAG, "onPause " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onPause();
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onPlayMediaTypeChange(int i) {
        Log.d(TAG, "onPlayMediaTypeChange " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onPlayMediaTypeChange(i);
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onPositionUpdate(long j, long j2) {
        Log.d(TAG, "onPositionUpdate " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onPositionUpdate(j, j2);
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onSeekComplete(int i) {
        Log.d(TAG, "onSeekComplete " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onSeekComplete(i);
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onStart() {
        Log.d(TAG, "onStart " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onStart();
        }
    }

    @Override // com.oplus.cast.service.sdk.IDeviceControlListener
    public void onStop() {
        Log.d(TAG, "onStop " + this.mDeviceControlListener);
        qh5 qh5 = this.mDeviceControlListener;
        if (qh5 == null) {
            Log.e(TAG, "mDeviceControlListener is NULL");
        } else {
            qh5.onStop();
        }
    }

    public void setDeviceControlListener(qh5 qh5) {
        Log.d(TAG, "setDeviceControlListener " + qh5);
        this.mDeviceControlListener = qh5;
    }
}
