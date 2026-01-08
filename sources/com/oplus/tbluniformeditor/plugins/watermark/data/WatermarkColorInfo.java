package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class WatermarkColorInfo {
    private String mColors;
    private boolean mIsUseBlackBackground;

    public WatermarkColorInfo() {
        this.mIsUseBlackBackground = false;
        this.mColors = "";
    }

    @NonNull
    public final WatermarkColorInfo copy(boolean z, String str) {
        return new WatermarkColorInfo(z, str);
    }

    public String getColors() {
        return this.mColors;
    }

    public boolean isUseBlackBackground() {
        return this.mIsUseBlackBackground;
    }

    public void setColors(String str) {
        this.mColors = str;
    }

    public void setIsUseBlackBackground(boolean z) {
        this.mIsUseBlackBackground = z;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkColorInfo(isUseBlackBackground=");
        sb.append(this.mIsUseBlackBackground);
        sb.append(", colors=");
        return vdo.a(sb, this.mColors, ")");
    }

    public WatermarkColorInfo(boolean z, String str) {
        this.mIsUseBlackBackground = z;
        this.mColors = str;
    }
}
