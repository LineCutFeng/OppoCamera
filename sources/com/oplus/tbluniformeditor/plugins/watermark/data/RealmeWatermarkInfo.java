package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;

/* loaded from: classes4.dex */
public class RealmeWatermarkInfo {
    private WatermarkColorInfo mColorInfo;
    private WatermarkDirectorFilterInfo mDirectorFilterInfo;
    private WatermarkFilterInfo mFilter;

    public RealmeWatermarkInfo() {
        this.mFilter = null;
        this.mColorInfo = null;
        this.mDirectorFilterInfo = null;
    }

    @NonNull
    public final RealmeWatermarkInfo copy(WatermarkFilterInfo watermarkFilterInfo, WatermarkColorInfo watermarkColorInfo, WatermarkDirectorFilterInfo watermarkDirectorFilterInfo) {
        return new RealmeWatermarkInfo(watermarkFilterInfo, watermarkColorInfo, watermarkDirectorFilterInfo);
    }

    public WatermarkColorInfo getColorInfo() {
        return this.mColorInfo;
    }

    public WatermarkDirectorFilterInfo getDirectorFilterInfo() {
        return this.mDirectorFilterInfo;
    }

    public WatermarkFilterInfo getFilter() {
        return this.mFilter;
    }

    public void setColorInfo(WatermarkColorInfo watermarkColorInfo) {
        this.mColorInfo = watermarkColorInfo;
    }

    public void setDirectorFilterInfo(WatermarkDirectorFilterInfo watermarkDirectorFilterInfo) {
        this.mDirectorFilterInfo = watermarkDirectorFilterInfo;
    }

    public void setFilter(WatermarkFilterInfo watermarkFilterInfo) {
        this.mFilter = watermarkFilterInfo;
    }

    @NonNull
    public String toString() {
        return "RealmeWatermarkInfo(mFilter=" + this.mFilter + ", mColorInfo=" + this.mColorInfo + ", mDirectorFilterInfo=" + this.mDirectorFilterInfo + ")";
    }

    public RealmeWatermarkInfo(WatermarkFilterInfo watermarkFilterInfo, WatermarkColorInfo watermarkColorInfo, WatermarkDirectorFilterInfo watermarkDirectorFilterInfo) {
        this.mFilter = watermarkFilterInfo;
        this.mColorInfo = watermarkColorInfo;
        this.mDirectorFilterInfo = watermarkDirectorFilterInfo;
    }
}
