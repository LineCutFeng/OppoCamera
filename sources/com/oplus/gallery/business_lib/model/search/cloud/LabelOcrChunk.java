package com.oplus.gallery.business_lib.model.search.cloud;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.irl;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes8.dex */
public class LabelOcrChunk implements Serializable {
    @SerializedName("md5")
    private String mMD5;
    @SerializedName("ocr_items")
    private List<String> mOcrItem;
    @SerializedName("scene_tags")
    private List<String> mSceneItem;

    public String getMD5() {
        return this.mMD5;
    }

    public List<String> getOcrItem() {
        return this.mOcrItem;
    }

    public List<String> getSceneItem() {
        return this.mSceneItem;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("LabelOcrChunk{mMD5='");
        sb.append(this.mMD5);
        sb.append("', mOcrItem=");
        sb.append(this.mOcrItem);
        sb.append(", mSceneItem=");
        return irl.a(sb, this.mSceneItem, '}');
    }
}
