package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class SLRectF implements Serializable {
    private static final long serialVersionUID = 1;
    @SerializedName(GalleryOpenProvider.ALBUM_TAG_BOTTOM)
    public float mBottom;
    @SerializedName("left")
    public float mLeft;
    @SerializedName("right")
    public float mRight;
    @SerializedName(GalleryOpenProvider.ALBUM_TAG_TOP)
    public float mTop;

    public SLRectF(float f, float f2, float f3, float f4) {
        this.mLeft = f;
        this.mTop = f2;
        this.mRight = f3;
        this.mBottom = f4;
    }

    public float height() {
        return this.mBottom - this.mTop;
    }

    @Override // java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("SLRectF{mLeft=");
        sb.append(this.mLeft);
        sb.append(", mTop=");
        sb.append(this.mTop);
        sb.append(", mRight=");
        sb.append(this.mRight);
        sb.append(", mBottom=");
        return tue.b(sb, this.mBottom, '}');
    }

    public float width() {
        return this.mRight - this.mLeft;
    }
}
