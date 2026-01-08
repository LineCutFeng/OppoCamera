package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class PrivacyWatermarkParams {
    private String mContent;
    private String mCustomInfo;
    @NonNull
    private PrivacyWatermarkStyle mStyle;

    public PrivacyWatermarkParams() {
        this.mStyle = PrivacyWatermarkStyle.REGISTER;
        this.mContent = "";
        this.mCustomInfo = "";
    }

    @NonNull
    public PrivacyWatermarkParams copy(@NonNull PrivacyWatermarkStyle privacyWatermarkStyle, String str, String str2) {
        return new PrivacyWatermarkParams(privacyWatermarkStyle, str, str2);
    }

    public String getContent() {
        return this.mContent;
    }

    public String getCustomInfo() {
        return this.mCustomInfo;
    }

    @NonNull
    public PrivacyWatermarkStyle getStyle() {
        return this.mStyle;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setCustomInfo(String str) {
        this.mCustomInfo = str;
    }

    public void setStyle(PrivacyWatermarkStyle privacyWatermarkStyle) {
        this.mStyle = privacyWatermarkStyle;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PrivacyWatermarkParams(mStyle=");
        sb.append(this.mStyle);
        sb.append(", mContent=");
        sb.append(this.mContent);
        sb.append(", mCustomInfo=");
        return vdo.a(sb, this.mCustomInfo, ")");
    }

    public PrivacyWatermarkParams(@NonNull PrivacyWatermarkStyle privacyWatermarkStyle, String str, String str2) {
        PrivacyWatermarkStyle privacyWatermarkStyle2 = PrivacyWatermarkStyle.REGISTER;
        this.mStyle = privacyWatermarkStyle;
        this.mContent = str;
        this.mCustomInfo = str2;
    }
}
