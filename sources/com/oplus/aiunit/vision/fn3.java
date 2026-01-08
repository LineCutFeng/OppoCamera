package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.log.uploader.ResponseWrapper;
import com.oplus.log.uploader.UploadManager;

/* compiled from: CloudNearLog.java */
/* loaded from: classes6.dex */
public final class fn3 implements UploadManager.ReportUploaderListener {
    @Override // com.oplus.log.uploader.UploadManager.ReportUploaderListener
    public final void onReporterFailed(String str, UploadManager.ReportBody reportBody) {
        Log.e("CloudNearLog", "onReporterFailed：" + str);
    }

    @Override // com.oplus.log.uploader.UploadManager.ReportUploaderListener
    public final void onReporterSuccess(ResponseWrapper responseWrapper) {
        Log.d("CloudNearLog", "onReporterSuccess code:" + responseWrapper.getStatusCode() + ", msg:" + responseWrapper.getMessage());
    }
}
