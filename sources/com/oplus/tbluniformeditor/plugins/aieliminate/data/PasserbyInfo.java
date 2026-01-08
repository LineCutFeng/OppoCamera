package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Pair;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class PasserbyInfo {
    public static final int DEFAULT_EXTRACT_FLAG = -1;
    private static final String TAG = e93.d("PasserbyInfo");
    private List<LayerInfo> mLayerInfoList;
    private final SegmentResult mSegmentResult;

    public PasserbyInfo() {
        this.mSegmentResult = null;
        this.mLayerInfoList = null;
    }

    private Pair<Integer, Integer> findLayerCenterPix(int i, Rect rect) {
        int centerY = rect.centerY();
        int i2 = rect.right;
        int i3 = rect.left;
        int i4 = i3;
        while (i3 < rect.right) {
            if (isTheLayer(i, i3, centerY)) {
                i2 = Math.min(i3, i2);
                i4 = Math.max(i3, i4);
            }
            i3++;
        }
        return new Pair<>(Integer.valueOf((i2 + i4) / 2), Integer.valueOf(centerY));
    }

    private List<LayerInfo> getExistPasserbyLayerInfoList() {
        ArrayList arrayList = new ArrayList();
        for (LayerInfo layerInfo : this.mLayerInfoList) {
            if (layerInfo.isPasserby() && !layerInfo.isEliminated()) {
                arrayList.add(layerInfo);
            }
        }
        return arrayList;
    }

    private boolean isTheLayer(int i, int i2, int i3) {
        if (this.mSegmentResult.getMaskArray()[(this.mSegmentResult.getMask().getWidth() * i3) + i2] == ((byte) i)) {
            return true;
        }
        return false;
    }

    public List<Integer> getExistPasserbyLayerIds() {
        ArrayList arrayList = new ArrayList();
        for (LayerInfo layerInfo : getExistPasserbyLayerInfoList()) {
            arrayList.add(Integer.valueOf(layerInfo.getId()));
        }
        return arrayList;
    }

    public List<LayerInfo> getLayerInfoList() {
        return this.mLayerInfoList;
    }

    public PointF getMaxPasserbyCenterPosition() {
        if (this.mLayerInfoList == null || this.mSegmentResult == null) {
            return null;
        }
        LayerInfo layerInfo = new LayerInfo();
        float f = 0.0f;
        for (LayerInfo layerInfo2 : this.mLayerInfoList) {
            RectF maskRect = layerInfo2.getMaskRect();
            if (maskRect != null) {
                if (maskRect.height() * maskRect.width() > f) {
                    f = maskRect.height() * maskRect.width();
                    layerInfo = layerInfo2;
                }
            }
        }
        Rect segmentRect = layerInfo.getSegmentRect(this.mSegmentResult.getMask().getWidth(), this.mSegmentResult.getMask().getHeight(), -1);
        if (segmentRect == null) {
            cj0.m(TAG, "[getMaxPasserbyCenterPosition] can't get segmentRect, so return null", null);
            return null;
        }
        Pair<Integer, Integer> findLayerCenterPix = findLayerCenterPix(layerInfo.getId(), segmentRect);
        String str = TAG;
        cj0.c(str, "[getMaxPasserbyCenterPosition] tipsLayer: " + layerInfo + ", centerX: " + findLayerCenterPix.first + ", centerY: " + findLayerCenterPix.second);
        return new PointF(((float) ((Integer) findLayerCenterPix.first).intValue()) / ((float) this.mSegmentResult.getMask().getWidth()), ((float) ((Integer) findLayerCenterPix.second).intValue()) / ((float) this.mSegmentResult.getMask().getHeight()));
    }

    public SegmentResult getSegmentResult() {
        return this.mSegmentResult;
    }

    public boolean isPasserbyExist() {
        if (this.mLayerInfoList == null) {
            return false;
        }
        return !getExistPasserbyLayerIds().isEmpty();
    }

    public void setLayerInfoList(List<LayerInfo> list) {
        this.mLayerInfoList = list;
    }

    public PasserbyInfo(SegmentResult segmentResult, List<LayerInfo> list) {
        this.mSegmentResult = segmentResult;
        this.mLayerInfoList = list;
    }
}
