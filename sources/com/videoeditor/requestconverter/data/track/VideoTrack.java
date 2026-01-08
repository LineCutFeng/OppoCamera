package com.videoeditor.requestconverter.data.track;

import com.videoeditor.requestconverter.data.clip.VideoClip;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class VideoTrack {
    private List<VideoClip> mVideoClipList = new ArrayList();

    public List<VideoClip> getVideoClipList() {
        return this.mVideoClipList;
    }

    public void setVideoClipList(List<VideoClip> list) {
        this.mVideoClipList = list;
    }
}
