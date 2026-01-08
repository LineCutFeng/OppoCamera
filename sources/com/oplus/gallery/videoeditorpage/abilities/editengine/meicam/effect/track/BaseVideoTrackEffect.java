package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track;

import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;

/* loaded from: classes11.dex */
public class BaseVideoTrackEffect extends BaseVideoFx {
    protected transient spa mTargetTrack;
    private int mVideoTrackIndex = 0;
    private int mVideoTrackTargetType = 1;
    private int mVideoClipTrackIndex = 0;

    public BaseVideoTrackEffect(String str, int i) {
        super(str, i);
    }

    public String getInstalledName() {
        return this.mName;
    }

    public int getVideoClipTrackIndex() {
        return this.mVideoClipTrackIndex;
    }

    public int getVideoTrackIndex() {
        return this.mVideoTrackIndex;
    }

    public int getVideoTrackTargetType() {
        return this.mVideoTrackTargetType;
    }

    public void setTargetVideoTrack(spa spa) {
        this.mTargetTrack = spa;
    }

    public void setVideoClipTrackIndex(int i) {
        this.mVideoClipTrackIndex = i;
    }

    public void setVideoTrackIndex(int i) {
        this.mVideoTrackIndex = i;
    }

    public void setVideoTrackTargetType(int i) {
        this.mVideoTrackTargetType = i;
    }
}
