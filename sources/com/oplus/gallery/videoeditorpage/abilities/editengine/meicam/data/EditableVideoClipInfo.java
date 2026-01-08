package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;

/* loaded from: classes11.dex */
public class EditableVideoClipInfo extends EditableClipInfo {
    private static final long serialVersionUID = 1;
    @SerializedName("height")
    protected int mHeight;
    @SerializedName("resolution")
    protected String mResolution;
    @SerializedName(MasterWatermarkJsonReader.ElementContentChild.SCALE_TYPE)
    protected int mScaleType;
    @SerializedName("timelineHeight")
    protected float mTimelineHeight;
    @SerializedName("timelineWidth")
    protected float mTimelineWidth;
    @SerializedName("width")
    protected int mWidth;

    public int getHeight() {
        return this.mHeight;
    }

    public String getResolution() {
        return this.mResolution;
    }

    public int getScaleType() {
        return this.mScaleType;
    }

    public float getTimelineHeight() {
        return this.mTimelineHeight;
    }

    public float getTimelineWidth() {
        return this.mTimelineWidth;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setResolution(String str) {
        this.mResolution = str;
    }

    public void setScaleType(int i) {
        this.mScaleType = i;
    }

    public void setTimelineHeight(float f) {
        this.mTimelineHeight = f;
    }

    public void setTimelineWidth(float f) {
        this.mTimelineWidth = f;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.EditableClipInfo, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.data.ClipIndexInfo, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("EditableVideoClipInfo{mWidth=");
        sb.append(this.mWidth);
        sb.append(", mHeight=");
        sb.append(this.mHeight);
        sb.append(", mScaleType=");
        sb.append(this.mScaleType);
        sb.append(", mTrackIndex=");
        sb.append(this.mTrackIndex);
        sb.append(", mClipIndex=");
        return kj1.a(sb, this.mClipIndex, '}');
    }
}
