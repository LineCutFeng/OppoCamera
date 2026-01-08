package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes4.dex */
public class FilterItemOfCategoryBean extends BaseItemOfCategoryBean {
    @SerializedName("strength")
    private float mStrength;

    public float getStrength() {
        return this.mStrength;
    }

    public void setStrength(float f) {
        this.mStrength = f;
    }

    public void setValues(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
        super.setValues(i, str, str2, str3, str4, str5, str6, str7);
        this.mStrength = (float) j;
    }

    @Override // com.videoeditor.requestconverter.data.networkdata.BaseItemOfCategoryBean
    public String toString() {
        return "FilterItemOfCategoryBean{mStrength=" + this.mStrength + "} " + super.toString();
    }
}
