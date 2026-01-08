package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.clip.Clip;
import com.videoeditor.requestconverter.data.networkdata.SongListBean;

/* loaded from: classes4.dex */
public class AudioClip extends Clip<SongListBean> {
    public AudioClip() {
        this.mClipType = Clip.ClipType.AUDIO;
    }
}
