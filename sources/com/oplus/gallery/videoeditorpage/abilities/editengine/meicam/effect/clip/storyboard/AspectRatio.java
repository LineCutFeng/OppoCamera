package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard;

/* loaded from: classes11.dex */
public class AspectRatio {
    private int mAspectRatio;
    private float mAspectRatioSize;
    private String mAspectRatioXml;

    public AspectRatio(int i, String str, float f) {
        this.mAspectRatio = i;
        this.mAspectRatioXml = str;
        this.mAspectRatioSize = f;
    }

    public int getAspectRatio() {
        return this.mAspectRatio;
    }

    public float getAspectRatioSize() {
        return this.mAspectRatioSize;
    }

    public String getAspectRatioXml() {
        return this.mAspectRatioXml;
    }

    public void setAspectRatio(int i) {
        this.mAspectRatio = i;
    }

    public void setAspectRatioSize(float f) {
        this.mAspectRatioSize = f;
    }

    public void setAspectRatioXml(String str) {
        this.mAspectRatioXml = str;
    }
}
