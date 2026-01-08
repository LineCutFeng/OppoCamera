package com.meicam.sdk;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsAnimatedSticker extends NvsFx {
    private native boolean nativeApplyAnimatedStickerInAnimation(long j, String str);

    private native boolean nativeApplyAnimatedStickerOutAnimation(long j, String str);

    private native boolean nativeApplyAnimatedStickerPeriodAnimation(long j, String str);

    private native void nativeEnableSeparateProgressMode(long j, boolean z);

    private native String nativeGetAnimatedStickerInAnimationPackageId(long j);

    private native String nativeGetAnimatedStickerOutAnimationPackageId(long j);

    private native String nativeGetAnimatedStickerPackageId(long j);

    private native String nativeGetAnimatedStickerPeriodAnimationPackageId(long j);

    private native int nativeGetAnimationPeriod(long j);

    private native List<PointF> nativeGetBoundingRectangleVertices(long j);

    private native float nativeGetCenterAzimuthAngle(long j);

    private native float nativeGetCenterPolarAngle(long j);

    private native NvsControlPointPair nativeGetControlPoint(long j, String str);

    private native long nativeGetDefaultDuration(long j);

    private native boolean nativeGetHorizontalFlip(long j);

    private native int nativeGetInAnimationDuration(long j);

    private native float nativeGetOpacity(long j);

    private native RectF nativeGetOriginalBoundingRect(long j);

    private native float nativeGetOrthoAngleRange(long j);

    private native int nativeGetOutAnimationDuration(long j);

    private native float nativeGetPolarAngleRange(long j);

    private native float nativeGetRotationZ(long j);

    private native float nativeGetScale(long j);

    private native float nativeGetSeperatedScaleX(long j);

    private native float nativeGetSeperatedScaleY(long j);

    private native PointF nativeGetTranslation(long j);

    private native boolean nativeGetVerticalFlip(long j);

    private native NvsVolume nativeGetVolumeGain(long j);

    private native float nativeGetZValue(long j);

    private native boolean nativeHasAudio(long j);

    private native boolean nativeIsPanoramic(long j);

    private native boolean nativeIsSeparateProgressModeEnabled(long j);

    private native void nativeRotateAnimatedSticker(long j, float f, PointF pointF);

    private native void nativeScaleAnimatedSticker(long j, float f, PointF pointF);

    private native void nativeSetAnimationPeriod(long j, int i);

    private native void nativeSetCenterAzimuthAngle(long j, float f);

    private native void nativeSetCenterPolarAngle(long j, float f);

    private native boolean nativeSetControlPoint(long j, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j, long j2);

    private native void nativeSetHorizontalFlip(long j, boolean z);

    private native void nativeSetInAnimationDuration(long j, int i);

    private native void nativeSetOpacity(long j, float f);

    private native void nativeSetOutAnimationDuration(long j, int i);

    private native void nativeSetPolarAngleRange(long j, float f);

    private native void nativeSetRotationZ(long j, float f);

    private native void nativeSetScale(long j, float f);

    private native void nativeSetSeperatedScaleX(long j, float f);

    private native void nativeSetSeperatedScaleY(long j, float f);

    private native void nativeSetTranslation(long j, PointF pointF);

    private native void nativeSetVerticalFlip(long j, boolean z);

    private native void nativeSetVolumeGain(long j, float f, float f2);

    private native void nativeSetZValue(long j, float f);

    private native void nativeTranslateAnimatedSticker(long j, PointF pointF);

    public boolean applyAnimatedStickerInAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerInAnimation(this.m_internalObject, str);
    }

    public boolean applyAnimatedStickerOutAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerOutAnimation(this.m_internalObject, str);
    }

    public boolean applyAnimatedStickerPeriodAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerPeriodAnimation(this.m_internalObject, str);
    }

    public void enableSeparateProgressMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableSeparateProgressMode(this.m_internalObject, z);
    }

    public int getAnimatedStickerAnimationPeriod() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimationPeriod(this.m_internalObject);
    }

    public int getAnimatedStickerInAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInAnimationDuration(this.m_internalObject);
    }

    public String getAnimatedStickerInAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerInAnimationPackageId(this.m_internalObject);
    }

    public int getAnimatedStickerOutAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutAnimationDuration(this.m_internalObject);
    }

    public String getAnimatedStickerOutAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerOutAnimationPackageId(this.m_internalObject);
    }

    public String getAnimatedStickerPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerPackageId(this.m_internalObject);
    }

    public String getAnimatedStickerPeriodAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerPeriodAnimationPackageId(this.m_internalObject);
    }

    public List<PointF> getBoundingRectangleVertices() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectangleVertices(this.m_internalObject);
    }

    public float getCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject);
    }

    public float getCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public long getDefaultDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDefaultDuration(this.m_internalObject);
    }

    public boolean getHorizontalFlip() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetHorizontalFlip(this.m_internalObject);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public RectF getOriginalBoundingRect() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOriginalBoundingRect(this.m_internalObject);
    }

    public float getOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject);
    }

    public float getPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject);
    }

    public float getRotationZ() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRotationZ(this.m_internalObject);
    }

    public float getScale() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScale(this.m_internalObject);
    }

    public float getSeperatedScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSeperatedScaleX(this.m_internalObject);
    }

    public float getSeperatedScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSeperatedScaleY(this.m_internalObject);
    }

    public PointF getTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTranslation(this.m_internalObject);
    }

    public boolean getVerticalFlip() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVerticalFlip(this.m_internalObject);
    }

    public NvsVolume getVolumeGain() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVolumeGain(this.m_internalObject);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    public boolean hasAudio() {
        NvsUtils.checkFunctionInMainThread();
        return nativeHasAudio(this.m_internalObject);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public boolean isSeparateProgressModeEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsSeparateProgressModeEnabled(this.m_internalObject);
    }

    public void rotateAnimatedSticker(float f) {
        NvsUtils.checkFunctionInMainThread();
        List<PointF> boundingRectangleVertices = getBoundingRectangleVertices();
        PointF pointF = boundingRectangleVertices.get(0);
        float f2 = pointF.x;
        float f3 = pointF.y;
        float f4 = f3;
        float f5 = f2;
        for (int i = 1; i < 4; i++) {
            PointF pointF2 = boundingRectangleVertices.get(i);
            float f6 = pointF2.x;
            if (f6 < f5) {
                f5 = f6;
            } else if (f6 > f2) {
                f2 = f6;
            }
            float f7 = pointF2.y;
            if (f7 < f4) {
                f4 = f7;
            } else if (f7 > f3) {
                f3 = f7;
            }
        }
        rotateAnimatedSticker(f, new PointF((f5 + f2) / 2.0f, (f3 + f4) / 2.0f));
    }

    public void scaleAnimatedSticker(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleAnimatedSticker(this.m_internalObject, f, pointF);
    }

    public void setAnimatedStickerAnimationPeriod(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnimationPeriod(this.m_internalObject, i);
    }

    public void setAnimatedStickerInAnimationDuration(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetInAnimationDuration(this.m_internalObject, i);
    }

    public void setAnimatedStickerOutAnimationDuration(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutAnimationDuration(this.m_internalObject, i);
    }

    public void setCenterAzimuthAngle(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCenterAzimuthAngle(this.m_internalObject, f);
    }

    public void setCenterPolarAngle(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCenterPolarAngle(this.m_internalObject, f);
    }

    public boolean setControlPoint(String str, NvsControlPointPair nvsControlPointPair) {
        return nativeSetControlPoint(getInternalObject(), str, nvsControlPointPair);
    }

    public void setCurrentKeyFrameTime(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCurrentKeyFrameTime(this.m_internalObject, j);
    }

    public void setHorizontalFlip(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetHorizontalFlip(this.m_internalObject, z);
    }

    public void setOpacity(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f);
    }

    public void setPolarAngleRange(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPolarAngleRange(this.m_internalObject, f);
    }

    public void setRotationZ(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRotationZ(this.m_internalObject, f);
    }

    public void setScale(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScale(this.m_internalObject, f);
    }

    public void setSeperatedScaleX(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSeperatedScaleX(this.m_internalObject, f);
    }

    public void setSeperatedScaleY(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSeperatedScaleY(this.m_internalObject, f);
    }

    public void setTranslation(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTranslation(this.m_internalObject, pointF);
    }

    public void setVerticalFlip(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVerticalFlip(this.m_internalObject, z);
    }

    public void setVolumeGain(float f, float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVolumeGain(this.m_internalObject, f, f2);
    }

    public void setZValue(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f);
    }

    public void translateAnimatedSticker(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeTranslateAnimatedSticker(this.m_internalObject, pointF);
    }

    public void rotateAnimatedSticker(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateAnimatedSticker(this.m_internalObject, f, pointF);
    }
}
