package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.meicam.sdk.NvsCaptionSpan;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes4.dex */
public class CaptionStyleFullInfoBean extends CaptionStyleItemBean {
    public static final String JSON_TYPE_NAME = "com.videoeditor.requestconverter.data.networkdata.CaptionStyleFullInfoBean";
    @SerializedName("textColor")
    private String mTextColor = null;
    @SerializedName(TtmlNode.ATTR_TTS_FONT_SIZE)
    private float mFontSize = 0.0f;
    @SerializedName("drawOutline")
    private boolean mDrawOutline = false;
    @SerializedName(NvsCaptionSpan.SPAN_TYPE_OUTLINE_COLOR)
    private String mOutlineColor = null;
    @SerializedName("outlineWidth ")
    private float mOutlineWidth = 0.0f;
    @SerializedName("clipAffinityEnabled")
    private boolean mClipAffinityEnabled = false;
    @SerializedName(TtmlNode.BOLD)
    private boolean mBold = false;
    @SerializedName("cationAlignment")
    private int mCationAlignment = 1;
    @SerializedName("class_type")
    private String mClassTypeForSave = JSON_TYPE_NAME;

    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes4.dex */
    public @interface CaptionAlignment {
        public static final int ALIGNMENT_CENTER = 1;
        public static final int ALIGNMENT_LEFT = 0;
        public static final int ALIGNMENT_RIGHT = 2;
    }

    @CaptionAlignment
    public int getCationAlignment() {
        return this.mCationAlignment;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public String getOutlineColor() {
        return this.mOutlineColor;
    }

    public float getOutlineWidth() {
        return this.mOutlineWidth;
    }

    public String getTextColor() {
        return this.mTextColor;
    }

    public boolean isBold() {
        return this.mBold;
    }

    public boolean isCationAlignmentValid() {
        int i = this.mCationAlignment;
        if (i < 0 || i >= 2) {
            return false;
        }
        return true;
    }

    public boolean isClipAffinityEnabled() {
        return this.mClipAffinityEnabled;
    }

    public boolean isDrawOutline() {
        return this.mDrawOutline;
    }

    public void setBold(boolean z) {
        this.mBold = z;
    }

    public void setCationAlignment(@CaptionAlignment int i) {
        this.mCationAlignment = i;
    }

    public void setClipAffinityEnabled(boolean z) {
        this.mClipAffinityEnabled = z;
    }

    public void setDrawOutline(boolean z) {
        this.mDrawOutline = z;
    }

    public void setFontSize(float f) {
        this.mFontSize = f;
    }

    public void setOutlineColor(String str) {
        this.mOutlineColor = str;
    }

    public void setOutlineWidth(float f) {
        this.mOutlineWidth = f;
    }

    public void setTextColor(String str) {
        this.mTextColor = str;
    }

    @Override // com.videoeditor.requestconverter.data.networkdata.CaptionStyleItemBean
    public String toString() {
        return "CaptionStyleFullInfoBean{mDrawOutline=" + this.mDrawOutline + ", mOutlineColor='" + this.mOutlineColor + "', mOutlineWidth=" + this.mOutlineWidth + ", mCationAlignment=" + this.mCationAlignment + "} " + super.toString();
    }
}
