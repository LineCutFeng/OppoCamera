package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.tmc;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class BaseSticker extends BaseVideoTimelineEffect {
    public static final float DEFAULT_SCALE = 1.0f;
    private PointF mAnchor;
    private int mLimitLength;
    private String mPreviewUrl;
    private long mStickerId;

    public BaseSticker(String str) {
        super(str);
        this.mStickerId = 0;
        this.mStickerId = System.currentTimeMillis();
    }

    public PointF getAnchor() {
        return this.mAnchor;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect
    public abstract Object getAttachment(String str);

    public abstract List<PointF> getBoundingRectangleVertices();

    public abstract boolean getClipAffinityEnabled();

    public int getLimitLength() {
        return this.mLimitLength;
    }

    public String getPreviewUrl() {
        return this.mPreviewUrl;
    }

    public abstract float getRotation();

    public abstract float getScale();

    public long getStickerId() {
        return this.mStickerId;
    }

    public abstract PointF getTranslation();

    public abstract float getZValue();

    public abstract void rotateSticker(float f, PointF pointF);

    public abstract void scaleSticker(float f, PointF pointF);

    public void setAnchor(PointF pointF) {
        this.mAnchor = pointF;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect
    public abstract void setAttachment(String str, Object obj);

    public abstract void setClipAffinityEnabled(boolean z);

    public void setLimitLength(int i) {
        this.mLimitLength = i;
    }

    public void setPreviewUrl(String str) {
        this.mPreviewUrl = str;
    }

    public abstract void setRotation(float f);

    public abstract void setScale(float f);

    public void setStickerId(long j) {
        this.mStickerId = j;
    }

    public abstract void setTranslation(PointF pointF);

    public abstract void setZValue(float f);

    @NonNull
    public String toString() {
        StringBuilder sb = new StringBuilder("BaseSticker {mPreviewUrl:");
        sb.append(this.mPreviewUrl);
        sb.append(", mTrackIndex:");
        sb.append(this.mTrackIndex);
        sb.append(", mInTime:");
        sb.append(this.mInTime);
        sb.append(", mOutTime:");
        return tmc.a(sb, this.mOutTime, "}");
    }

    public abstract void translateStcker(PointF pointF);
}
