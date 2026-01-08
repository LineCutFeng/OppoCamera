package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.client.PaintingCallback;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.aiunit.vision.yge;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.CommonInpaintClient;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.IInpaintClient;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.inpaintclient.MeowaiInpaintClient;
import com.oplus.wrapper.os.SystemProperties;

/* loaded from: classes12.dex */
public class AICompleteClient {
    public static final int COMPLETE_PROGRESS_ZERO = 0;
    private static final int COMPLETE_REQUEST = 1;
    private static final int COMPLETE_TIMEOUT = 20;
    public static final int DEFAULT_DILATE_PIXEL = 0;
    private static final int ERROR_REACH_DAY_LIMIT = 3000429;
    private static final int ERROR_SERVICE_BUSY = 429;
    public static final int FINAL_COMPLETE_RESULT = 1;
    public static final int FIRST_COMPLETE_RESULT = 0;
    private static final int PRE_COMPLETE_REQUEST = 0;
    private static final int SENSITIVE_CONTENT_CODE = 3000603;
    private static final String TAG = e93.d("AICompleteClient");
    private final IInpaintClient mClient;

    /* loaded from: classes12.dex */
    public interface CompleteListener {
        void onComplete(int i, InpaintingResult inpaintingResult);

        void onProgress(int i);
    }

    public AICompleteClient(Context context) {
        boolean z = SystemProperties.getBoolean(Constant.PROP_AI_LEIMINATE_RM_DEBUG, false);
        boolean a2 = AppFeatureProviderUtils.a(context.getContentResolver(), Constant.AI_LEIMINATE_RM, false);
        String str = TAG;
        cj0.c(str, "[AICompleteClient] isPropSupport: " + z + ", isSupportRMClient: " + a2);
        if (z || a2) {
            cj0.c(str, "[AICompleteClient] mClient is MeowaiInpaintClient for RM!!!");
            this.mClient = new MeowaiInpaintClient(context);
            return;
        }
        cj0.c(str, "[AICompleteClient] mClient is CommonInpaintClient");
        this.mClient = new CommonInpaintClient(context);
    }

    public void complete(@NonNull final Bitmap bitmap, Bitmap bitmap2, @NonNull Bitmap bitmap3, Bitmap bitmap4, SegmentData segmentData, boolean z, boolean z2, final CompleteListener completeListener) {
        int i;
        try {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            String str = TAG;
            cj0.c(str, "[complete] start, isOnlyPreComplete: " + z);
            if (z) {
                i = 0;
            } else {
                i = 1;
            }
            this.mClient.processStageAsync(bitmap, bitmap3, bitmap2, segmentData, i, new PaintingCallback() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.engine.AICompleteClient.1
                @Override // com.oplus.aiunit.eraser.client.PaintingCallback
                public void onComplete(int i2, InpaintingResult inpaintingResult) {
                    if (!(BitmapUtil.b(bitmap) || bitmap.getColorSpace() == null || inpaintingResult == null || inpaintingResult.getImg() == null)) {
                        inpaintingResult.getImg().setColorSpace(bitmap.getColorSpace());
                    }
                    String str2 = AICompleteClient.TAG;
                    cj0.c(str2, "[complete] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms, stage: " + i2 + ", result: " + inpaintingResult);
                    completeListener.onComplete(i2, inpaintingResult);
                }

                @Override // com.oplus.aiunit.eraser.client.PaintingCallback
                public void onProgress(int i2) {
                    completeListener.onProgress(i2);
                }
            }, bitmap4, 20, Boolean.valueOf(z2));
        } catch (Exception e) {
            String str2 = TAG;
            String message = e.getMessage();
            cj0.f(str2 + "[complete] error, ", message, null);
        }
    }

    public Bitmap expendBitmap(Bitmap bitmap) {
        try {
            return this.mClient.expandBitmap(bitmap);
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[expandBitmap] error, "), TAG, null);
            return null;
        }
    }

    public void init() {
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mClient.init();
            String str = TAG;
            cj0.c(str, "[init] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } catch (Exception e) {
            yge.b(e, new StringBuilder("[init] error, "), TAG, null);
        }
    }

    public boolean isContentSensitive(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getSpecificCode() == 3000603 || inpaintingResult.getSpecificCode() == ErrorCode.kErrorOperationNoPerm.value()) {
            return true;
        }
        return false;
    }

    public boolean isHighTemperatureError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorHighTemperature.value()) {
            return true;
        }
        return false;
    }

    public boolean isLowMemoryError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorLowMemory.value()) {
            return true;
        }
        return false;
    }

    public boolean isLowPowerError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorLowBattery.value()) {
            return true;
        }
        return false;
    }

    public boolean isNetworkError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.KErrorNetworkUnavailable.value() || inpaintingResult.getCode() == ErrorCode.kErrorNoInternet.value()) {
            return true;
        }
        return false;
    }

    public boolean isOverloadError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorOverload.value()) {
            return true;
        }
        return false;
    }

    public boolean isPowerSaveModelError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorLowPowerSaveModel.value()) {
            return true;
        }
        return false;
    }

    public boolean isProcessError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getCode() == ErrorCode.kErrorProcessFail.value()) {
            return true;
        }
        return false;
    }

    public boolean isReachDayLimit(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getSpecificCode() == ERROR_REACH_DAY_LIMIT) {
            return true;
        }
        return false;
    }

    public boolean isServiceBusyError(InpaintingResult inpaintingResult) {
        if (inpaintingResult.getSpecificCode() == 429) {
            return true;
        }
        return false;
    }

    @WorkerThread
    public void release() {
        this.mClient.destroy();
    }

    public void stopCurrent() {
        this.mClient.stopAsync();
    }
}
