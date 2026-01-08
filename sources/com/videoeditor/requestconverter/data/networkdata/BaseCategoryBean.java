package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes4.dex */
public class BaseCategoryBean {
    @SerializedName("categoryDesc")
    private String mCategoryDesc;
    @SerializedName("chName")
    private String mChName;
    @SerializedName("enName")
    private String mEnName;
    @SerializedName("id")
    private int mId;
    @SerializedName("zhName")
    private String mZhName;

    public String getCategoryDesc() {
        return this.mCategoryDesc;
    }

    public String getChName() {
        return this.mChName;
    }

    public String getEnName() {
        return this.mEnName;
    }

    public int getId() {
        return this.mId;
    }

    public String getZhName() {
        return this.mZhName;
    }

    public void setCategoryDesc(String str) {
        this.mCategoryDesc = str;
    }

    public void setChName(String str) {
        this.mChName = str;
    }

    public void setEnName(String str) {
        this.mEnName = str;
    }

    public void setId(int i) {
        this.mId = i;
    }

    public void setZhName(String str) {
        this.mZhName = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseCategoryBean{mId='");
        sb.append(this.mId);
        sb.append("', mCategoryDesc='");
        sb.append(this.mCategoryDesc);
        sb.append("', mZhName='");
        sb.append(this.mZhName);
        sb.append("', mChName='");
        sb.append(this.mChName);
        sb.append("', mEnName='");
        return vdo.a(sb, this.mEnName, "'}");
    }
}
