package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminatePath;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminateRequesterParams;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.LayerRecognizeResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.OverlapLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.PasserbyInfo;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.AIEliminateEngine;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class PasserbyEliminateRequester extends MaskEliminateRequester {
    private static final float MIN_PASSERBY_IS_SELECTED_AREA_RATIO = 0.3f;
    private static final String TAG = e93.d("PasserbyEliminateRequester");

    public PasserbyEliminateRequester(@NonNull EliminateClientManager eliminateClientManager, @NonNull EliminateRequesterParams eliminateRequesterParams, @NonNull AIEliminateEngine.EliminateListener eliminateListener) {
        super(eliminateClientManager, eliminateRequesterParams, eliminateListener);
    }

    private Bitmap getPathMask(EliminatePath eliminatePath) {
        Bitmap createMask = createMask();
        if (eliminatePath.getPoints().size() > 1) {
            return EliminateMaskHelper.drawPath(createMask, eliminatePath, true);
        }
        if (eliminatePath.getPoints().size() == 1) {
            Canvas canvas = new Canvas(createMask);
            PointF pointF = eliminatePath.getPoints().get(0);
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-1);
            paint.setAntiAlias(false);
            paint.setDither(false);
            canvas.drawColor(0);
            canvas.drawCircle(pointF.x, pointF.y, eliminatePath.getStrokeWidth(), paint);
            return createMask;
        }
        cj0.f(TAG, "[getPathMask] error, eliminatePath is invalid", null);
        return null;
    }

    private List<Integer> getSelectedPasserby(PasserbyInfo passerbyInfo, EliminatePath eliminatePath) {
        List<OverlapLayer> calculateOverlapArea = EliminateMaskFilter.calculateOverlapArea(passerbyInfo.getSegmentResult(), resizePathMaskIfNeed(getPathMask(eliminatePath)));
        List<Integer> existPasserbyLayerIds = passerbyInfo.getExistPasserbyLayerIds();
        double strokeWidth = (double) (eliminatePath.getStrokeWidth() / 2.0f);
        double d = 3.141592653589793d * strokeWidth * strokeWidth * 0.30000001192092896d;
        ArrayList arrayList = new ArrayList();
        for (OverlapLayer overlapLayer : calculateOverlapArea) {
            if (existPasserbyLayerIds.contains(Integer.valueOf(overlapLayer.getSegmentationLayer().getMaskFlag())) && (((double) overlapLayer.getOverlapArea()) > d || overlapLayer.getOverlapAreaRatio() > 0.3f)) {
                arrayList.add(Integer.valueOf(overlapLayer.getSegmentationLayer().getMaskFlag()));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.tbluniformeditor.plugins.aieliminate.engine.MaskEliminateRequester
    public LayerRecognizeResult recognizeLayer() {
        PasserbyInfo passerbyInfo = this.mRequesterParams.getPasserbyInfo();
        if (passerbyInfo == null) {
            cj0.f(TAG, "[recognizeLayer] passerbyInfo is null, can't recognize layer", null);
            return null;
        } else if (!passerbyInfo.isPasserbyExist()) {
            cj0.f(TAG, "[recognizeLayer] no passerby exist, can't recognize layer", null);
            return null;
        } else {
            SegmentResult segmentResult = passerbyInfo.getSegmentResult();
            EliminatePath path = this.mRequesterParams.getPath();
            List<Integer> arrayList = new ArrayList<>();
            if (this.mRequesterParams.isEliminateAllPasserby()) {
                arrayList = passerbyInfo.getExistPasserbyLayerIds();
            } else if (path != null) {
                arrayList = getSelectedPasserby(passerbyInfo, path);
            }
            if (arrayList.isEmpty()) {
                cj0.f(TAG, "[recognizeLayer] there are no passerby have been recognized", null);
                return null;
            }
            Bitmap filterAlpha8Layer = EliminateMaskFilter.filterAlpha8Layer(segmentResult.getMaskArray(), segmentResult.getMask().getWidth(), segmentResult.getMask().getHeight(), arrayList, true);
            if (filterAlpha8Layer == null) {
                cj0.f(TAG, "[recognizeLayer] completeMask is null", null);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Integer num : arrayList) {
                int intValue = num.intValue();
                for (LayerInfo layerInfo : passerbyInfo.getLayerInfoList()) {
                    if (layerInfo.getId() == intValue) {
                        arrayList2.add(layerInfo);
                    }
                }
            }
            return new LayerRecognizeResult(filterAlpha8Layer, getPersonMask(), false, true, false, null, 0, arrayList2, "");
        }
    }
}
