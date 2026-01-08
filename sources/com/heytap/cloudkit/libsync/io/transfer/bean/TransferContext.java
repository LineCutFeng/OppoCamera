package com.heytap.cloudkit.libsync.io.transfer.bean;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public class TransferContext {
    private CloudKitError abortCloudKitError;
    private Context applicationContext;
    private List<CloudIStopListener> cloudIStopListeners = new CopyOnWriteArrayList();
    private volatile CloudKitError failCloudKitError;
    private volatile boolean isAbort;
    private volatile boolean isFail;
    private volatile boolean isStop;
    private volatile int limitErrorCode;
    private volatile int stopType;

    public TransferContext(Context context) {
        this.applicationContext = context;
    }

    private void callStopListener(int i, int i2) {
        for (CloudIStopListener cloudIStopListener : this.cloudIStopListeners) {
            cloudIStopListener.onStop(i, i2);
        }
    }

    private void resetAbort() {
        this.isAbort = false;
        this.abortCloudKitError = null;
    }

    private void resetFail() {
        this.isFail = false;
        this.failCloudKitError = null;
    }

    private void resetStop() {
        this.isStop = false;
        this.stopType = 0;
        this.limitErrorCode = 0;
        this.cloudIStopListeners.clear();
    }

    public void addCloudIStopListener(CloudIStopListener cloudIStopListener) {
        this.cloudIStopListeners.add(cloudIStopListener);
    }

    public CloudKitError getAbortCloudKitError() {
        return this.abortCloudKitError;
    }

    public Context getContext() {
        return this.applicationContext;
    }

    public CloudKitError getFailCloudKitError() {
        if (this.failCloudKitError == null) {
            return CloudKitError.DOWNLOAD_BIG_FILE_ABORT_SLICE;
        }
        return this.failCloudKitError;
    }

    public int getLimitErrorCode() {
        return this.limitErrorCode;
    }

    public int getStopType() {
        return this.stopType;
    }

    public boolean isAbort() {
        return this.isAbort;
    }

    public boolean isFail() {
        return this.isFail;
    }

    public boolean isStop() {
        return this.isStop;
    }

    public void reset() {
        resetFail();
        resetStop();
        resetAbort();
    }

    public void setAbort(boolean z, CloudKitError cloudKitError) {
        this.abortCloudKitError = cloudKitError;
        this.isAbort = z;
    }

    public void setFail(CloudKitError cloudKitError) {
        this.failCloudKitError = cloudKitError;
        this.isFail = true;
    }

    public void setLimitErrorCode(int i) {
        this.limitErrorCode = i;
    }

    public void setStopType(int i) {
        this.stopType = i;
    }

    public void stop(int i, int i2) {
        this.isStop = true;
        this.stopType = i;
        this.limitErrorCode = i2;
        callStopListener(i, i2);
    }
}
