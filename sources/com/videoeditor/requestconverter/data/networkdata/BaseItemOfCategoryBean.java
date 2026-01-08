package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.q15;

/* loaded from: classes4.dex */
public class BaseItemOfCategoryBean {
    @SerializedName("chName")
    private String mChName;
    @SerializedName("enName")
    private String mEnName;
    @SerializedName("filePath")
    private String mFilePath;
    @SerializedName("iconPath")
    private String mIconPath;
    @SerializedName("id")
    private int mId;
    @SerializedName("updateTime")
    private String mUpdateTime;
    @SerializedName("version")
    private String mVersion;
    @SerializedName("zhName")
    private String mZhName;

    public String getChName() {
        return this.mChName;
    }

    public String getEnName() {
        return this.mEnName;
    }

    public String getFilePath() {
        return this.mFilePath;
    }

    public String getIconPath() {
        return this.mIconPath;
    }

    public int getId() {
        return this.mId;
    }

    public String getUpdateTime() {
        return this.mUpdateTime;
    }

    public String getVersion() {
        return this.mVersion;
    }

    public String getZhName() {
        return this.mZhName;
    }

    public void setChName(String str) {
        this.mChName = str;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setFilePath(String str) {
        this.mFilePath = str;
    }

    public void setIconPath(String str) {
        this.mIconPath = str;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setUpdateTime(String str) {
        this.mUpdateTime = str;
    }

    public void setValues(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.mId = i;
        this.mIconPath = str;
        this.mFilePath = str2;
        this.mZhName = str3;
        this.mChName = str4;
        this.mEnName = str5;
        this.mVersion = str6;
        this.mUpdateTime = str7;
    }

    public void setVersion(String str) {
        this.mVersion = str;
    }

    public void setZhName(String str) {
        this.mZhName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseItemOfCategoryBean{mIconPath='");
        sb.append(this.mIconPath);
        sb.append("', mZhName='");
        sb.append(this.mZhName);
        sb.append("', mChName='");
        sb.append(this.mChName);
        sb.append("', mEnName='");
        sb.append(this.mEnName);
        sb.append("', mFilePath='");
        sb.append(this.mFilePath);
        sb.append("', mStickerId='");
        sb.append(this.mId);
        sb.append("', mVersion='");
        sb.append(this.mVersion);
        sb.append("', mUpdateTime='");
        return q15.a(sb, this.mUpdateTime, '}');
    }
}
