package com.oplus.tbluniformeditor.plugins.watermark.data;

import android.os.Build;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class WatermarkDevice {
    @NonNull
    private String mDeviceName;
    private boolean mIsHasselDevice;
    private int mSubWatermarkType;

    public WatermarkDevice() {
        this.mIsHasselDevice = false;
        this.mDeviceName = Build.MODEL;
        this.mSubWatermarkType = 0;
    }

    @NonNull
    public WatermarkDevice copy(boolean z, @NonNull String str, int i) {
        return new WatermarkDevice(z, str, i);
    }

    @NonNull
    public String getDeviceName() {
        return this.mDeviceName;
    }

    public int getSubWatermarkType() {
        return this.mSubWatermarkType;
    }

    public boolean isHasselDevice() {
        return this.mIsHasselDevice;
    }

    public void setDeviceName(String str) {
        this.mDeviceName = str;
    }

    public void setIsHasselDevice(Boolean bool) {
        this.mIsHasselDevice = bool.booleanValue();
    }

    public void setSubWatermarkType(int i) {
        this.mSubWatermarkType = i;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDevice(isHasselDevice=");
        sb.append(this.mIsHasselDevice);
        sb.append(", deviceName=");
        return vdo.a(sb, this.mDeviceName, ")");
    }

    public WatermarkDevice(boolean z, @NonNull String str, int i) {
        this.mIsHasselDevice = false;
        String str2 = Build.MODEL;
        this.mIsHasselDevice = z;
        this.mDeviceName = str;
        this.mSubWatermarkType = i;
    }
}
