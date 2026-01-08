package com.videoeditor.requestconverter.data.track;

import com.videoeditor.requestconverter.data.clip.AudioClip;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class AudioTrack {
    private List<AudioClip> mAudioClipList = new ArrayList();

    public List<AudioClip> getAudioClipList() {
        return this.mAudioClipList;
    }

    public void setAudioClipList(List<AudioClip> list) {
        this.mAudioClipList = list;
    }
}
