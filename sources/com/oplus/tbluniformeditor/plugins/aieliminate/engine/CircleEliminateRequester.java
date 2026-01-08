package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.oplus.aiunit.eraser.data.SegmentData;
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
public class CircleEliminateRequester extends MaskEliminateRequester {
    private static final float LAYER_MIN_AREA_IN_USE_SELECT = 0.1f;
    private static final float LAYER_SELECTED_AREA_RATIO_THRESHOLD = 0.85f;
    private static final float PRE_COMPLETE_OVERLAP_WITH_PERSON_MAX_THRESHOLD = 0.05f;
    private static final String TAG = e93.d("CircleEliminateRequester");
    private final boolean mIsInteractiveSegmentationSupport;

    public CircleEliminateRequester(@NonNull EliminateClientManager eliminateClientManager, @NonNull EliminateRequesterParams eliminateRequesterParams, @NonNull AIEliminateEngine.EliminateListener eliminateListener) {
        super(eliminateClientManager, eliminateRequesterParams, eliminateListener);
        this.mIsInteractiveSegmentationSupport = eliminateRequesterParams.isInteractiveSegmentationSupport();
    }

    private String getFlagType(List<OverlapLayer> list) {
        String str = "";
        int i = 0;
        for (OverlapLayer overlapLayer : list) {
            if (overlapLayer.getSegmentationLayer().getMaskArea() > i) {
                int maskArea = overlapLayer.getSegmentationLayer().getMaskArea();
                i = maskArea;
                str = overlapLayer.getSegmentationLayer().getTag();
            }
        }
        return str;
    }

    private List<OverlapLayer> getLayersSelected(List<OverlapLayer> list) {
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : list) {
            if (!overlapLayer.getSegmentationLayer().isBackground() && overlapLayer.getOverlapAreaRatio() > LAYER_SELECTED_AREA_RATIO_THRESHOLD) {
                arrayList.add(overlapLayer);
            }
        }
        return arrayList;
    }

    private List<Integer> getMaskFlags(List<OverlapLayer> list) {
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : list) {
            arrayList.add(Integer.valueOf(overlapLayer.getSegmentationLayer().getMaskFlag()));
        }
        return arrayList;
    }

    private List<OverlapLayer> getPersonOverlapLayer(List<OverlapLayer> list) {
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : list) {
            if (overlapLayer.getSegmentationLayer().isPerson() && overlapLayer.getOverlapAreaRatio() > 0.05f) {
                arrayList.add(overlapLayer);
            }
        }
        return arrayList;
    }

    private Pair<Pair<Bitmap, Integer>, String> getSelectedLayers(List<OverlapLayer> list, Bitmap bitmap, int i, SegmentResult segmentResult) {
        Bitmap bitmap2;
        String str;
        List<OverlapLayer> layersSelected = getLayersSelected(list);
        List<OverlapLayer> personOverlapLayer = getPersonOverlapLayer(list);
        SegmentData labels = segmentResult.getMaskMetadata().getLabels();
        List<Integer> maskFlags = getMaskFlags(layersSelected);
        String str2 = "";
        Pair pair = null;
        if (!layersSelected.isEmpty()) {
            AISignificanceSegmentClient significanceSegmentClient = this.mClientManager.getSignificanceSegmentClient();
            Bitmap bitmap3 = this.mRequesterParams.getBitmap();
            Bitmap mask = segmentResult.getMask();
            if (labels != null) {
                str = labels.toJson();
            } else {
                str = str2;
            }
            bitmap2 = significanceSegmentClient.detect(bitmap3, mask, bitmap, str, maskFlags);
            if (bitmap2 == null) {
                cj0.c(TAG, "[getSelectedLayers] significanceSegment execute fail, use originally selected layer");
                bitmap2 = EliminateMaskFilter.filterAlpha8Layer(segmentResult.getMaskArray(), segmentResult.getMask().getWidth(), segmentResult.getMask().getHeight(), maskFlags, true);
            }
        } else {
            if (!this.mIsInteractiveSegmentationSupport || !personOverlapLayer.isEmpty()) {
                cj0.c(TAG, "[getSelectedLayers] layerSelected is empty and not support interactiveSegment");
            } else if (labels != null) {
                bitmap2 = this.mClientManager.getInteractiveSegmentClient().detect(this.mRequesterParams.getBitmap(), bitmap);
            }
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            cj0.f(TAG, "[getSelectedLayers] no layers selected", null);
            return new Pair<>(null, str2);
        }
        int maskArea = EliminateMaskHelper.getMaskArea(bitmap2);
        if (isLayersTooSmall(maskArea, i)) {
            cj0.f(TAG, "[getSelectedLayers] the selected layers is too small", null);
        } else {
            pair = new Pair(bitmap2, Integer.valueOf(maskArea));
        }
        if (pair != null && !layersSelected.isEmpty()) {
            str2 = getFlagType(layersSelected);
        }
        return new Pair<>(pair, str2);
    }

    private boolean isLayersTooSmall(int i, int i2) {
        if (((float) i2) * 0.1f > ((float) i)) {
            return true;
        }
        return false;
    }

    private boolean isOnlyPreComplete(int i, List<OverlapLayer> list, boolean z) {
        if (this.mRequesterParams.getSegmentationInfo() != null && this.mRequesterParams.getSegmentationInfo().isContentDoubtful()) {
            cj0.c(TAG, "[isOnlyPreComplete] image content is doubtful, so return true");
            return true;
        } else if (isMaskAreaTooBig(i)) {
            cj0.c(TAG, "[isOnlyPreComplete] mask area is too big, so return true");
            return true;
        } else {
            List<OverlapLayer> personLayersByRatio = getPersonLayersByRatio(list, 0.0f, 0.05f);
            if (z || !personLayersByRatio.isEmpty()) {
                return false;
            }
            cj0.c(TAG, "[isOnlyPreComplete] mask overlap with person, so return true");
            return true;
        }
    }

    private boolean isRefuseEliminate(List<OverlapLayer> list, boolean z) {
        List<OverlapLayer> personLayersByRatio = getPersonLayersByRatio(list, 0.05f, LAYER_SELECTED_AREA_RATIO_THRESHOLD);
        if (z || personLayersByRatio.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.MaskEliminateRequester
    public LayerRecognizeResult recognizeLayer() {
        Pair pair;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = true;
        Bitmap resizePathMaskIfNeed = resizePathMaskIfNeed(EliminateMaskHelper.drawPath(createMask(), this.mRequesterParams.getPath(), true));
        Bitmap bitmap = null;
        if (resizePathMaskIfNeed == null) {
            cj0.f(TAG, "[recognizeLayer] drawPath error, pathMask is null", null);
            return null;
        }
        SegmentResult segmentResult = this.mRequesterParams.getSegmentationInfo().getSegmentResult();
        if (segmentResult == null) {
            cj0.c(TAG, "[recognizeLayer] segmentResult is null");
            return getEmptyRecognizeResult(resizePathMaskIfNeed);
        } else if (segmentResult.getMask() == null) {
            cj0.f(TAG, "[recognizeLayer] mask is null", null);
            return getEmptyRecognizeResult(resizePathMaskIfNeed);
        } else {
            int maskArea = EliminateMaskHelper.getMaskArea(resizePathMaskIfNeed);
            List<OverlapLayer> calculateOverlapArea = EliminateMaskFilter.calculateOverlapArea(segmentResult, resizePathMaskIfNeed);
            Pair<Pair<Bitmap, Integer>, String> selectedLayers = getSelectedLayers(calculateOverlapArea, resizePathMaskIfNeed, maskArea, segmentResult);
            Object obj = selectedLayers.first;
            if (obj != null) {
                pair = (Pair) obj;
            } else {
                pair = new Pair(resizePathMaskIfNeed, Integer.valueOf(maskArea));
            }
            if (pair.first == resizePathMaskIfNeed) {
                z = false;
            }
            boolean isOnlyPreComplete = isOnlyPreComplete(((Integer) pair.second).intValue(), calculateOverlapArea, z);
            Bitmap textBitmap = this.mRequesterParams.getTextBitmap();
            EliminateTextMaskFilter eliminateTextMaskFilter = new EliminateTextMaskFilter(segmentResult, (Bitmap) pair.first, textBitmap);
            if (textBitmap != null) {
                bitmap = eliminateTextMaskFilter.clearOverlapsArea(textBitmap, (Bitmap) pair.first);
            }
            boolean isRefuseEliminate = isRefuseEliminate(calculateOverlapArea, z);
            String str = TAG;
            cj0.c(str, "[recognizeLayer] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new LayerInfo());
            return new LayerRecognizeResult((Bitmap) pair.first, getPersonMask(), isOnlyPreComplete, z, isRefuseEliminate, bitmap, ((Integer) pair.second).intValue(), arrayList, (String) selectedLayers.second);
        }
    }
}
