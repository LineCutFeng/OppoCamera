package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.eraser.data.SegmentTags;
import com.oplus.aiunit.eraser.data.SegmentationResult;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentState;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationMetadata;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AISegmentationClient;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public class SegmentRequester implements IExecuteRequester {
    private static final float ELIMINATE_SEGMENTATION_IMAGE_RATIO = 3.0f;
    private static final String TAG = e93.d("SegmentRequester");
    private static final long TIME_INTER = 100;
    private final AtomicBoolean mIsCancelled = new AtomicBoolean(false);
    private final boolean mIsLocalAntiSpamEnable;
    private final String mOcrContent;
    private final AISegmentationClient mSegmentClient;
    private final AIEliminateEngine.SegmentListener mSegmentListener;
    private final Bitmap mSrcBitmap;

    public SegmentRequester(@NonNull AISegmentationClient aISegmentationClient, @NonNull AIEliminateEngine.SegmentListener segmentListener, @NonNull Bitmap bitmap, String str, boolean z) {
        this.mSegmentListener = segmentListener;
        this.mSegmentClient = aISegmentationClient;
        this.mSrcBitmap = bitmap;
        this.mOcrContent = str;
        this.mIsLocalAntiSpamEnable = z;
    }

    private void cancelSegment() {
        this.mSegmentClient.stopCurrent();
    }

    private void handleSegmentError(SegmentationResult segmentationResult, int[] iArr, CountDownLatch countDownLatch) {
        SegmentState segmentState;
        if (segmentationResult == null) {
            cj0.f(TAG, "segmentation result is null", null);
            segmentState = SegmentState.ERROR_PROCESS;
        } else {
            String str = TAG;
            cj0.f(str, "errorCodeProcessor code = " + segmentationResult.getCode() + ", specificCode = " + segmentationResult.getSpecificCode(), null);
            if (this.mSegmentClient.isNetworkError(segmentationResult)) {
                segmentState = SegmentState.ERROR_NETWORK_UNAVAILABLE;
            } else if (this.mSegmentClient.isServiceBusyError(segmentationResult)) {
                segmentState = SegmentState.ERROR_SERVICE_BUSY;
            } else if (this.mSegmentClient.isLowPowerError(segmentationResult)) {
                segmentState = SegmentState.ERROR_LOW_POWER;
            } else if (this.mSegmentClient.isProcessError(segmentationResult)) {
                segmentState = SegmentState.ERROR_PROCESS;
            } else if (this.mSegmentClient.isHighTemperatureError(segmentationResult)) {
                segmentState = SegmentState.ERROR_HIGH_TEMPERATURE;
            } else if (this.mSegmentClient.isLowMemoryError(segmentationResult)) {
                segmentState = SegmentState.ERROR_LOW_MEMORY;
            } else if (this.mSegmentClient.isOverloadError(segmentationResult)) {
                segmentState = SegmentState.ERROR_OVERLOAD;
            } else if (this.mSegmentClient.isPowerSaveModelError(segmentationResult)) {
                segmentState = SegmentState.ERROR_POWER_SAVE_MODEL;
            } else if (this.mSegmentClient.isReachDayLimit(segmentationResult)) {
                segmentState = SegmentState.ERROR_REACH_DAY_LIMIT;
            } else {
                segmentState = SegmentState.ERROR_PROCESS;
            }
        }
        cj0.f(TAG, "[handleSegmentError] segment error", null);
        cancelSegment();
        if (segmentationResult == null) {
            sendState(segmentState, null, 0);
        } else {
            sendState(segmentState, new SegmentationInfo(null, false, false, false, segmentationResult.getCode(), segmentationResult.getSpecificCode(), segmentationResult.getMsg()), 0);
        }
        iArr[0] = 1;
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public void handleSegmentResult(SegmentationResult segmentationResult, int[] iArr, CountDownLatch countDownLatch) {
        SegmentationInfo segmentationInfo;
        if (segmentationResult != null) {
            String str = TAG;
            cj0.c(str, "segment code = " + segmentationResult.getCode());
            cj0.c(str, "segment specific code = " + segmentationResult.getSpecificCode());
            cj0.c(str, "segment msg: " + segmentationResult.getMsg());
            if (isSizeSupport(this.mSrcBitmap.getWidth(), this.mSrcBitmap.getHeight())) {
                SegmentResult parseMask = parseMask(segmentationResult);
                if (parseMask == null) {
                    cj0.f(str, "[handleSegmentResult] parseMask error, process result is:" + segmentationResult, null);
                }
                segmentationInfo = new SegmentationInfo(parseMask, this.mSegmentClient.isContentSensitive(segmentationResult), this.mSegmentClient.isContentDoubtful(segmentationResult), true, segmentationResult.getCode(), segmentationResult.getSpecificCode(), segmentationResult.getMsg());
            } else {
                segmentationInfo = new SegmentationInfo(null, this.mSegmentClient.isContentSensitive(segmentationResult), this.mSegmentClient.isContentDoubtful(segmentationResult), false, segmentationResult.getCode(), segmentationResult.getSpecificCode(), segmentationResult.getMsg());
            }
            if (segmentationInfo.isSuccess()) {
                if (segmentationInfo.isContentSensitive()) {
                    cj0.f(str, "[handleSegmentResult] content not support", null);
                    sendState(SegmentState.ERROR_CONTENT_NOT_SUPPORT, segmentationInfo, 0);
                } else {
                    sendState(SegmentState.SUCCESS, segmentationInfo, 0);
                }
                iArr[0] = 0;
                countDownLatch.countDown();
                return;
            }
            handleSegmentError(segmentationResult, iArr, countDownLatch);
            return;
        }
        handleSegmentError(null, iArr, countDownLatch);
    }

    private boolean isSizeSupport(int i, int i2) {
        int min = Math.min(i, i2);
        int max = Math.max(i, i2);
        if (min > 0 && ((float) max) / ((float) min) <= 3.0f) {
            return true;
        }
        return false;
    }

    private SegmentResult parseMask(@NonNull SegmentationResult segmentationResult) {
        Bitmap bitmap = segmentationResult.getBitmap();
        if (bitmap == null) {
            cj0.f(TAG, "[parseMask] error, mask is null", null);
            return null;
        }
        SegmentData data = segmentationResult.getData();
        if (data == null) {
            cj0.f(TAG, "[parseMask] error, segmentData is null", null);
            return null;
        }
        SegmentTags tags = data.getTags();
        if (tags == null) {
            cj0.f(TAG, "[parseMask] error, segmentTags is null", null);
            return null;
        }
        List<String> en = tags.getEn();
        if (en == null || en.isEmpty()) {
            cj0.f(TAG, "[parseMask] error, segmentTags is null or empty", null);
            return null;
        }
        List<Integer> ids = data.getIds();
        if (ids == null || ids.isEmpty()) {
            cj0.f(TAG, "[parseMask] error, segmentIds is null or empty", null);
            return null;
        }
        byte[] convertMaskToByteArray = EliminateMaskHelper.convertMaskToByteArray(bitmap);
        if (convertMaskToByteArray.length == 0) {
            cj0.f(TAG, "[parseMask] error, maskArray is empty", null);
            return null;
        }
        int[] parseLayerArea = EliminateMaskHelper.parseLayerArea(convertMaskToByteArray, en.size());
        if (parseLayerArea == null || parseLayerArea.length == 0) {
            cj0.f(TAG, "[parseMask] error, mask areas is null or empty", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ids.size(); i++) {
            int intValue = ids.get(i).intValue();
            if (en.get(i) != null) {
                arrayList.add(new SegmentationLayer(parseLayerArea[intValue], intValue, en.get(i)));
            }
        }
        return new SegmentResult(bitmap, convertMaskToByteArray, new SegmentationMetadata(arrayList, segmentationResult.getData()));
    }

    private void segmentPhoto(AISegmentationClient.SegmentListener segmentListener, int[] iArr, CountDownLatch countDownLatch) {
        if (this.mIsCancelled.get()) {
            String str = TAG;
            cj0.f(str, "[segmentPhoto] before segment, is cancelled: " + this.mIsCancelled.get(), null);
            iArr[0] = 321;
            this.mIsCancelled.set(false);
            countDownLatch.countDown();
            return;
        }
        this.mSegmentClient.segment(this.mSrcBitmap, this.mOcrContent, this.mIsLocalAntiSpamEnable, segmentListener);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001c, code lost:
        r0 = com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.TAG;
        com.oplus.aiunit.vision.cj0.f(r0, "[segmentPhotoSync] during segment, is cancelled: " + r6.mIsCancelled.get(), null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void segmentPhotoSync() {
        /*
            r6 = this;
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r1 = -1
            int[] r1 = new int[]{r1}
            com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester$1 r2 = new com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester$1
            r2.<init>(r1, r0)
            r6.segmentPhoto(r2, r1, r0)
        L_0x0013:
            r2 = 0
            java.util.concurrent.atomic.AtomicBoolean r3 = r6.mIsCancelled     // Catch: InterruptedException -> 0x0044
            boolean r3 = r3.get()     // Catch: InterruptedException -> 0x0044
            if (r3 == 0) goto L_0x0039
            java.lang.String r0 = com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.TAG     // Catch: InterruptedException -> 0x0044
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: InterruptedException -> 0x0044
            r3.<init>()     // Catch: InterruptedException -> 0x0044
            java.lang.String r4 = "[segmentPhotoSync] during segment, is cancelled: "
            r3.append(r4)     // Catch: InterruptedException -> 0x0044
            java.util.concurrent.atomic.AtomicBoolean r4 = r6.mIsCancelled     // Catch: InterruptedException -> 0x0044
            boolean r4 = r4.get()     // Catch: InterruptedException -> 0x0044
            r3.append(r4)     // Catch: InterruptedException -> 0x0044
            java.lang.String r3 = r3.toString()     // Catch: InterruptedException -> 0x0044
            com.oplus.aiunit.vision.cj0.f(r0, r3, r2)     // Catch: InterruptedException -> 0x0044
            goto L_0x004e
        L_0x0039:
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: InterruptedException -> 0x0044
            r4 = 100
            boolean r3 = r0.await(r4, r3)     // Catch: InterruptedException -> 0x0044
            if (r3 == 0) goto L_0x0013
            goto L_0x004e
        L_0x0044:
            r0 = move-exception
            java.lang.String r3 = com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.TAG
            java.lang.String r0 = r0.getMessage()
            com.oplus.aiunit.vision.cj0.f(r3, r0, r2)
        L_0x004e:
            r0 = 0
            r1 = r1[r0]
            if (r1 != 0) goto L_0x005b
            java.lang.String r1 = com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.TAG
            java.lang.String r2 = "[segmentPhotoSync] result is available, segment success"
            com.oplus.aiunit.vision.cj0.c(r1, r2)
            goto L_0x0062
        L_0x005b:
            java.lang.String r1 = com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.TAG
            java.lang.String r3 = "[segmentPhotoSync] segment fail"
            com.oplus.aiunit.vision.cj0.f(r1, r3, r2)
        L_0x0062:
            java.util.concurrent.atomic.AtomicBoolean r6 = r6.mIsCancelled
            r6.set(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.aieliminate.engine.SegmentRequester.segmentPhotoSync():void");
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void cancel() {
        this.mIsCancelled.set(true);
        cj0.m(TAG, "[cancel] cancel segment requester", null);
        cancelSegment();
        sendState(SegmentState.CANCELED, null, 0);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void execute() {
        sendState(SegmentState.INITIAL, null, 0);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        segmentPhotoSync();
        String str = TAG;
        cj0.c(str, "[execute] whole segment cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
    }

    public void sendState(@NonNull SegmentState segmentState, SegmentationInfo segmentationInfo, int i) {
        this.mSegmentListener.onSegmentStatusChange(new SegmentStatus(segmentState, this, segmentationInfo, i));
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void stop() {
        cj0.c(TAG, "[stop] cancel requester");
        cancel();
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void resume() {
    }
}
