package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.SegmentationCallback;
import com.oplus.aiunit.eraser.client.SegmentationClient;
import com.oplus.aiunit.eraser.data.SegmentationResult;
import com.oplus.aiunit.toolkits.AISettings;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.ijk;
import com.oplus.aiunit.vision.yge;

/* loaded from: classes12.dex */
public class AISegmentationClient {
    private static final int ERROR_REACH_DAY_LIMIT = 3000429;
    private static final int ERROR_SERVICE_BUSY = 429;
    private static final int RUN_TYPE_LOCAL = 0;
    private static final int SENSITIVE_CONTENT_CODE = 3000603;
    private static final String TAG = e93.d("AISegmentationClient");
    private final AIAntiSpamClient mAntiSpamClient;
    private final SegmentationClient mClient;
    private final Context mContext;

    /* loaded from: classes12.dex */
    public interface SegmentListener {
        void onComplete(SegmentationResult segmentationResult);

        void onProgress(int i);
    }

    public AISegmentationClient(Context context) {
        this.mContext = context.getApplicationContext();
        this.mClient = new SegmentationClient(context);
        this.mAntiSpamClient = new AIAntiSpamClient(context);
    }

    private SegmentationResult buildSensitiveSegmentResult() {
        SegmentationResult segmentationResult = new SegmentationResult();
        segmentationResult.setBitmap(null);
        segmentationResult.setCode(0);
        segmentationResult.setSpecificCode(ErrorCode.kErrorOperationNoPerm.value());
        segmentationResult.setMsg("Sensitive content from anti-spam");
        return segmentationResult;
    }

    private boolean isLocalRunType() {
        boolean z = false;
        try {
            if (AISettings.getDetectData(this.mContext, "aigc_segmentation").getRunType() == 0) {
                z = true;
            }
        } catch (Exception e) {
            cj0.f(TAG, "[isLocalRunType] error", e);
        }
        cj0.c(TAG, "[isLocalRunType] isLocalRunType: " + z);
        return z;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$segment$0(SegmentListener segmentListener, Bitmap bitmap, boolean z) {
        if (z) {
            segmentListener.onComplete(buildSensitiveSegmentResult());
        } else {
            performSegment(bitmap, segmentListener);
        }
    }

    private void performSegment(Bitmap bitmap, final SegmentListener segmentListener) {
        cj0.c(TAG, "[performSegment] start");
        try {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mClient.processAsync(bitmap, new SegmentationCallback() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.engine.AISegmentationClient.1
                @Override // com.oplus.aiunit.eraser.client.SegmentationCallback
                public void onComplete(SegmentationResult segmentationResult) {
                    String str = AISegmentationClient.TAG;
                    cj0.c(str, "[performSegment] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + ", result: " + segmentationResult);
                    segmentListener.onComplete(segmentationResult);
                }

                @Override // com.oplus.aiunit.eraser.client.SegmentationCallback
                public void onProgress(int i) {
                    segmentListener.onProgress(i);
                }
            }, true);
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[performSegment] error, "), TAG, null);
        }
    }

    public boolean isContentDoubtful(SegmentationResult segmentationResult) {
        if (segmentationResult == null || segmentationResult.getSpecificCode() != 3000603 || segmentationResult.getBitmap() == null) {
            return false;
        }
        return true;
    }

    public boolean isContentSensitive(SegmentationResult segmentationResult) {
        if (segmentationResult == null) {
            return false;
        }
        if ((segmentationResult.getSpecificCode() == 3000603 && segmentationResult.getBitmap() == null) || segmentationResult.getSpecificCode() == ErrorCode.kErrorOperationNoPerm.value()) {
            return true;
        }
        return false;
    }

    public boolean isHighTemperatureError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorHighTemperature.value()) {
            return true;
        }
        return false;
    }

    public boolean isLowMemoryError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorLowMemory.value()) {
            return true;
        }
        return false;
    }

    public boolean isLowPowerError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorLowBattery.value()) {
            return true;
        }
        return false;
    }

    public boolean isNetworkError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.KErrorNetworkUnavailable.value() || segmentationResult.getCode() == ErrorCode.kErrorNoInternet.value()) {
            return true;
        }
        return false;
    }

    public boolean isOverloadError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorOverload.value()) {
            return true;
        }
        return false;
    }

    public boolean isPowerSaveModelError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorLowPowerSaveModel.value()) {
            return true;
        }
        return false;
    }

    public boolean isProcessError(SegmentationResult segmentationResult) {
        if (segmentationResult.getCode() == ErrorCode.kErrorProcessFail.value()) {
            return true;
        }
        return false;
    }

    public boolean isReachDayLimit(SegmentationResult segmentationResult) {
        if (segmentationResult.getSpecificCode() == ERROR_REACH_DAY_LIMIT) {
            return true;
        }
        return false;
    }

    public boolean isServiceBusyError(SegmentationResult segmentationResult) {
        if (segmentationResult.getSpecificCode() == 429) {
            return true;
        }
        return false;
    }

    @WorkerThread
    public void release() {
        this.mClient.destroy();
        this.mAntiSpamClient.release();
    }

    public void segment(Bitmap bitmap, String str, boolean z, SegmentListener segmentListener) {
        String str2 = TAG;
        cj0.c(str2, "[segment] isLocalAntiSpamEnable: " + z + ",text: " + str);
        if (!z || !isLocalRunType()) {
            cj0.c(str2, "[segment] localAntiSpam is not enable");
            performSegment(bitmap, segmentListener);
            return;
        }
        this.mAntiSpamClient.checkContent(bitmap, str, new ijk(this, segmentListener, bitmap));
    }

    @WorkerThread
    public void stopCurrent() {
        this.mClient.stopAsync();
    }

    public void init() {
    }
}
