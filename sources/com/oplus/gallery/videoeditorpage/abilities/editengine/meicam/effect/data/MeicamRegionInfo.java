package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data;

import android.graphics.PointF;
import com.oplus.aiunit.vision.tue;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamEllipse2D;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.mask.MeicamTransform2D;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MeicamRegionInfo {
    private float mAngle;
    private float mCornerRatio;
    private float mHorizontalTranslationRatio;
    public float mHorizontalTranslationRelative;
    private int mType;
    private float mVerticalTranslationRatio;
    public float mVerticalTranslationRelative;
    private List<PointF> mCubicBezierPoints = new ArrayList();
    private MeicamEllipse2D mMeicamEllipse2D = new MeicamEllipse2D();
    private MeicamTransform2D mMeicamTransform2D = new MeicamTransform2D();
    private float mHorizontalScaleRatio = 1.0f;
    private float mVerticalScaleRatio = 1.0f;

    public float getCornerRatio() {
        return this.mCornerRatio;
    }

    public List<PointF> getCubicBezierPoints() {
        return this.mCubicBezierPoints;
    }

    public float getHorizontalScaleRatio() {
        return this.mHorizontalScaleRatio;
    }

    public float getHorizontalTranslationRatio() {
        return this.mHorizontalTranslationRatio;
    }

    public MeicamEllipse2D getMeicamEllipse2D() {
        return this.mMeicamEllipse2D;
    }

    public MeicamTransform2D getMeicamTransform2D() {
        return this.mMeicamTransform2D;
    }

    public float getRotation() {
        return this.mAngle;
    }

    public int getType() {
        return this.mType;
    }

    public float getVerticalScaleRatio() {
        return this.mVerticalScaleRatio;
    }

    public float getVerticalTranslationRatio() {
        return this.mVerticalTranslationRatio;
    }

    public void setCornerRatio(float f) {
        this.mCornerRatio = f;
    }

    public void setCubicBezierPoints(List<PointF> list) {
        this.mCubicBezierPoints = list;
    }

    public void setHorizontalScaleRatio(float f) {
        this.mHorizontalScaleRatio = f;
    }

    public void setHorizontalTranslationRatio(float f) {
        this.mHorizontalTranslationRatio = f;
    }

    public void setMeicamEllipse2D(MeicamEllipse2D meicamEllipse2D) {
        this.mMeicamEllipse2D = meicamEllipse2D;
    }

    public void setMeicamTransform2D(MeicamTransform2D meicamTransform2D) {
        this.mMeicamTransform2D = meicamTransform2D;
    }

    public void setRotation(float f) {
        this.mAngle = f;
    }

    public void setType(int i) {
        this.mType = i;
    }

    public void setVerticalScaleRatio(float f) {
        this.mVerticalScaleRatio = f;
    }

    public void setVerticalTranslationRatio(float f) {
        this.mVerticalTranslationRatio = f;
    }

    public void syncParams(MeicamRegionInfo meicamRegionInfo) {
        if (meicamRegionInfo != null) {
            setRotation(meicamRegionInfo.getRotation());
            setHorizontalTranslationRatio(meicamRegionInfo.getHorizontalTranslationRatio());
            setVerticalTranslationRatio(meicamRegionInfo.getVerticalTranslationRatio());
            setHorizontalScaleRatio(meicamRegionInfo.getHorizontalScaleRatio());
            setVerticalScaleRatio(meicamRegionInfo.getVerticalScaleRatio());
            setCornerRatio(meicamRegionInfo.getCornerRatio());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MeicamRegionInfo{mType=");
        sb.append(this.mType);
        sb.append(", mCubicBezierPoints=");
        sb.append(this.mCubicBezierPoints);
        sb.append(", mMeicamEllipse2D=");
        sb.append(this.mMeicamEllipse2D);
        sb.append(", mMeicamTransform2D=");
        sb.append(this.mMeicamTransform2D);
        sb.append(", mAngle=");
        sb.append(this.mAngle);
        sb.append(", mHorizontalTranslationRatio=");
        sb.append(this.mHorizontalTranslationRatio);
        sb.append(", mVerticalTranslationRatio=");
        sb.append(this.mVerticalTranslationRatio);
        sb.append(", mHorizontalScaleRatio=");
        sb.append(this.mHorizontalScaleRatio);
        sb.append(", mVerticalScaleRatio=");
        sb.append(this.mVerticalScaleRatio);
        sb.append(", mCornerRatio=");
        return tue.b(sb, this.mCornerRatio, '}');
    }
}
