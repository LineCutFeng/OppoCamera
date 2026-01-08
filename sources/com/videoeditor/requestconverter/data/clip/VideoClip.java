package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.Resource;
import com.videoeditor.requestconverter.data.VideoTransform;
import com.videoeditor.requestconverter.data.Volume;
import com.videoeditor.requestconverter.data.clip.Clip;
import com.videoeditor.requestconverter.data.networkdata.FilterItemOfCategoryBean;

/* loaded from: classes4.dex */
public class VideoClip extends Clip {
    protected VideoTransform mVideoTransform;
    protected int mWidth = 0;
    protected int mHeight = 0;
    private float mRecordVideoRotation = 0.0f;
    private FilterItemOfCategoryBean mFilter = null;

    public VideoClip() {
        this.mClipType = Clip.ClipType.VIDEO;
    }

    public static <T extends VideoClip> T initClip(T t, int i, int i2, Resource resource, long j, long j2, long j3, long j4, int i3, int i4, Volume volume) {
        if (t == null) {
            return null;
        }
        Clip.initClip(t, i, i2, resource, j, j2, j3, j4, volume);
        t.setWidth(i3);
        t.setHeight(i4);
        return t;
    }

    public FilterItemOfCategoryBean getFilter() {
        return this.mFilter;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public float getRecordVideoRotation() {
        return this.mRecordVideoRotation;
    }

    public VideoTransform getVideoTransform() {
        return this.mVideoTransform;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void setFilter(FilterItemOfCategoryBean filterItemOfCategoryBean) {
        this.mFilter = filterItemOfCategoryBean;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setRecordVideoRotation(float f) {
        this.mRecordVideoRotation = f;
    }

    public void setVideoTransform(VideoTransform videoTransform) {
        this.mVideoTransform = videoTransform;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }
}
