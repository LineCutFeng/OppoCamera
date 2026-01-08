package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class WatermarkFilterInfo {
    private String mInfo;

    public WatermarkFilterInfo() {
        this.mInfo = "";
    }

    @NonNull
    public final WatermarkFilterInfo copy(String str) {
        return new WatermarkFilterInfo(str);
    }

    public String getInfo() {
        return this.mInfo;
    }

    public void setInfo(String str) {
        this.mInfo = str;
    }

    @NonNull
    public String toString() {
        return vdo.a(new StringBuilder("WatermarkFilterInfo(info="), this.mInfo, ")");
    }

    public WatermarkFilterInfo(String str) {
        this.mInfo = str;
    }
}
