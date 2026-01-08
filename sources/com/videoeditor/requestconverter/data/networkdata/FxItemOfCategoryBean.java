package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class FxItemOfCategoryBean extends BaseItemOfCategoryBean {
    @SerializedName("duration")
    private long mDuration;

    public long getDuration() {
        return this.mDuration;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setValues(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
        super.setValues(i, str, str2, str3, str4, str5, str6, str7);
        this.mDuration = j;
    }

    @Override // com.videoeditor.requestconverter.data.networkdata.BaseItemOfCategoryBean
    public String toString() {
        return "FxItemOfCategoryBean{mDuration=" + this.mDuration + "} " + super.toString();
    }
}
