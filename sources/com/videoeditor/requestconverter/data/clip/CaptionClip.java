package com.videoeditor.requestconverter.data.clip;

import com.videoeditor.requestconverter.data.networkdata.CaptionStyleItemBean;

/* loaded from: classes4.dex */
public class CaptionClip extends VisualEffectClip<CaptionStyleItemBean> {
    private String mText = null;

    public String getText() {
        return this.mText;
    }

    public void setText(String str) {
        this.mText = str;
    }
}
