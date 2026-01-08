package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class EditableCloudEffectInfo implements Serializable {
    private static final long serialVersionUID = 1;
    @SerializedName("cloudEffectId")
    protected int mCloudEffectId;
    @SerializedName("limitType")
    protected int mLimitType;

    public int getCloudEffectId() {
        return this.mCloudEffectId;
    }

    public int getLimitType() {
        return this.mLimitType;
    }

    public void setCloudEffectId(int i) {
        this.mCloudEffectId = i;
    }

    public void setLimitType(int i) {
        this.mLimitType = i;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EditableCloudEffectInfo{mCloudEffectId=");
        sb.append(this.mCloudEffectId);
        sb.append(", mLimitType=");
        return kj1.a(sb, this.mLimitType, '}');
    }
}
