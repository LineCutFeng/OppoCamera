package com.oplus.gallery.business_lib.model.search.cloud;

import android.net.Uri;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.vdo;
import java.io.Serializable;

/* loaded from: classes8.dex */
public class LabelDictChunk implements Serializable {
    private static final String TAG = "LabelDictChunk";
    @SerializedName("dict_data_uri")
    private String mDictUri;
    @SerializedName("dict_data_md5")
    private String mMD5;

    public String getDictName() {
        if (TextUtils.isEmpty(this.mDictUri)) {
            return null;
        }
        try {
            int lastIndexOf = this.mDictUri.lastIndexOf("/");
            String str = this.mDictUri;
            return str.substring(lastIndexOf + 1, str.length());
        } catch (Exception e) {
            kg8.o(TAG, "getDictName", e);
            return null;
        }
    }

    public Uri getDictUri() {
        if (TextUtils.isEmpty(this.mDictUri)) {
            return null;
        }
        return Uri.parse(this.mDictUri);
    }

    public String getMD5() {
        return this.mMD5;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("LabelDictChunk{mMD5='");
        sb.append(this.mMD5);
        sb.append("', mDictUri='");
        return vdo.a(sb, this.mDictUri, "'}");
    }
}
