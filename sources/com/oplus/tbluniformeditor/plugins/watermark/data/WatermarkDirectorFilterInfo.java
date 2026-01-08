package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class WatermarkDirectorFilterInfo {
    private String mDirectorDesc;
    private String mDirectorFilter;

    public WatermarkDirectorFilterInfo() {
        this.mDirectorFilter = "";
        this.mDirectorDesc = "";
    }

    @NonNull
    public final WatermarkDirectorFilterInfo copy(String str, String str2) {
        return new WatermarkDirectorFilterInfo(str, str2);
    }

    public String getDirectorDesc() {
        return this.mDirectorDesc;
    }

    public String getDirectorFilter() {
        return this.mDirectorFilter;
    }

    public void setDirectorDesc(String str) {
        this.mDirectorDesc = str;
    }

    public void setDirectorFilter(String str) {
        this.mDirectorFilter = str;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDirectorFilterInfo(directorFilter=");
        sb.append(this.mDirectorFilter);
        sb.append(", directorDesc=");
        return vdo.a(sb, this.mDirectorDesc, ")");
    }

    public WatermarkDirectorFilterInfo(String str, String str2) {
        this.mDirectorFilter = str;
        this.mDirectorDesc = str2;
    }
}
