package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.eraser.data.SegmentData;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.CompletionInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateRequesterParams;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateState;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateStatus;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerRecognizeResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.OverlapLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AICompleteClient;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public abstract class MaskEliminateRequester implements IExecuteRequester {
    private static final long COMPLETE_TIME_OUT = 20000;
    private static final int DEFAULT_MASK_SIZE = 512;
    private static final double FULL_COMPLETE_MASK_MAX_AREA_THRESHOLD = 0.8d;
    private static final String TAG = e93.d("MaskEliminateRequester");
    private static final long TIME_INTER = 100;
    protected final EliminateClientManager mClientManager;
    private final AICompleteClient mCompleteClient;
    private final EffectParamsHelper mEffectParamsHelper;
    private final AIEliminateEngine.EliminateListener mEliminateListener;
    private final AtomicBoolean mIsCancelled = new AtomicBoolean(false);
    private volatile int mLastStage = -1;
    protected final EliminateRequesterParams mRequesterParams;

    public MaskEliminateRequester(@NonNull EliminateClientManager eliminateClientManager, @NonNull EliminateRequesterParams eliminateRequesterParams, @NonNull AIEliminateEngine.EliminateListener eliminateListener) {
        this.mClientManager = eliminateClientManager;
        this.mRequesterParams = eliminateRequesterParams;
        this.mEliminateListener = eliminateListener;
        this.mCompleteClient = eliminateClientManager.getCompleteClient();
        this.mEffectParamsHelper = new EffectParamsHelper(eliminateClientManager);
    }

    private void cancelComplete() {
        this.mCompleteClient.stopCurrent();
    }

    private void completeLayers(LayerRecognizeResult layerRecognizeResult, AICompleteClient.CompleteListener completeListener, int[] iArr, CountDownLatch countDownLatch) {
        SegmentData segmentData;
        Bitmap bitmap;
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult != null) {
            Bitmap mask = segmentResult.getMask();
            segmentData = segmentResult.getMaskMetadata().getLabels();
            bitmap = mask;
        } else {
            bitmap = null;
            segmentData = null;
        }
        if (this.mIsCancelled.get()) {
            cj0.f(TAG, "[completeLayers] before complete, is cancelled: " + this.mIsCancelled.get(), null);
            iArr[0] = 321;
            this.mIsCancelled.set(false);
            countDownLatch.countDown();
            return;
        }
        this.mCompleteClient.complete(this.mRequesterParams.getBitmap(), bitmap, layerRecognizeResult.getCompleteMask(), layerRecognizeResult.getPersonMask(), segmentData, layerRecognizeResult.isOnlyPreComplete(), layerRecognizeResult.isCompleteResultExpand(), completeListener);
    }

    private void completeLayersWithTimeout(final LayerRecognizeResult layerRecognizeResult) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final int[] iArr = {-1};
        completeLayers(layerRecognizeResult, new AICompleteClient.CompleteListener() { // from class: com.oplus.tbluniformeditor.plugins.aieliminate.engine.MaskEliminateRequester.1
            @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AICompleteClient.CompleteListener
            public void onComplete(int i, InpaintingResult inpaintingResult) {
                String str = MaskEliminateRequester.TAG;
                cj0.c(str, "[completeLayers] complete stage = " + i);
                if (Thread.currentThread().isInterrupted() || MaskEliminateRequester.this.mIsCancelled.get()) {
                    cj0.c(MaskEliminateRequester.TAG, "[completeLayers] request is inactive, so return");
                    iArr[0] = 321;
                    countDownLatch.countDown();
                    return;
                }
                MaskEliminateRequester.this.handleCompleteResult(i, inpaintingResult, layerRecognizeResult, iArr, countDownLatch);
            }

            @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.AICompleteClient.CompleteListener
            public void onProgress(int i) {
                if (Thread.currentThread().isInterrupted() || MaskEliminateRequester.this.mIsCancelled.get()) {
                    cj0.c(MaskEliminateRequester.TAG, "[completeLayers] request is inactive, so return");
                    iArr[0] = 321;
                    countDownLatch.countDown();
                    return;
                }
                MaskEliminateRequester.this.sendState(EliminateState.COMPLETING, null, null, i, layerRecognizeResult.isOnlyPreComplete(), false, null, null, null);
            }
        }, iArr, countDownLatch);
        long j = 20000;
        boolean z = false;
        while (true) {
            if (j <= 0) {
                break;
            }
            try {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (this.mIsCancelled.get()) {
                    cj0.f(TAG, "[completeLayersWithTimeout] during complete, is cancelled: " + this.mIsCancelled.get(), null);
                    break;
                }
                z = countDownLatch.await(Math.min(j, 100L), TimeUnit.MILLISECONDS);
                if (z) {
                    break;
                }
                j -= SystemClock.elapsedRealtime() - elapsedRealtime;
            } catch (InterruptedException e) {
                cj0.f(TAG, e.getMessage(), null);
            }
        }
        if (!z && !this.mIsCancelled.get()) {
            cj0.f(TAG, "[completeLayersWithTimeout] timeout", null);
            cancelComplete();
            sendState(EliminateState.TIMEOUT, null, null, 0, false, false, null, null, null);
        }
        if (iArr[0] == 0) {
            cj0.c(TAG, "[completeLayersWithTimeout] result is available, complete success");
        } else {
            cj0.f(TAG, "[completeLayersWithTimeout] complete fail", null);
        }
        this.mIsCancelled.set(false);
    }

    private int[] getDefaultMaskSize() {
        float f;
        Bitmap bitmap = this.mRequesterParams.getBitmap();
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        if (min != 0) {
            f = 512.0f / ((float) min);
        } else {
            f = 0.0f;
        }
        return new int[]{(int) (((float) bitmap.getWidth()) * f), (int) (((float) bitmap.getHeight()) * f)};
    }

    private List<Integer> getLayerInfoIdList(List<LayerInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (LayerInfo layerInfo : list) {
            arrayList.add(Integer.valueOf(layerInfo.getId()));
        }
        return arrayList;
    }

    private List<LayerInfo> getPreCompleteLayerInfo(LayerRecognizeResult layerRecognizeResult, Bitmap bitmap) {
        int[] extractBitmapSize = EffectParamsHelper.getExtractBitmapSize(this.mRequesterParams.getBitmap().getWidth(), this.mRequesterParams.getBitmap().getHeight(), this.mRequesterParams.getExtractSize());
        ArrayList arrayList = new ArrayList();
        for (LayerInfo layerInfo : layerRecognizeResult.getLayerInfoList()) {
            RectF maskRect = layerInfo.getMaskRect();
            if (maskRect == null) {
                cj0.m(TAG, "[getPreCompleteLayerInfo] maskRect is null", null);
                return null;
            }
            Rect rect = new Rect((int) maskRect.left, (int) maskRect.top, (int) maskRect.right, (int) maskRect.bottom);
            LayerInfo layerInfo2 = new LayerInfo();
            layerInfo2.setId(layerInfo.getId());
            layerInfo2.setContentBitmap(BitmapUtil.e(Bitmap.createScaledBitmap(bitmap, extractBitmapSize[0], extractBitmapSize[1], false), rect));
            arrayList.add(layerInfo2);
        }
        return arrayList;
    }

    private void handleCompleteError(InpaintingResult inpaintingResult, int[] iArr, CountDownLatch countDownLatch) {
        EliminateState eliminateState;
        if (inpaintingResult == null) {
            cj0.f(TAG, "inpainting result is null", null);
            eliminateState = EliminateState.ERROR_PROCESS;
        } else {
            String str = TAG;
            cj0.f(str, "errorCodeProcessor code = " + inpaintingResult.getCode() + ", specificCode = " + inpaintingResult.getSpecificCode(), null);
            if (this.mCompleteClient.isNetworkError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_NETWORK_UNAVAILABLE;
            } else if (this.mCompleteClient.isServiceBusyError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_SERVICE_BUSY;
            } else if (this.mCompleteClient.isLowPowerError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_LOW_POWER;
            } else if (this.mCompleteClient.isProcessError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_PROCESS;
            } else if (this.mCompleteClient.isHighTemperatureError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_HIGH_TEMPERATURE;
            } else if (this.mCompleteClient.isLowMemoryError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_LOW_MEMORY;
            } else if (this.mCompleteClient.isOverloadError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_OVERLOAD;
            } else if (this.mCompleteClient.isPowerSaveModelError(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_POWER_SAVE_MODEL;
            } else if (this.mCompleteClient.isReachDayLimit(inpaintingResult)) {
                eliminateState = EliminateState.ERROR_REACH_DAY_LIMIT;
            } else {
                eliminateState = EliminateState.ERROR_PROCESS;
            }
        }
        cj0.f(TAG, "[handleCompleteError] complete error", null);
        cancelComplete();
        if (inpaintingResult == null) {
            sendState(eliminateState, null, null, 0, false, false, null, null, null);
        } else {
            sendState(eliminateState, null, new CompletionInfo(null, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, false, false, null, null, null);
        }
        iArr[0] = 1;
        countDownLatch.countDown();
    }

    /* access modifiers changed from: private */
    public void handleCompleteResult(int i, InpaintingResult inpaintingResult, LayerRecognizeResult layerRecognizeResult, int[] iArr, CountDownLatch countDownLatch) {
        Bitmap bitmap;
        int i2;
        if (inpaintingResult != null) {
            String str = TAG;
            cj0.c(str, "complete code = " + inpaintingResult.getCode());
            cj0.c(str, "complete specific code = " + inpaintingResult.getSpecificCode());
            cj0.c(str, "complete msg: " + inpaintingResult.getMsg());
            if (this.mCompleteClient.isContentSensitive(inpaintingResult)) {
                cj0.f(str, "[handleCompleteResult] content not support", null);
                cancelComplete();
                sendState(EliminateState.ERROR_CONTENT_NOT_SUPPORT, null, new CompletionInfo(null, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, false, false, null, null, null);
                iArr[0] = 1;
                countDownLatch.countDown();
                return;
            }
            i2 = 1;
            bitmap = inpaintingResult.getImg();
        } else {
            i2 = 1;
            bitmap = null;
        }
        if (bitmap == null) {
            cj0.f(TAG, "inpainting result image is null", null);
            handleCompleteError(inpaintingResult, iArr, countDownLatch);
        } else if (i == i2 && layerRecognizeResult.isOnlyPreComplete()) {
            sendState(EliminateState.PRE_COMPLETE, getPreCompleteLayerInfo(layerRecognizeResult, bitmap), new CompletionInfo(null, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, true, false, null, null, null);
            sendState(EliminateState.SUCCESS, null, new CompletionInfo(bitmap, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, true, false, null, layerRecognizeResult.getTextMask(), getLayerInfoIdList(layerRecognizeResult.getLayerInfoList()));
            iArr[0] = 0;
            countDownLatch.countDown();
        } else if (i == 0) {
            sendState(EliminateState.PRE_COMPLETE, getPreCompleteLayerInfo(layerRecognizeResult, bitmap), new CompletionInfo(bitmap, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, false, false, null, null, null);
        } else if (i == i2 && this.mLastStage == 0) {
            sendState(EliminateState.SUCCESS, null, new CompletionInfo(bitmap, inpaintingResult.getCode(), inpaintingResult.getSpecificCode(), inpaintingResult.getMsg()), 0, false, false, null, layerRecognizeResult.getTextMask(), getLayerInfoIdList(layerRecognizeResult.getLayerInfoList()));
            iArr[0] = 0;
            countDownLatch.countDown();
        } else {
            handleCompleteError(inpaintingResult, iArr, countDownLatch);
        }
        this.mLastStage = i;
    }

    /* access modifiers changed from: private */
    public void sendState(@NonNull EliminateState eliminateState, List<LayerInfo> list, CompletionInfo completionInfo, int i, boolean z, boolean z2, String str, Bitmap bitmap, List<Integer> list2) {
        this.mEliminateListener.onEliminateStatusChange(new EliminateStatus(eliminateState, this, completionInfo, list, i, z, z2, str, bitmap, list2));
    }

    private boolean updateLayerInfo(LayerRecognizeResult layerRecognizeResult) {
        for (LayerInfo layerInfo : layerRecognizeResult.getLayerInfoList()) {
            if (layerInfo.getMaskRect() == null || layerInfo.getMaskRect().isEmpty()) {
                LayerInfo extractSelectedLayer = this.mEffectParamsHelper.extractSelectedLayer(this.mRequesterParams.getBitmap(), layerRecognizeResult.getCompleteMask(), layerRecognizeResult.isCompleteResultExpand(), this.mRequesterParams.getExtractSize());
                if (extractSelectedLayer != null) {
                    updateLnsInfo(extractSelectedLayer, layerInfo);
                } else {
                    cj0.f(TAG, "[updateLayerInfo] extractSelectLayer error", null);
                    return false;
                }
            }
        }
        return true;
    }

    private void updateLnsInfo(LayerInfo layerInfo, LayerInfo layerInfo2) {
        layerInfo2.setMaskBitmap(layerInfo.getMaskBitmap());
        layerInfo2.setContentBitmap(layerInfo.getContentBitmap());
        layerInfo2.setPoints(layerInfo.getPoints());
        layerInfo2.setMaskRect(layerInfo.getMaskRect());
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void cancel() {
        this.mIsCancelled.set(true);
        cj0.m(TAG, "[cancel] cancel complete requester", null);
        cancelComplete();
        sendState(EliminateState.CANCELED, null, null, 0, false, false, null, null, null);
    }

    public Bitmap createMask() {
        int i;
        int i2;
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult == null || segmentResult.getMask() == null) {
            int[] defaultMaskSize = getDefaultMaskSize();
            i = defaultMaskSize[0];
            i2 = defaultMaskSize[1];
        } else {
            i = segmentResult.getMask().getWidth();
            i2 = segmentResult.getMask().getHeight();
            if (Math.min(i, i2) < 512) {
                int[] defaultMaskSize2 = getDefaultMaskSize();
                i = defaultMaskSize2[0];
                i2 = defaultMaskSize2[1];
            }
        }
        return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester
    public void execute() {
        sendState(EliminateState.INITIAL, null, null, 0, false, false, null, null, null);
        this.mLastStage = -1;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        LayerRecognizeResult recognizeLayer = recognizeLayer();
        if (recognizeLayer == null) {
            cj0.f(TAG, "[execute] nothing is recognized", null);
            sendState(EliminateState.CANCELED, null, null, 0, false, false, null, null, null);
        } else if (recognizeLayer.isRefuseEliminate()) {
            cj0.f(TAG, "[execute] refuse to eliminate", null);
            sendState(EliminateState.REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON, null, null, 0, false, false, null, null, null);
        } else if (recognizeLayer.getCompleteMaskArea() <= 0 || recognizeLayer.getCompleteMaskArea() > 2) {
            sendState(EliminateState.LAYER_RECOGNIZE_START, null, null, 0, false, recognizeLayer.isLayerSelected(), null, null, null);
            if (!updateLayerInfo(recognizeLayer)) {
                cj0.f(TAG, "[execute] can't updateLayer info, send error_process state", null);
                sendState(EliminateState.ERROR_PROCESS, null, null, 0, false, recognizeLayer.isCompleteResultExpand(), null, null, null);
                return;
            }
            sendState(EliminateState.LAYER_RECOGNIZED, recognizeLayer.getLayerInfoList(), null, 0, false, recognizeLayer.isLayerSelected(), recognizeLayer.getFlagType(), null, null);
            completeLayersWithTimeout(recognizeLayer);
            String str = TAG;
            cj0.c(str, "[execute] whole complete cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        } else {
            cj0.m(TAG, "[execute] complete mask area is illegal", null);
            sendState(EliminateState.CANCELED, null, null, 0, false, false, null, null, null);
        }
    }

    public LayerRecognizeResult getEmptyRecognizeResult(Bitmap bitmap) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LayerInfo());
        return new LayerRecognizeResult(bitmap, null, true, false, false, null, 0, arrayList, "");
    }

    public List<OverlapLayer> getPersonLayersByRatio(List<OverlapLayer> list, float f, float f2) {
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : list) {
            if (overlapLayer.getSegmentationLayer().isPerson() && overlapLayer.getOverlapAreaRatio() >= f && overlapLayer.getOverlapAreaRatio() <= f2) {
                arrayList.add(overlapLayer);
            }
        }
        return arrayList;
    }

    public Bitmap getPersonMask() {
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult == null) {
            cj0.m(TAG, "[getPersonMask] segmentResult is null", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SegmentationLayer segmentationLayer : segmentResult.getMaskMetadata().getLayers()) {
            if (segmentationLayer.isPerson()) {
                arrayList.add(Integer.valueOf(segmentationLayer.getMaskFlag()));
            }
        }
        return EliminateMaskFilter.filterAlpha8Layer(segmentResult.getMaskArray(), segmentResult.getMask().getWidth(), segmentResult.getMask().getHeight(), arrayList, true);
    }

    public boolean isMaskAreaTooBig(int i) {
        int i2;
        int i3;
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult == null || segmentResult.getMask() == null) {
            int[] defaultMaskSize = getDefaultMaskSize();
            int i4 = defaultMaskSize[0];
            i3 = defaultMaskSize[1];
            i2 = i4;
        } else {
            i2 = segmentResult.getMask().getWidth();
            i3 = segmentResult.getMask().getHeight();
        }
        if (((double) (((float) i) / ((float) (i2 * i3)))) > FULL_COMPLETE_MASK_MAX_AREA_THRESHOLD) {
            return true;
        }
        return false;
    }

    public abstract LayerRecognizeResult recognizeLayer();

    public Bitmap resizePathMaskIfNeed(Bitmap bitmap) {
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (!(segmentResult == null || segmentResult.getMask() == null)) {
            int width = segmentResult.getMask().getWidth();
            int height = segmentResult.getMask().getHeight();
            if (Math.min(width, height) < 512) {
                return Bitmap.createScaledBitmap(bitmap, width, height, true);
            }
        }
        return bitmap;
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
