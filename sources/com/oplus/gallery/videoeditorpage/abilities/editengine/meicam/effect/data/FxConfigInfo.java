package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.vdo;

/* loaded from: classes11.dex */
public class FxConfigInfo {
    @SerializedName("duration")
    private long mDuration;
    @SerializedName("effectName")
    private String mEffectName;
    @SerializedName("passCount")
    private int mPassCount;
    @SerializedName("repeat")
    private boolean mRepeat;
    @SerializedName("type")
    private int mType;
    @SerializedName("versionCode")
    private String mVersionCode;

    public long getDuration() {
        return this.mDuration;
    }

    public String getEffectName() {
        return this.mEffectName;
    }

    public int getPassCount() {
        return this.mPassCount;
    }

    public int getType() {
        return this.mType;
    }

    public String getVersionCode() {
        return this.mVersionCode;
    }

    public boolean isRepeat() {
        return this.mRepeat;
    }

    public void setDuration(long j) {
        this.mDuration = j;
    }

    public void setEffectName(String str) {
        this.mEffectName = str;
    }

    public void setPassCount(int i) {
        this.mPassCount = i;
    }

    public void setRepeat(boolean z) {
        this.mRepeat = z;
    }

    public void setType(int i) {
        this.mType = i;
    }

    public void setVersionCode(String str) {
        this.mVersionCode = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FxConfigInfo{mType='");
        sb.append(this.mType);
        sb.append("', mPassCount='");
        sb.append(this.mPassCount);
        sb.append("', mVersionCode='");
        sb.append(this.mVersionCode);
        sb.append("', mRepeat='");
        sb.append(this.mRepeat);
        sb.append("', mEffectName='");
        return vdo.a(sb, this.mEffectName, "'}");
    }
}
