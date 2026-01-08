package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.fq4;
import com.oplus.aiunit.vision.ph5;
import com.oplus.aiunit.vision.zr2;
import com.oplus.cast.service.sdk.DeviceInfo;
import com.oplus.cast.service.sdk.ErrorInfo;
import com.oplus.cast.service.sdk.IConnectStateListener;

/* loaded from: classes7.dex */
public class OCDeviceConnectListener extends IConnectStateListener.Stub {
    private static final String TAG = "OCDeviceConnectListener";
    private ph5 mDeviceConnectListener;

    @Override // com.oplus.cast.service.sdk.IConnectStateListener
    public void alterDeviceInfo(DeviceInfo deviceInfo) {
        Log.d(TAG, "alterDeviceInfo" + this.mDeviceConnectListener + "/" + this);
        ph5 ph5 = this.mDeviceConnectListener;
        if (ph5 != null) {
            fq4.c(deviceInfo);
            ph5.d();
            return;
        }
        Log.e(TAG, "mDeviceConnectListener is NULL");
    }

    @Override // com.oplus.cast.service.sdk.IConnectStateListener
    public void onConnect(DeviceInfo deviceInfo) {
        Log.d(TAG, "onConnect " + this.mDeviceConnectListener + "/" + this);
        ph5 ph5 = this.mDeviceConnectListener;
        if (ph5 != null) {
            ph5.b(fq4.c(deviceInfo));
        } else {
            Log.e(TAG, "mDeviceConnectListener is NULL");
        }
    }

    @Override // com.oplus.cast.service.sdk.IConnectStateListener
    public void onDisconnect(DeviceInfo deviceInfo) {
        Log.d(TAG, "onDisconnect " + this.mDeviceConnectListener + "/" + this);
        ph5 ph5 = this.mDeviceConnectListener;
        if (ph5 != null) {
            ph5.c(fq4.c(deviceInfo));
        } else {
            Log.e(TAG, "mDeviceConnectListener is NULL");
        }
    }

    @Override // com.oplus.cast.service.sdk.IConnectStateListener
    public void onError(ErrorInfo errorInfo) {
        Log.d(TAG, "onError" + this.mDeviceConnectListener + "/" + this);
        if (this.mDeviceConnectListener != null) {
            Log.d(TAG, "onError, info :" + errorInfo.getErrorCode());
            this.mDeviceConnectListener.a(ErrorInfo.copyFromErrorInfo(errorInfo));
            return;
        }
        Log.e(TAG, "mDeviceConnectListener is NULL");
    }

    @Override // com.oplus.cast.service.sdk.IConnectStateListener
    public void onTalkbackStatus(int i) {
        Log.d(TAG, "onTalkbackStatus " + this.mDeviceConnectListener + "/" + this);
        if (this.mDeviceConnectListener != null) {
            zr2.c("onTalkbackStatus, iStatus=", i, TAG);
            this.mDeviceConnectListener.e();
            return;
        }
        Log.e(TAG, "mDeviceConnectListener is NULL");
    }

    public void setDeviceConnectListener(ph5 ph5) {
        Log.d(TAG, "setDeviceConnectListener " + ph5 + "cast listener: " + this);
        this.mDeviceConnectListener = ph5;
    }
}
