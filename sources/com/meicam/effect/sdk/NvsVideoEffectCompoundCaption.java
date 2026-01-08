package com.meicam.effect.sdk;

import android.graphics.PointF;
import com.meicam.sdk.NvsColor;
import com.meicam.sdk.NvsControlPointPair;
import com.meicam.sdk.NvsUtils;
import com.meicam.sdk.NvsVideoResolution;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsVideoEffectCompoundCaption extends NvsEffect {
    public static final int BOUNDING_TYPE_FRAME = 2;
    public static final int BOUNDING_TYPE_TEXT = 0;
    public static final int BOUNDING_TYPE_TEXT_FRAME = 1;

    private native long nativeChangeInPoint(long j, long j2);

    private native long nativeChangeOutPoint(long j, long j2);

    private native long nativeFindKeyframeTime(long j, String str, long j2, int i);

    private native PointF nativeGetAnchorPoint(long j);

    private native NvsColor nativeGetBackgroundColor(long j, int i);

    private native boolean nativeGetBold(long j, int i);

    private native List<PointF> nativeGetCaptionBoundingVertices(long j, int i, int i2);

    private native int nativeGetCaptionCount(long j);

    private native String nativeGetCaptionStylePackageId(long j);

    private native PointF nativeGetCaptionTranslation(long j);

    private native float nativeGetCenterAzimuthAngle(long j, int i);

    private native float nativeGetCenterPolarAngle(long j, int i);

    private native List<PointF> nativeGetCompoundBoundingVertices(long j, int i);

    private native NvsControlPointPair nativeGetControlPoint(long j, String str);

    private native boolean nativeGetDisableElegantTextHeight(long j, int i);

    private native boolean nativeGetDrawOutline(long j, int i);

    private native String nativeGetFontFamily(long j, int i);

    private native long nativeGetInPoint(long j);

    private native boolean nativeGetItalic(long j, int i);

    private native float nativeGetOpacity(long j);

    private native float nativeGetOrthoAngleRange(long j, int i);

    private native long nativeGetOutPoint(long j);

    private native NvsColor nativeGetOutlineColor(long j, int i);

    private native float nativeGetOutlineWidth(long j, int i);

    private native float nativeGetPanoramicRotation(long j, int i);

    private native float nativeGetPanoramicScaleX(long j, int i);

    private native float nativeGetPanoramicScaleY(long j, int i);

    private native float nativeGetPolarAngleRange(long j, int i);

    private native float nativeGetRotationZ(long j);

    private native float nativeGetScaleX(long j);

    private native float nativeGetScaleY(long j);

    private native String nativeGetText(long j, int i);

    private native NvsColor nativeGetTextColor(long j, int i);

    private native int nativeGetWeight(long j, int i);

    private native float nativeGetZValue(long j);

    private native boolean nativeHasKeyframeList(long j, String str);

    private native boolean nativeIsPanoramic(long j);

    private native void nativeMovePosition(long j, long j2);

    private native boolean nativeRemoveAllKeyframe(long j, String str);

    private native boolean nativeRemoveKeyframeAtTime(long j, String str, long j2);

    private native void nativeRotateCaption(long j, float f, PointF pointF);

    private native void nativeScaleCaption(long j, float f, PointF pointF);

    private native void nativeSetAnchorPoint(long j, PointF pointF);

    private native void nativeSetBackgroundColor(long j, NvsColor nvsColor, int i);

    private native void nativeSetBold(long j, int i, boolean z);

    private native void nativeSetCaptionTranslation(long j, PointF pointF);

    private native void nativeSetCenterAzimuthAngle(long j, float f);

    private native void nativeSetCenterPolarAngle(long j, float f);

    private native boolean nativeSetControlPoint(long j, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j, long j2);

    private native void nativeSetDisableElegantTextHeight(long j, int i, boolean z);

    private native void nativeSetDrawOutline(long j, boolean z, int i);

    private native void nativeSetFontFamily(long j, int i, String str);

    private native void nativeSetItalic(long j, int i, boolean z);

    private native void nativeSetOpacity(long j, float f);

    private native void nativeSetOutlineColor(long j, NvsColor nvsColor, int i);

    private native void nativeSetOutlineWidth(long j, float f, int i);

    private native void nativeSetPanoramicRotation(long j, float f);

    private native void nativeSetPanoramicScaleX(long j, float f);

    private native void nativeSetPanoramicScaleY(long j, float f);

    private native void nativeSetPolarAngleRange(long j, float f);

    private native void nativeSetRotationZ(long j, float f);

    private native void nativeSetScaleX(long j, float f);

    private native void nativeSetScaleY(long j, float f);

    private native void nativeSetText(long j, int i, String str);

    private native void nativeSetTextColor(long j, int i, NvsColor nvsColor);

    private native void nativeSetVideoResolution(long j, NvsVideoResolution nvsVideoResolution);

    private native void nativeSetWeight(long j, int i, int i2);

    private native void nativeSetZValue(long j, float f);

    private native void nativeTranslateCaption(long j, PointF pointF);

    public long changeInPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeInPoint(this.m_internalObject, j);
    }

    public long changeOutPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeOutPoint(this.m_internalObject, j);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public long findKeyframeTime(String str, long j, int i) {
        return nativeFindKeyframeTime(getInternalObject(), str, j, i);
    }

    public PointF getAnchorPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnchorPoint(this.m_internalObject);
    }

    public NvsColor getBackgroundColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundColor(this.m_internalObject, i);
    }

    public boolean getBold(int i) {
        return nativeGetBold(getInternalObject(), i);
    }

    public List<PointF> getCaptionBoundingVertices(int i, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i, i2);
    }

    public int getCaptionCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionCount(this.m_internalObject);
    }

    public String getCaptionStylePackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionStylePackageId(this.m_internalObject);
    }

    public PointF getCaptionTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionTranslation(this.m_internalObject);
    }

    public float getCenterAzimuthAngle(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject, i);
    }

    public float getCenterPolarAngle(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject, i);
    }

    public List<PointF> getCompoundBoundingVertices(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundBoundingVertices(this.m_internalObject, i);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public boolean getDisableElegantTextHeight(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDisableElegantTextHeight(this.m_internalObject, i);
    }

    public boolean getDrawOutline(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawOutline(this.m_internalObject, i);
    }

    public String getFontFamily(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFamily(this.m_internalObject, i);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInPoint(this.m_internalObject);
    }

    public boolean getItalic(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetItalic(this.m_internalObject, i);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public float getOrthoAngleRange(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject, i);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutPoint(this.m_internalObject);
    }

    public NvsColor getOutlineColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineColor(this.m_internalObject, i);
    }

    public float getOutlineWidth(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineWidth(this.m_internalObject, i);
    }

    public float getPanoramicRotation(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicRotation(this.m_internalObject, i);
    }

    public float getPanoramicScaleX(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleX(this.m_internalObject, i);
    }

    public float getPanoramicScaleY(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleY(this.m_internalObject, i);
    }

    public float getPolarAngleRange(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject, i);
    }

    public float getRotationZ() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRotationZ(this.m_internalObject);
    }

    public float getScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScaleX(this.m_internalObject);
    }

    public float getScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScaleY(this.m_internalObject);
    }

    public String getText(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetText(this.m_internalObject, i);
    }

    public NvsColor getTextColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextColor(this.m_internalObject, i);
    }

    public int getWeight(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetWeight(this.m_internalObject, i);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean hasKeyframeList(String str) {
        return nativeHasKeyframeList(getInternalObject(), str);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public void movePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeMovePosition(this.m_internalObject, j);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean removeAllKeyframe(String str) {
        return nativeRemoveAllKeyframe(getInternalObject(), str);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean removeKeyframeAtTime(String str, long j) {
        return nativeRemoveKeyframeAtTime(getInternalObject(), str, j);
    }

    public void rotateCaption(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateCaption(this.m_internalObject, f, pointF);
    }

    public void rotateCaptionAroundCenter(float f, int i) {
        List<PointF> compoundBoundingVertices = getCompoundBoundingVertices(i);
        if (compoundBoundingVertices != null && compoundBoundingVertices.size() == 4) {
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (int i2 = 0; i2 < 4; i2++) {
                PointF pointF = compoundBoundingVertices.get(i2);
                f2 += pointF.x;
                f3 += pointF.y;
            }
            rotateCaption(f, new PointF(f2 / 4.0f, f3 / 4.0f));
        }
    }

    public void scaleCaption(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleCaption(this.m_internalObject, f, pointF);
    }

    public void setAnchorPoint(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnchorPoint(this.m_internalObject, pointF);
    }

    public void setBackgroundColor(NvsColor nvsColor, int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, nvsColor, i);
    }

    public void setBold(int i, boolean z) {
        nativeSetBold(getInternalObject(), i, z);
    }

    public void setCaptionTranslation(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCaptionTranslation(this.m_internalObject, pointF);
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

    public void setDisableElegantTextHeight(int i, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDisableElegantTextHeight(this.m_internalObject, i, z);
    }

    public void setDrawOutline(boolean z, int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawOutline(this.m_internalObject, z, i);
    }

    public void setFontFamily(int i, String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontFamily(this.m_internalObject, i, str);
    }

    public void setItalic(int i, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetItalic(this.m_internalObject, i, z);
    }

    public void setOpacity(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f);
    }

    public void setOutlineColor(NvsColor nvsColor, int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, nvsColor, i);
    }

    public void setOutlineWidth(float f, int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineWidth(this.m_internalObject, f, i);
    }

    public void setPanoramicRotation(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicRotation(this.m_internalObject, f);
    }

    public void setPanoramicScaleX(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicScaleX(this.m_internalObject, f);
    }

    public void setPanoramicScaleY(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicScaleY(this.m_internalObject, f);
    }

    public void setPolarAngleRange(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPolarAngleRange(this.m_internalObject, f);
    }

    public void setRotationZ(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRotationZ(this.m_internalObject, f);
    }

    public void setScaleX(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScaleX(this.m_internalObject, f);
    }

    public void setScaleY(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScaleY(this.m_internalObject, f);
    }

    public void setText(int i, String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetText(this.m_internalObject, i, str);
    }

    public void setTextColor(int i, NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, i, nvsColor);
    }

    public void setVideoResolution(NvsVideoResolution nvsVideoResolution) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVideoResolution(this.m_internalObject, nvsVideoResolution);
    }

    public void setWeight(int i, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetWeight(this.m_internalObject, i, i2);
    }

    public void setZValue(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f);
    }

    public void translateCaption(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeTranslateCaption(this.m_internalObject, pointF);
    }
}
