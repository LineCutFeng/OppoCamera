package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class WatermarkCustomInfo {
    private String mInfo;

    public WatermarkCustomInfo() {
        this.mInfo = "";
    }

    @NonNull
    public WatermarkCustomInfo copy(String str) {
        return new WatermarkCustomInfo(str);
    }

    public String getInfo() {
        return this.mInfo;
    }

    public void setInfo(String str) {
        this.mInfo = str;
    }

    @NonNull
    public String toString() {
        return vdo.a(new StringBuilder("WatermarkCustomInfo(info="), this.mInfo, ")");
    }

    public WatermarkCustomInfo(String str) {
        this.mInfo = str;
    }
}
