package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class CaptionStyleItemBean {
    @SerializedName("enIconPath")
    private String mEnIconPath;
    @SerializedName("iconPath")
    private String mIconPath;
    @SerializedName("id")
    private int mId;
    @SerializedName("relatedFunction")
    private String mRelatedFunction;
    @SerializedName("stylePath")
    private String mStylePath;
    @SerializedName("subtitleName")
    private String mSubtitleName;
    @SerializedName("updateTime")
    private String mUpdateTime;

    public String getEnIconPath() {
        return this.mEnIconPath;
    }

    public String getIconPath() {
        return this.mIconPath;
    }

    public int getId() {
        return this.mId;
    }

    public String getRelatedFunction() {
        return this.mRelatedFunction;
    }

    public String getStylePath() {
        return this.mStylePath;
    }

    public String getSubtitleName() {
        return this.mSubtitleName;
    }

    public String getUpdateTime() {
        return this.mUpdateTime;
    }

    public void setEnIconPath(String str) {
        this.mEnIconPath = str;
    }

    public void setIconPath(String str) {
        this.mIconPath = str;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setRelatedFunction(String str) {
        this.mRelatedFunction = str;
    }

    public void setStylePath(String str) {
        this.mStylePath = str;
    }

    public void setSubtitleName(String str) {
        this.mSubtitleName = str;
    }

    public void setUpdateTime(String str) {
        this.mUpdateTime = str;
    }

    public void setValues(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        this.mId = i;
        this.mSubtitleName = str;
        this.mIconPath = str2;
        this.mEnIconPath = str3;
        this.mRelatedFunction = str4;
        this.mStylePath = str5;
        this.mUpdateTime = str6;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CaptionStyleNetBean{mId=");
        sb.append(this.mId);
        sb.append(", mSubtitleName='");
        sb.append(this.mSubtitleName);
        sb.append("', mIconPath='");
        sb.append(this.mIconPath);
        sb.append("', mEnIconPath='");
        sb.append(this.mEnIconPath);
        sb.append("', mRelatdFunction='");
        sb.append(this.mRelatedFunction);
        sb.append("', mStyleName='");
        sb.append(this.mStylePath);
        sb.append("', mUpdateTime='");
        return vdo.a(sb, this.mUpdateTime, "'}");
    }
}
