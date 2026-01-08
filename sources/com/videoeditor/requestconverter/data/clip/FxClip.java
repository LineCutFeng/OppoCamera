package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.VideoTransform;
import com.videoeditor.requestconverter.data.networkdata.FxItemOfCategoryBean;

/* loaded from: classes4.dex */
public class FxClip extends VisualEffectClip<FxItemOfCategoryBean> {
    @Override // com.videoeditor.requestconverter.data.clip.VisualEffectClip
    public VideoTransform getVideoTransform() {
        return null;
    }

    @Override // com.videoeditor.requestconverter.data.clip.VisualEffectClip
    public void setVideoTransform(VideoTransform videoTransform) {
        super.setVideoTransform(null);
    }
}
