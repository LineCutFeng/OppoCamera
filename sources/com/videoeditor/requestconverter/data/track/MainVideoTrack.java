package com.videoeditor.requestconverter.data.track;

import com.google.gson.annotations.SerializedName;
import com.videoeditor.requestconverter.data.networkdata.FilterItemOfCategoryBean;

/* loaded from: classes4.dex */
public class MainVideoTrack extends VideoTrack {
    public static final String JSON_TYPE_NAME = "com.videoeditor.requestconverter.data.track.MainVideoTrack";
    @SerializedName("class_type")
    private String mClassTypeForSave = JSON_TYPE_NAME;
    private FilterItemOfCategoryBean mFilter = null;

    public FilterItemOfCategoryBean getFilter() {
        return this.mFilter;
    }

    public void setFilter(FilterItemOfCategoryBean filterItemOfCategoryBean) {
        this.mFilter = filterItemOfCategoryBean;
    }
}
