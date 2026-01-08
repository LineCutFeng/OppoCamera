package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateRequesterParams;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerRecognizeResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.OverlapLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class ManualEliminateRequester extends MaskEliminateRequester {
    private static final float OVERLAP_WITH_PERSON_AREA_RATIO_THRESHOLD = 0.01f;
    private static final float OVERLAP_WITH_TEXT_AREA_RATIO_THRESHOLD = 0.01f;
    private static final String TAG = e93.d("ManualEliminateRequester");

    public ManualEliminateRequester(@NonNull EliminateClientManager eliminateClientManager, @NonNull EliminateRequesterParams eliminateRequesterParams, @NonNull AIEliminateEngine.EliminateListener eliminateListener) {
        super(eliminateClientManager, eliminateRequesterParams, eliminateListener);
    }

    private boolean isOnlyPreComplete(Bitmap bitmap, SegmentResult segmentResult) {
        boolean isMaskAreaTooBig = isMaskAreaTooBig(EliminateMaskHelper.getMaskArea(bitmap));
        boolean isOverlapWithText = new EliminateTextMaskFilter(segmentResult, bitmap, this.mRequesterParams.getTextBitmap()).isOverlapWithText(0.01f);
        List<OverlapLayer> calculateOverlapArea = EliminateMaskFilter.calculateOverlapArea(segmentResult, bitmap);
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : calculateOverlapArea) {
            if (overlapLayer.getSegmentationLayer().isPerson() && overlapLayer.getOverlapAreaRatio() > 0.01f) {
                arrayList.add(overlapLayer);
            }
        }
        boolean z = !arrayList.isEmpty();
        if (isMaskAreaTooBig || isOverlapWithText || z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.MaskEliminateRequester
    public LayerRecognizeResult recognizeLayer() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap resizePathMaskIfNeed = resizePathMaskIfNeed(EliminateMaskHelper.drawPath(createMask(), this.mRequesterParams.getPath(), false));
        Bitmap bitmap = null;
        if (resizePathMaskIfNeed == null) {
            cj0.f(TAG, "[recognizeLayer] drawPath error, pathMask is null", null);
            return null;
        }
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult == null) {
            return getEmptyRecognizeResult(resizePathMaskIfNeed);
        }
        boolean isOnlyPreComplete = isOnlyPreComplete(resizePathMaskIfNeed, segmentResult);
        Bitmap textBitmap = this.mRequesterParams.getTextBitmap();
        EliminateTextMaskFilter eliminateTextMaskFilter = new EliminateTextMaskFilter(segmentResult, resizePathMaskIfNeed, textBitmap);
        if (textBitmap != null) {
            bitmap = eliminateTextMaskFilter.clearOverlapsArea(textBitmap, resizePathMaskIfNeed);
        }
        int maskArea = EliminateMaskHelper.getMaskArea(resizePathMaskIfNeed);
        String str = TAG;
        cj0.c(str, "[recognizeLayer] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LayerInfo());
        return new LayerRecognizeResult(resizePathMaskIfNeed, getPersonMask(), isOnlyPreComplete, false, false, bitmap, maskArea, arrayList, "");
    }
}
