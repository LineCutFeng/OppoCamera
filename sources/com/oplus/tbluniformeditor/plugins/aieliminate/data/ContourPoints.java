package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Point;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes12.dex */
public class ContourPoints {
    @SerializedName("maskContourPointList")
    private List<List<Point>> maskContourPointList;

    public ContourPoints(List<List<Point>> list) {
        this.maskContourPointList = list;
    }

    public List<List<Point>> getMaskContourPointList() {
        return this.maskContourPointList;
    }

    public void setMaskContourPointList(List<List<Point>> list) {
        this.maskContourPointList = list;
    }
}
