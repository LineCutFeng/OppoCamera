package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.VideoTransform;

/* loaded from: classes4.dex */
public class VisualEffectClip<T> extends EffectClip<T> {
    private VideoTransform mVideoTransform = null;

    public VideoTransform getVideoTransform() {
        return this.mVideoTransform;
    }

    public void setVideoTransform(VideoTransform videoTransform) {
        this.mVideoTransform = videoTransform;
    }
}
