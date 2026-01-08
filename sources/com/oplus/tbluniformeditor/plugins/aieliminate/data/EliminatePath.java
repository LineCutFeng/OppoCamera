package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class EliminatePath {
    private List<PointF> mPoints = new ArrayList();
    private float mStrokeWidth = 1.0f;

    public void addPoint(PointF pointF) {
        this.mPoints.add(pointF);
    }

    public List<PointF> getPoints() {
        return this.mPoints;
    }

    public float getStrokeWidth() {
        return this.mStrokeWidth;
    }

    public void setPoints(List<PointF> list) {
        this.mPoints = list;
    }

    public void setStrokeWidth(float f) {
        this.mStrokeWidth = f;
    }
}
