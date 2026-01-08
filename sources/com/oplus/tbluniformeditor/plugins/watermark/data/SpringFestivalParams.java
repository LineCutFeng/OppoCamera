package com.oplus.tbluniformeditor.plugins.watermark.data;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class SpringFestivalParams {
    private SpringFestivalBgColor mBgColor;
    private String mContent;
    private SpringFestivalStyle mStyle;

    public SpringFestivalParams() {
        this.mStyle = SpringFestivalStyle.GREETING;
        this.mBgColor = SpringFestivalBgColor.RED;
        this.mContent = null;
    }

    @NonNull
    public final SpringFestivalParams copy(SpringFestivalStyle springFestivalStyle, SpringFestivalBgColor springFestivalBgColor, String str) {
        return new SpringFestivalParams(springFestivalStyle, springFestivalBgColor, str);
    }

    public SpringFestivalBgColor getBgColor() {
        return this.mBgColor;
    }

    public String getContent() {
        return this.mContent;
    }

    public SpringFestivalStyle getStyle() {
        return this.mStyle;
    }

    public void setBgColor(SpringFestivalBgColor springFestivalBgColor) {
        this.mBgColor = springFestivalBgColor;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setStyle(SpringFestivalStyle springFestivalStyle) {
        this.mStyle = springFestivalStyle;
    }

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SpringFestivalParams(mStyle=");
        sb.append(this.mStyle);
        sb.append(", mBgColor=");
        sb.append(this.mBgColor);
        sb.append(", mContent=");
        return vdo.a(sb, this.mContent, ")");
    }

    public SpringFestivalParams(SpringFestivalStyle springFestivalStyle, SpringFestivalBgColor springFestivalBgColor, String str) {
        this.mStyle = SpringFestivalStyle.GREETING;
        SpringFestivalBgColor springFestivalBgColor2 = SpringFestivalBgColor.RED;
        this.mStyle = springFestivalStyle;
        this.mBgColor = springFestivalBgColor;
        this.mContent = str;
    }
}
