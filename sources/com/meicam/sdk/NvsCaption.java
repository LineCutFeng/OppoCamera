package com.meicam.sdk;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsCaption extends NvsFx {
    public static final int BOUNDING_TYPE_FRAME = 2;
    public static final int BOUNDING_TYPE_TEXT = 0;
    public static final int BOUNDING_TYPE_TEXT_FRAME = 1;
    public static final int BOUNDING_TYPE_TEXT_ORIGIN_FRAME = 3;
    public static final int BOUNDING_TYPE_TYPOGRAPHIC_FRAME_TEXT = 5;
    public static final int BOUNDING_TYPE_TYPOGRAPHIC_TEXT = 4;
    public static final int DEFAULT_CATEGORY = 0;
    public static final int LETTER_SPACING_TYPE_ABSOLUTE = 1;
    public static final int LETTER_SPACING_TYPE_PERCENTAGE = 0;
    public static final int NOT_USE_ASSET_DEFAULT_PARAM = 1;
    public static final int ROLE_IN_THEME_GENERAL = 0;
    public static final int ROLE_IN_THEME_TITLE = 1;
    public static final int ROLE_IN_THEME_TRAILER = 2;
    public static final int TEXT_ALIGNMENT_BOTTOM = 4;
    public static final int TEXT_ALIGNMENT_CENTER = 1;
    public static final int TEXT_ALIGNMENT_LEFT = 0;
    public static final int TEXT_ALIGNMENT_RIGHT = 2;
    public static final int TEXT_ALIGNMENT_TOP = 3;
    public static final int TEXT_ALIGNMENT_VCENTER = 5;
    public static final int THEME_CATEGORY = 2;
    public static final int USER_CATEGORY = 1;
    public static final int USE_ASSET_DEFAULT_PARAM = 0;

    /* loaded from: classes6.dex */
    public static class MotionParameters {
        public float anchorX = 0.0f;
        public float anchorY = 0.0f;
        public float scaleX = 1.0f;
        public float scaleY = 1.0f;
        public float rotationZ = 0.0f;
        public float transX = 0.0f;
        public float transY = 0.0f;
    }

    private native boolean nativeApplyCaptionAnimation(long j, String str);

    private native boolean nativeApplyCaptionContext(long j, String str);

    private native boolean nativeApplyCaptionInAnimation(long j, String str);

    private native boolean nativeApplyCaptionOutAnimation(long j, String str);

    private native boolean nativeApplyCaptionRenderer(long j, String str);

    private native boolean nativeApplyCaptionStyle(long j, String str, int i);

    private native PointF nativeGetAnchorPoint(long j);

    private native int nativeGetAnimationPeroid(long j);

    private native NvsColor nativeGetBackgroundColor(long j);

    private native float nativeGetBackgroundRadius(long j);

    private native boolean nativeGetBold(long j);

    private native float nativeGetBoundaryPaddingRatio(long j);

    private native List<PointF> nativeGetBoundingRectangleVertices(long j);

    private native String nativeGetCaptionAnimationPackageId(long j);

    private native List<PointF> nativeGetCaptionBoundingVertices(long j, int i, MotionParameters motionParameters);

    private native String nativeGetCaptionContextPackageId(long j);

    private native String nativeGetCaptionInAnimationPackageId(long j);

    private native String nativeGetCaptionOutAnimationPackageId(long j);

    private native String nativeGetCaptionRendererPackageId(long j);

    private native String nativeGetCaptionStylePackageId(long j);

    private native PointF nativeGetCaptionTranslation(long j);

    private native int nativeGetCategory(long j);

    private native float nativeGetCenterAzimuthAngle(long j);

    private native float nativeGetCenterPolarAngle(long j);

    private native int nativeGetComplexRenderLayerCount(long j);

    private native float nativeGetComplexRenderLayerOpacity(long j, int i);

    private native NvsColor nativeGetComplexRenderLayerOutlineColor(long j, int i);

    private native float nativeGetComplexRenderLayerOutlineWidth(long j, int i);

    private native NvsControlPointPair nativeGetControlPoint(long j, String str);

    private native boolean nativeGetDisableElegantTextHeight(long j);

    private native boolean nativeGetDrawOutline(long j);

    private native boolean nativeGetDrawShadow(long j);

    private native String nativeGetFontFamily(long j);

    private native String nativeGetFontFilePath(long j);

    private native float nativeGetFontSize(long j);

    private native int nativeGetInAnimationDuration(long j);

    private native boolean nativeGetItalic(long j);

    private native float nativeGetLetterSpacing(long j);

    private native int nativeGetLetterSpacingType(long j);

    private native float nativeGetLineSpacing(long j);

    private native float nativeGetOpacity(long j);

    private native float nativeGetOrthoAngleRange(long j);

    private native int nativeGetOutAnimationDuration(long j);

    private native NvsColor nativeGetOutlineColor(long j);

    private native float nativeGetOutlineWidth(long j);

    private native float nativeGetPanoramicRotationAngle(long j);

    private native float nativeGetPanoramicScaleX(long j);

    private native float nativeGetPanoramicScaleY(long j);

    private native float nativeGetPolarAngleRange(long j);

    private native int nativeGetRoleInTheme(long j);

    private native float nativeGetRotationZ(long j);

    private native float nativeGetScaleX(long j);

    private native float nativeGetScaleY(long j);

    private native NvsColor nativeGetSecondaryColor(long j);

    private native NvsColor nativeGetSecondaryOutlineColor(long j);

    private native NvsColor nativeGetShadowColor(long j);

    private native float nativeGetShadowFeather(long j);

    private native PointF nativeGetShadowOffset(long j);

    private native boolean nativeGetStrikeOut(long j);

    private native String nativeGetText(long j);

    private native int nativeGetTextAlignment(long j);

    private native RectF nativeGetTextBoundingRect(long j);

    private native float nativeGetTextCenterAzimuthAngle(long j);

    private native float nativeGetTextCenterPolarAngle(long j);

    private native NvsColor nativeGetTextColor(long j);

    private native NvsCaptionTextLayout nativeGetTextLayout(long j);

    private native float nativeGetTextOrthoAngleRange(long j);

    private native float nativeGetTextPolarAngleRange(long j);

    private native List<NvsCaptionSpan> nativeGetTextSpanList(long j);

    private native int nativeGetTextVerticalAlignment(long j);

    private native boolean nativeGetUnderline(long j);

    private native boolean nativeGetVerticalLayout(long j);

    private native int nativeGetWeight(long j);

    private native float nativeGetZValue(long j);

    private native boolean nativeHasOutlineLayerInComplexRender(long j, int i);

    private native boolean nativeIsFrameCaption(long j);

    private native boolean nativeIsModular(long j);

    private native boolean nativeIsPanoramic(long j);

    private native boolean nativeIsRecordingUserOperation(long j);

    private native void nativeRotateCaption(long j, float f, PointF pointF);

    private native void nativeScaleCaption(long j, float f, PointF pointF);

    private native void nativeSetAnchorPoint(long j, PointF pointF);

    private native void nativeSetAnimationPeroid(long j, int i);

    private native void nativeSetBackgroundColor(long j, NvsColor nvsColor);

    private native void nativeSetBackgroundRadius(long j, float f);

    private native void nativeSetBold(long j, boolean z);

    private native void nativeSetBoundaryPaddingRatio(long j, float f);

    private native void nativeSetCaptionTranslation(long j, PointF pointF);

    private native void nativeSetCenterAzimuthAngle(long j, float f);

    private native void nativeSetCenterPolarAngle(long j, float f);

    private native boolean nativeSetComplexRenderLayerOpacity(long j, int i, float f);

    private native boolean nativeSetComplexRenderLayerOutlineColor(long j, int i, NvsColor nvsColor);

    private native boolean nativeSetComplexRenderLayerOutlineWidth(long j, int i, float f);

    private native boolean nativeSetControlPoint(long j, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j, long j2);

    private native void nativeSetDisableElegantTextHeight(long j, boolean z);

    private native void nativeSetDrawOutline(long j, boolean z);

    private native void nativeSetDrawShadow(long j, boolean z);

    private native void nativeSetFontByFilePath(long j, String str);

    private native void nativeSetFontFamily(long j, String str);

    private native void nativeSetFontSize(long j, float f);

    private native void nativeSetFrameCaptionMaxFontSize(long j, float f);

    private native void nativeSetInAnimationDuration(long j, int i);

    private native void nativeSetItalic(long j, boolean z);

    private native void nativeSetLetterSpacing(long j, float f);

    private native void nativeSetLetterSpacingType(long j, int i);

    private native void nativeSetLineSpacing(long j, float f);

    private native void nativeSetOpacity(long j, float f);

    private native void nativeSetOutAnimationDuration(long j, int i);

    private native void nativeSetOutlineColor(long j, NvsColor nvsColor, boolean z);

    private native void nativeSetOutlineWidth(long j, float f);

    private native void nativeSetPanoramicRotationAngle(long j, float f);

    private native void nativeSetPanoramicScaleX(long j, float f);

    private native void nativeSetPanoramicScaleY(long j, float f);

    private native void nativeSetPolarAngleRange(long j, float f);

    private native void nativeSetRecordingUserOperation(long j, boolean z);

    private native void nativeSetRotationZ(long j, float f);

    private native void nativeSetScaleX(long j, float f);

    private native void nativeSetScaleY(long j, float f);

    private native void nativeSetSecondaryColor(long j, NvsColor nvsColor);

    private native void nativeSetSecondaryOutlineColor(long j, NvsColor nvsColor);

    private native void nativeSetShadowColor(long j, NvsColor nvsColor);

    private native void nativeSetShadowFeather(long j, float f);

    private native void nativeSetShadowOffset(long j, PointF pointF);

    private native void nativeSetStrikeOut(long j, boolean z);

    private native void nativeSetText(long j, String str);

    private native void nativeSetTextAlignment(long j, int i);

    private native void nativeSetTextColor(long j, NvsColor nvsColor, boolean z);

    private native void nativeSetTextFrameOriginRect(long j, RectF rectF);

    private native void nativeSetTextSpanList(long j, List<NvsCaptionSpan> list);

    private native void nativeSetTextVerticalAlignment(long j, int i);

    private native void nativeSetUnderline(long j, boolean z);

    private native void nativeSetVerticalLayout(long j, boolean z);

    private native void nativeSetWeight(long j, int i);

    private native void nativeSetZValue(long j, float f);

    private native void nativeTranslateCaption(long j, PointF pointF);

    public boolean applyCaptionStyle(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionStyle(this.m_internalObject, str, 1);
    }

    public boolean applyModularCaptionAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionContext(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionContext(this.m_internalObject, str);
    }

    public boolean applyModularCaptionInAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionInAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionOutAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionOutAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionRenderer(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionRenderer(this.m_internalObject, str);
    }

    public PointF getAnchorPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnchorPoint(this.m_internalObject);
    }

    public NvsColor getBackgroundColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundColor(this.m_internalObject);
    }

    public float getBackgroundRadius() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundRadius(this.m_internalObject);
    }

    public boolean getBold() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBold(this.m_internalObject);
    }

    public float getBoundaryPaddingRatio() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundaryPaddingRatio(this.m_internalObject);
    }

    public List<PointF> getBoundingRectangleVertices() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectangleVertices(this.m_internalObject);
    }

    public List<PointF> getCaptionBoundingVertices(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i, null);
    }

    public String getCaptionStylePackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionStylePackageId(this.m_internalObject);
    }

    public PointF getCaptionTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionTranslation(this.m_internalObject);
    }

    public int getCategory() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCategory(this.m_internalObject);
    }

    public float getCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject);
    }

    public float getCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject);
    }

    public int getComplexRenderLayerCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerCount(this.m_internalObject);
    }

    public float getComplexRenderLayerOpacity(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOpacity(this.m_internalObject, i);
    }

    public NvsColor getComplexRenderLayerOutlineColor(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOutlineColor(this.m_internalObject, i);
    }

    public float getComplexRenderLayerOutlineWidth(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOutlineWidth(this.m_internalObject, i);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public boolean getDisableElegantTextHeight() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDisableElegantTextHeight(this.m_internalObject);
    }

    public boolean getDrawOutline() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawOutline(this.m_internalObject);
    }

    public boolean getDrawShadow() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawShadow(this.m_internalObject);
    }

    public String getFontFamily() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFamily(this.m_internalObject);
    }

    public String getFontFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFilePath(this.m_internalObject);
    }

    public float getFontSize() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontSize(this.m_internalObject);
    }

    public boolean getItalic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetItalic(this.m_internalObject);
    }

    public float getLetterSpacing() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLetterSpacing(this.m_internalObject);
    }

    public int getLetterSpacingType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLetterSpacingType(this.m_internalObject);
    }

    public float getLineSpacing() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLineSpacing(this.m_internalObject);
    }

    public String getModularCaptionAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionAnimationPackageId(this.m_internalObject);
    }

    public int getModularCaptionAnimationPeroid() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimationPeroid(this.m_internalObject);
    }

    public String getModularCaptionContextPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionContextPackageId(this.m_internalObject);
    }

    public int getModularCaptionInAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInAnimationDuration(this.m_internalObject);
    }

    public String getModularCaptionInAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionInAnimationPackageId(this.m_internalObject);
    }

    public int getModularCaptionOutAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutAnimationDuration(this.m_internalObject);
    }

    public String getModularCaptionOutAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionOutAnimationPackageId(this.m_internalObject);
    }

    public String getModularCaptionRendererPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionRendererPackageId(this.m_internalObject);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public float getOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject);
    }

    public NvsColor getOutlineColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineColor(this.m_internalObject);
    }

    public float getOutlineWidth() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineWidth(this.m_internalObject);
    }

    public float getPanoramicRotation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicRotationAngle(this.m_internalObject);
    }

    public float getPanoramicScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleX(this.m_internalObject);
    }

    public float getPanoramicScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleY(this.m_internalObject);
    }

    public float getPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject);
    }

    public int getRoleInTheme() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRoleInTheme(this.m_internalObject);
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

    public NvsColor getSecondaryColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSecondaryColor(this.m_internalObject);
    }

    public NvsColor getSecondaryOutlineColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSecondaryOutlineColor(this.m_internalObject);
    }

    public NvsColor getShadowColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowColor(this.m_internalObject);
    }

    public float getShadowFeather() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowFeather(this.m_internalObject);
    }

    public PointF getShadowOffset() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowOffset(this.m_internalObject);
    }

    public boolean getStrikeOut() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetStrikeOut(this.m_internalObject);
    }

    public String getText() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetText(this.m_internalObject);
    }

    public int getTextAlignment() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextAlignment(this.m_internalObject);
    }

    public RectF getTextBoundingRect() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextBoundingRect(this.m_internalObject);
    }

    public float getTextCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextCenterAzimuthAngle(this.m_internalObject);
    }

    public float getTextCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextCenterPolarAngle(this.m_internalObject);
    }

    public NvsColor getTextColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextColor(this.m_internalObject);
    }

    public NvsCaptionTextLayout getTextLayout() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextLayout(this.m_internalObject);
    }

    public float getTextOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextOrthoAngleRange(this.m_internalObject);
    }

    public float getTextPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextPolarAngleRange(this.m_internalObject);
    }

    public List<NvsCaptionSpan> getTextSpanList() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextSpanList(this.m_internalObject);
    }

    public int getTextVerticalAlignment() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextVerticalAlignment(this.m_internalObject);
    }

    public boolean getUnderline() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetUnderline(this.m_internalObject);
    }

    public boolean getVerticalLayout() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVerticalLayout(this.m_internalObject);
    }

    public int getWeight() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetWeight(this.m_internalObject);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    public boolean hasOutlineLayerInComplexRender(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeHasOutlineLayerInComplexRender(this.m_internalObject, i);
    }

    public boolean isFrameCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsFrameCaption(this.m_internalObject);
    }

    public boolean isModular() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsModular(this.m_internalObject);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public boolean isRecordingUserOperation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsRecordingUserOperation(this.m_internalObject);
    }

    public void resetOutlineColorState() {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, null, true);
    }

    public void resetTextColorState() {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, null, true);
    }

    public void rotateCaption(float f) {
        NvsUtils.checkFunctionInMainThread();
        RectF textBoundingRect = getTextBoundingRect();
        rotateCaption(f, new PointF((textBoundingRect.left + textBoundingRect.right) / 2.0f, (textBoundingRect.top + textBoundingRect.bottom) / 2.0f));
    }

    public void scaleCaption(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleCaption(this.m_internalObject, f, pointF);
    }

    public void setAnchorPoint(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnchorPoint(this.m_internalObject, pointF);
    }

    public void setBackgroundColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, nvsColor);
    }

    public void setBackgroundRadius(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundRadius(this.m_internalObject, f);
    }

    public void setBold(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBold(this.m_internalObject, z);
    }

    public void setBoundaryPaddingRatio(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBoundaryPaddingRatio(this.m_internalObject, f);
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

    public boolean setComplexRenderLayerOpacity(int i, float f) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOpacity(this.m_internalObject, i, f);
    }

    public boolean setComplexRenderLayerOutlineColor(int i, NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOutlineColor(this.m_internalObject, i, nvsColor);
    }

    public boolean setComplexRenderLayerOutlineWidth(int i, float f) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOutlineWidth(this.m_internalObject, i, f);
    }

    public boolean setControlPoint(String str, NvsControlPointPair nvsControlPointPair) {
        return nativeSetControlPoint(getInternalObject(), str, nvsControlPointPair);
    }

    public void setCurrentKeyFrameTime(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCurrentKeyFrameTime(this.m_internalObject, j);
    }

    public void setDisableElegantTextHeight(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDisableElegantTextHeight(this.m_internalObject, z);
    }

    public void setDrawOutline(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawOutline(this.m_internalObject, z);
    }

    public void setDrawShadow(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawShadow(this.m_internalObject, z);
    }

    public void setFontByFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontByFilePath(this.m_internalObject, str);
    }

    public void setFontFamily(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontFamily(this.m_internalObject, str);
    }

    public void setFontSize(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontSize(this.m_internalObject, f);
    }

    public void setFrameCaptionMaxFontSize(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFrameCaptionMaxFontSize(this.m_internalObject, f);
    }

    public void setItalic(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetItalic(this.m_internalObject, z);
    }

    public void setLetterSpacing(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLetterSpacing(this.m_internalObject, f);
    }

    public void setLetterSpacingType(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLetterSpacingType(this.m_internalObject, i);
    }

    public void setLineSpacing(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLineSpacing(this.m_internalObject, f);
    }

    public void setModularCaptionAnimationPeroid(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnimationPeroid(this.m_internalObject, i);
    }

    public void setModularCaptionInAnimationDuration(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetInAnimationDuration(this.m_internalObject, i);
    }

    public void setModularCaptionOutAnimationDuration(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutAnimationDuration(this.m_internalObject, i);
    }

    public void setOpacity(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f);
    }

    public void setOutlineColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, nvsColor, false);
    }

    public void setOutlineWidth(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineWidth(this.m_internalObject, f);
    }

    public void setPanoramicRotation(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicRotationAngle(this.m_internalObject, f);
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

    public void setRecordingUserOperation(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRecordingUserOperation(this.m_internalObject, z);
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

    public void setSecondaryColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSecondaryColor(this.m_internalObject, nvsColor);
    }

    public void setSecondaryOutlineColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSecondaryOutlineColor(this.m_internalObject, nvsColor);
    }

    public void setShadowColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowColor(this.m_internalObject, nvsColor);
    }

    public void setShadowFeather(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowFeather(this.m_internalObject, f);
    }

    public void setShadowOffset(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowOffset(this.m_internalObject, pointF);
    }

    public void setStrikeOut(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrikeOut(this.m_internalObject, z);
    }

    public void setText(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetText(this.m_internalObject, str);
    }

    public void setTextAlignment(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextAlignment(this.m_internalObject, i);
    }

    public void setTextColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, nvsColor, false);
    }

    public void setTextFrameOriginRect(RectF rectF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextFrameOriginRect(this.m_internalObject, rectF);
    }

    public void setTextSpanList(List<NvsCaptionSpan> list) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextSpanList(this.m_internalObject, list);
    }

    public void setTextVerticalAlignment(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextVerticalAlignment(this.m_internalObject, i);
    }

    public void setUnderline(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetUnderline(this.m_internalObject, z);
    }

    public void setVerticalLayout(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVerticalLayout(this.m_internalObject, z);
    }

    public void setWeight(int i) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetWeight(this.m_internalObject, i);
    }

    public void setZValue(float f) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f);
    }

    public void translateCaption(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeTranslateCaption(this.m_internalObject, pointF);
    }

    public boolean applyCaptionStyle(String str, int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionStyle(this.m_internalObject, str, i);
    }

    public List<PointF> getCaptionBoundingVertices(int i, MotionParameters motionParameters) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i, motionParameters);
    }

    public void rotateCaption(float f, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateCaption(this.m_internalObject, f, pointF);
    }
}
