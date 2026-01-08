package com.videoeditor.requestconverter.data.networkdata;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import java.util.List;

/* loaded from: classes4.dex */
public class CaptionStyleResponseBean {
    @SerializedName("subtitleList")
    private List<CaptionStyleItemBean> mSubtitleList;

    public List<CaptionStyleItemBean> getSubtitleList() {
        return this.mSubtitleList;
    }

    public void setSubtitleList(List<CaptionStyleItemBean> list) {
        this.mSubtitleList = list;
    }

    public String toString() {
        return irl.a(new StringBuilder("CaptionStyleResponseData{mSubtitleList="), this.mSubtitleList, '}');
    }
}
