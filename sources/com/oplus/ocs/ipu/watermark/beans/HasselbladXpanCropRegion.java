package com.oplus.ocs.ipu.watermark.beans;

import android.graphics.Point;
import android.util.Size;
import androidx.annotation.NonNull;

/* loaded from: classes11.dex */
public class HasselbladXpanCropRegion {
    public static final int HEIGHT_INDEX = 3;
    public static final int LEFT_MARGIN_INDEX = 0;
    public static final int TOP_MARGIN_INDEX = 1;
    public static final int WIDTH_INDEX = 2;
    final int[] mCropRegionArray;

    public HasselbladXpanCropRegion(@NonNull int[] iArr) {
        this.mCropRegionArray = iArr;
    }

    public Point getCropCoordinate() {
        int[] iArr = this.mCropRegionArray;
        return new Point(iArr[0], iArr[1]);
    }

    public Size getCropSize() {
        int[] iArr = this.mCropRegionArray;
        return new Size(iArr[2], iArr[3]);
    }
}
