package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption;

import android.graphics.PointF;
import android.graphics.RectF;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class BaseCaption extends BaseVideoFx {
    public static final String DEFAULT_CAPTION_STYLE_ID = "";
    public static final float VALUE_INVALID = -1.0f;
    private long mCaptionId;
    private String mFontId;
    private String mStyleId;
    protected String mCaptionStyleId = "";
    protected boolean mIsCompoundCaption = false;
    protected int mCompoundCaptionType = 0;
    private int mCaptionType = 0;
    private int mCationAlignment = 1;
    private boolean mIsDefaultCaption = true;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes11.dex */
    public @interface CaptionType {
        public static final int TYPE_MODULAR_ANIMATION_CAPTION = 3;
        public static final int TYPE_MODULAR_CONTEXT_CAPTION = 1;
        public static final int TYPE_MODULAR_IN_ANIMATION_CAPTION = 4;
        public static final int TYPE_MODULAR_OUT_ANIMATION_CAPTION = 5;
        public static final int TYPE_MODULAR_RENDERER_CAPTION = 2;
        public static final int TYPE_NORMAL_CAPTION = 0;
    }

    public BaseCaption(String str) {
        super(str, 2);
        this.mCaptionId = 0;
        this.mCaptionId = System.currentTimeMillis();
    }

    public abstract void applyCaptionStyle(String str);

    public abstract float getBackgroundAlpha();

    public abstract String getBackgroundColor();

    public abstract float getBackgroundRadius();

    public abstract boolean getBackgroundSelectNone();

    public abstract boolean getBold();

    public abstract float getBoundaryPaddingRatio();

    public abstract List<PointF> getBoundingRectangleVertices();

    public abstract List<PointF> getCaptionBoundingVertices(int i);

    public abstract List<PointF> getCaptionFrameVertices();

    public long getCaptionId() {
        return this.mCaptionId;
    }

    public abstract String getCaptionStyleId();

    public int getCaptionType() {
        return this.mCaptionType;
    }

    public int getCationAlignment() {
        return this.mCationAlignment;
    }

    public abstract boolean getClipAffinityEnabled();

    public abstract boolean getDrawBackground();

    public abstract boolean getDrawOutline();

    public abstract boolean getDrawShadow();

    public abstract String getFontFamily();

    public String getFontId() {
        return this.mFontId;
    }

    public abstract String getFontPath();

    public abstract float getFontSize();

    public abstract by6 getHeadTailTimeRange();

    public boolean getIsDefaultCaption() {
        return this.mIsDefaultCaption;
    }

    public abstract boolean getItalic();

    public abstract float getLetterSpacing();

    public abstract float getLineSpacing();

    public abstract float getOpacity();

    public abstract float getOutlineAlpha();

    public abstract String getOutlineColor();

    public abstract boolean getOutlineSelectNone();

    public abstract float getOutlineWidth();

    public abstract float getRotation();

    public abstract float getScaleX();

    public abstract float getScaleY();

    public abstract float getShadowAlpha();

    public abstract String getShadowColor();

    public abstract float getShadowFeather();

    public abstract PointF getShadowOffset();

    public abstract boolean getShadowSelectNone();

    public abstract boolean getStrikeOut();

    public String getStyleId() {
        return this.mStyleId;
    }

    public abstract String getText();

    public abstract RectF getTextBoundingRect();

    public abstract String getTextColor();

    public abstract PointF getTranslation();

    public abstract boolean getUnderline();

    public abstract List<Integer> getVideoClipIndexList();

    public abstract float getZValue();

    public boolean isCompoundCaption() {
        return false;
    }

    public abstract boolean isOperationAdd();

    public abstract void rotateCaption(float f);

    public abstract void rotateCaption(float f, PointF pointF);

    public abstract void scaleCaption(float f);

    public abstract void setBackgroundAlpha(float f);

    public abstract void setBackgroundColor(String str);

    public abstract void setBackgroundRadius(float f);

    public abstract void setBackgroundSelectNone(boolean z);

    public abstract void setBold(boolean z);

    public abstract void setBoundaryPaddingRatio(float f);

    public void setCaptionAlignment(int i) {
        this.mCationAlignment = i;
    }

    public void setCaptionId(long j) {
        this.mCaptionId = j;
    }

    public abstract void setCaptionStyleId(String str);

    public void setCaptionType(int i) {
        this.mCaptionType = i;
    }

    public abstract void setClipAffinityEnabled(boolean z);

    public abstract void setDrawBackground(boolean z);

    public abstract void setDrawOutline(boolean z);

    public abstract void setDrawShadow(boolean z);

    public abstract void setFontFamily(String str);

    public void setFontId(String str) {
        this.mFontId = str;
    }

    public abstract void setFontPath(String str);

    public abstract void setFontSize(float f);

    public void setIsDefaultCaption(boolean z) {
        this.mIsDefaultCaption = z;
    }

    public abstract void setItalic(boolean z);

    public abstract void setLetterSpacing(float f);

    public abstract void setLineSpacing(float f);

    public abstract void setOpacity(float f);

    public abstract void setOperationAdd(boolean z);

    public abstract void setOutlineAlpha(float f);

    public abstract void setOutlineColor(String str);

    public abstract void setOutlineSelectNone(boolean z);

    public abstract void setOutlineWidth(float f);

    public abstract void setRotation(float f);

    public abstract void setScaleX(float f);

    public abstract void setScaleY(float f);

    public abstract void setShadowAlpha(float f);

    public abstract void setShadowColor(String str);

    public abstract void setShadowFeather(float f);

    public abstract void setShadowOffset(PointF pointF);

    public abstract void setShadowSelectNone(boolean z);

    public abstract void setStrikeOut(boolean z);

    public void setStyleId(String str) {
        this.mStyleId = str;
    }

    public abstract void setText(String str);

    public abstract void setTextColor(String str);

    public abstract void setTranslation(PointF pointF);

    public abstract void setUnderline(boolean z);

    public abstract void setZValue(float f);

    public abstract void translateCaption(PointF pointF);

    public abstract void updateCaptionSpeedParams(spa spa);
}
