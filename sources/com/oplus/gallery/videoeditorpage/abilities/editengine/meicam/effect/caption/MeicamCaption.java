package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption;

import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import com.meicam.sdk.NvsColor;
import com.meicam.sdk.NvsTimelineCaption;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.by6;
import com.oplus.aiunit.vision.hyl;
import com.oplus.aiunit.vision.k03;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ll4;
import com.oplus.aiunit.vision.m13;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MeicamCaption extends BaseCaption {
    public static final String CAPTION_DEFAULT_TEXT_COLOR = "#FFFFFFFF";
    private static final int CAPTION_DEFAULT_TRACK_INDEX = 1;
    private static final float DEFAULT_FLOAT_VALUE = 0.0f;
    private static final String DEFAULT_FONT_FAMILY = "";
    private static final int DEFAULT_FONT_WEIGHT = 400;
    public static final float DEFAULT_SCALE = 1.0f;
    private static final String DEFAULT_TEXT = "";
    private static final String OPPO_SANS_FONT_FAMILY = "OPPO Sans";
    private static final int OPPO_SANS_FONT_WEIGHT = 600;
    private static final String TAG = "MeicamCaption";
    private static final float TO_HALF = 2.0f;
    private by6 mCaptionTrimTimeInVideoClip;
    private String mFontPath;
    private transient NvsTimelineCaption mNvsCaption;
    private List<Integer> mVideoClipIndexList;
    private String mText = "";
    private boolean mOperationAdd = true;
    private PointF mTranslation = new PointF(0.0f, 0.0f);
    private float mScaleX = 1.0f;
    private float mScaleY = 1.0f;
    private float mRotation = 0.0f;
    private float mZValue = 1.0f;
    private boolean mClipAffinityEnabled = false;
    private float mFontSize = 0.0f;
    private String mFontFamily = "";
    private String mTextColor = CAPTION_DEFAULT_TEXT_COLOR;
    private boolean mBold = false;
    private boolean mOutlineSelectNone = false;
    private boolean mShadowSelectNone = false;
    private boolean mBackgroundSelectNone = false;
    private boolean mDrawOutline = false;
    private String mOutlineColor = CAPTION_DEFAULT_TEXT_COLOR;
    private float mOutlineWidth = 0.0f;
    private float mLetterSpacing = 0.0f;
    private float mLineSpacing = 0.0f;
    private boolean mDrawShadow = false;
    private String mShadowColor = CAPTION_DEFAULT_TEXT_COLOR;
    private PointF mShadowOffset = new PointF(0.0f, 0.0f);
    private float mAngle = 0.0f;
    private float mDistance = 0.0f;
    private float mShadowFeather = 0.0f;
    private float mOpacity = 0.0f;
    private boolean mDrawBackground = false;
    private String mBackgroundColor = CAPTION_DEFAULT_TEXT_COLOR;
    private float mBackgroundRadius = 0.0f;
    private float mBoundaryPaddingRatio = 0.0f;
    private boolean mItalic = false;
    private boolean mUnderline = false;
    private boolean mStrickeOut = false;
    private float mOutlineAlpha = 0.0f;
    private float mShadowAlpha = 0.0f;
    private float mBackgroundAlpha = 0.0f;

    /* renamed from: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption$1  reason: invalid class name */
    /* loaded from: classes11.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType;

        static {
            int[] iArr = new int[TextEffectType.values().length];
            $SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType = iArr;
            try {
                iArr[TextEffectType.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType[TextEffectType.STROKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType[TextEffectType.SHADOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType[TextEffectType.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes11.dex */
    public enum TextEffectType {
        TEXT,
        STROKE,
        SHADOW,
        BACKGROUND
    }

    public MeicamCaption(String str) {
        super(str);
    }

    private void calculateShadowDistanceAndAngle() {
        PointF pointF = this.mShadowOffset;
        float f = pointF.x;
        float f2 = pointF.y;
        this.mDistance = (float) Math.round((float) Math.sqrt((double) ((f2 * f2) + (f * f))));
        this.mAngle = (float) Math.round((float) Math.toDegrees(Math.atan2((double) f2, (double) f)));
    }

    private void setFontWight() {
        if (TextUtils.isEmpty(this.mFontFamily) || this.mFontFamily.startsWith(OPPO_SANS_FONT_FAMILY)) {
            this.mBold = true;
            this.mNvsCaption.setWeight(600);
            return;
        }
        this.mBold = false;
        this.mNvsCaption.setWeight(400);
    }

    private void updateCaptionProperties() {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            if (nvsTimelineCaption.getText() != null) {
                this.mText = this.mNvsCaption.getText();
            }
            if (this.mNvsCaption.getCaptionTranslation() != null) {
                this.mTranslation = this.mNvsCaption.getCaptionTranslation();
            }
            if (this.mNvsCaption.getCaptionStylePackageId() != null) {
                this.mCaptionStyleId = this.mNvsCaption.getCaptionStylePackageId();
            }
            this.mRotation = this.mNvsCaption.getRotationZ();
            this.mScaleX = this.mNvsCaption.getScaleX();
            this.mScaleY = this.mNvsCaption.getScaleY();
            this.mFontSize = this.mNvsCaption.getFontSize();
            if (this.mNvsCaption.getFontFamily() != null) {
                this.mFontFamily = this.mNvsCaption.getFontFamily();
            }
            if (this.mNvsCaption.getFontFilePath() != null) {
                this.mFontPath = this.mNvsCaption.getFontFilePath();
            }
            this.mTextColor = ll4.b(this.mNvsCaption.getTextColor());
            this.mBold = this.mNvsCaption.getBold();
            this.mItalic = this.mNvsCaption.getItalic();
            this.mUnderline = this.mNvsCaption.getUnderline();
            this.mDrawOutline = this.mNvsCaption.getDrawOutline();
            this.mOutlineColor = ll4.b(this.mNvsCaption.getOutlineColor());
            this.mOutlineWidth = this.mNvsCaption.getOutlineWidth();
            this.mDrawShadow = this.mNvsCaption.getDrawShadow();
            this.mShadowColor = ll4.b(this.mNvsCaption.getShadowColor());
            this.mShadowFeather = this.mNvsCaption.getShadowFeather();
            if (this.mNvsCaption.getShadowOffset() != null) {
                this.mShadowOffset = this.mNvsCaption.getShadowOffset();
                calculateShadowDistanceAndAngle();
            }
            this.mBackgroundColor = ll4.b(this.mNvsCaption.getBackgroundColor());
            this.mBackgroundRadius = this.mNvsCaption.getBackgroundRadius();
            this.mBoundaryPaddingRatio = this.mNvsCaption.getBoundaryPaddingRatio();
            this.mStrickeOut = this.mNvsCaption.getStrikeOut();
            this.mOutlineSelectNone = false;
            this.mShadowSelectNone = false;
            this.mBackgroundSelectNone = false;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void applyCaptionStyle(String str) {
        if (this.mNvsCaption != null) {
            int captionType = getCaptionType();
            if (captionType == 0) {
                this.mNvsCaption.applyCaptionStyle(str);
            } else if (captionType == 1) {
                this.mNvsCaption.applyModularCaptionContext(str);
            } else if (captionType == 2) {
                this.mNvsCaption.applyModularCaptionRenderer(str);
            } else if (captionType == 3) {
                this.mNvsCaption.applyModularCaptionAnimation(str);
            } else if (captionType == 4) {
                this.mNvsCaption.applyModularCaptionInAnimation(str);
            } else if (captionType != 5) {
                this.mNvsCaption.applyCaptionStyle(str);
            } else {
                this.mNvsCaption.applyModularCaptionOutAnimation(str);
            }
            this.mCaptionStyleId = str;
        }
    }

    public void clearTextColorEffect(TextEffectType textEffectType, String str) {
        if (this.mNvsCaption != null && !TextUtils.isEmpty(str)) {
            NvsColor a2 = ll4.a(str);
            int i = AnonymousClass1.$SwitchMap$com$oplus$gallery$videoeditorpage$abilities$editengine$meicam$effect$caption$MeicamCaption$TextEffectType[textEffectType.ordinal()];
            if (i == 1) {
                this.mNvsCaption.setTextColor(a2);
            } else if (i == 2) {
                this.mNvsCaption.setOutlineColor(a2);
                setDrawOutline(false);
            } else if (i == 3) {
                this.mNvsCaption.setShadowColor(a2);
                setDrawShadow(false);
            } else if (i != 4) {
                kg8.G(3, TAG, "[clearTextColorEffect] Unsupported TextEffectType: " + textEffectType);
            } else {
                this.mNvsCaption.setBackgroundColor(a2);
                setDrawBackground(false);
            }
        }
    }

    public BaseCaption copy(ITimeline iTimeline, int i) {
        if (iTimeline == null) {
            return null;
        }
        m13 m13 = new m13(this.mInTime, this.mOutTime);
        m13.c = this.mText;
        m13.e = getTrackIndex();
        m13.d = i;
        return copy(iTimeline, i, m13);
    }

    public float getAngle() {
        return this.mAngle;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getBackgroundAlpha() {
        return this.mBackgroundAlpha;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getBackgroundColor() {
        return this.mBackgroundColor;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getBackgroundRadius() {
        return this.mBackgroundRadius;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getBackgroundSelectNone() {
        return this.mBackgroundSelectNone;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getBold() {
        return this.mBold;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getBoundaryPaddingRatio() {
        return this.mBoundaryPaddingRatio;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public List<PointF> getBoundingRectangleVertices() {
        int i;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption == null) {
            return new ArrayList();
        }
        if (nvsTimelineCaption.isFrameCaption()) {
            i = 5;
        } else {
            i = 4;
        }
        return this.mNvsCaption.getCaptionBoundingVertices(i);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public List<PointF> getCaptionBoundingVertices(int i) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            return nvsTimelineCaption.getCaptionBoundingVertices(i);
        }
        return new ArrayList();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public List<PointF> getCaptionFrameVertices() {
        return getCaptionBoundingVertices(2);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getCaptionStyleId() {
        return this.mCaptionStyleId;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public int getCationAlignment() {
        return super.getCationAlignment();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getClipAffinityEnabled() {
        return this.mClipAffinityEnabled;
    }

    public float getDistance() {
        return this.mDistance;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getDrawBackground() {
        return this.mDrawBackground;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getDrawOutline() {
        return this.mDrawOutline;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getDrawShadow() {
        return this.mDrawShadow;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getFontFamily() {
        return this.mFontFamily;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getFontPath() {
        return this.mFontPath;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getFontSize() {
        return this.mFontSize;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public by6 getHeadTailTimeRange() {
        return this.mCaptionTrimTimeInVideoClip;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getItalic() {
        return this.mItalic;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getLetterSpacing() {
        return this.mLetterSpacing;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getLineSpacing() {
        return this.mLineSpacing;
    }

    public NvsTimelineCaption getNvsCaption() {
        return this.mNvsCaption;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getOpacity() {
        return this.mOpacity;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getOutlineAlpha() {
        return this.mOutlineAlpha;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getOutlineColor() {
        return this.mOutlineColor;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getOutlineSelectNone() {
        return this.mOutlineSelectNone;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getOutlineWidth() {
        return this.mOutlineWidth;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getRotation() {
        return this.mRotation;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getScaleX() {
        return this.mScaleX;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getScaleY() {
        return this.mScaleY;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getShadowAlpha() {
        return this.mShadowAlpha;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getShadowColor() {
        return this.mShadowColor;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getShadowFeather() {
        return this.mShadowFeather;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public PointF getShadowOffset() {
        return this.mShadowOffset;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getShadowSelectNone() {
        return this.mShadowSelectNone;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getStrikeOut() {
        return this.mStrickeOut;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getText() {
        return this.mText;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public RectF getTextBoundingRect() {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            return nvsTimelineCaption.getTextBoundingRect();
        }
        return new RectF();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public String getTextColor() {
        return this.mTextColor;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public PointF getTranslation() {
        return this.mTranslation;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean getUnderline() {
        return this.mUnderline;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public List<Integer> getVideoClipIndexList() {
        return this.mVideoClipIndexList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public float getZValue() {
        return this.mZValue;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public boolean isOperationAdd() {
        return this.mOperationAdd;
    }

    public NvsTimelineCaption rebuild(ITimeline iTimeline) {
        m13 m13 = new m13(this.mInTime, this.mOutTime);
        m13.c = this.mText;
        m13.e = this.mTrackIndex;
        m13.d = getCaptionType();
        NvsTimelineCaption rebuildCaption = iTimeline.rebuildCaption(m13);
        if (rebuildCaption == null) {
            kg8.j(3, TAG, "[rebuild] nvsCaption is null");
            return null;
        }
        rebuildCaption.setRecordingUserOperation(false);
        this.mNvsCaption = rebuildCaption;
        applyCaptionStyle(this.mCaptionStyleId);
        setTranslation(this.mTranslation);
        setScaleX(this.mScaleX);
        setScaleY(this.mScaleY);
        setRotation(this.mRotation);
        setCaptionAlignment(getCationAlignment());
        setCaptionId(getCaptionId());
        setBold(this.mBold);
        setItalic(this.mItalic);
        setUnderline(this.mUnderline);
        setStrikeOut(this.mStrickeOut);
        setTextColor(this.mTextColor);
        setOutlineSelectNone(this.mOutlineSelectNone);
        setDrawOutline(this.mDrawOutline);
        setOutlineColor(this.mOutlineColor);
        setOutlineWidth(this.mOutlineWidth);
        setOutlineAlpha(this.mOutlineAlpha);
        setShadowSelectNone(this.mShadowSelectNone);
        setDrawShadow(this.mDrawShadow);
        setShadowColor(this.mShadowColor);
        setShadowFeather(this.mShadowFeather);
        setShadowOffset(this.mShadowOffset);
        setShadowAlpha(this.mShadowAlpha);
        setBackgroundSelectNone(this.mBackgroundSelectNone);
        setDrawBackground(this.mDrawBackground);
        setBackgroundColor(this.mBackgroundColor);
        setBackgroundRadius(this.mBackgroundRadius);
        setBackgroundAlpha(this.mBackgroundAlpha);
        setBoundaryPaddingRatio(this.mBoundaryPaddingRatio);
        setFontSize(this.mFontSize);
        setFontPath(this.mFontPath);
        return rebuildCaption;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void rotateCaption(float f, PointF pointF) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && nvsTimelineCaption.getTextBoundingRect() != null) {
            this.mNvsCaption.rotateCaption(f, pointF);
            this.mRotation = this.mNvsCaption.getRotationZ();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void scaleCaption(float f) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            RectF textBoundingRect = nvsTimelineCaption.getTextBoundingRect();
            if (textBoundingRect == null) {
                kg8.j(3, TAG, "[scaleCaption] captionRect is null");
                return;
            }
            this.mNvsCaption.scaleCaption(f, new PointF((textBoundingRect.left + textBoundingRect.right) / 2.0f, (textBoundingRect.top + textBoundingRect.bottom) / 2.0f));
            this.mScaleX = this.mNvsCaption.getScaleX();
            this.mScaleY = this.mNvsCaption.getScaleY();
        }
    }

    public void setAngle(float f) {
        this.mAngle = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBackgroundAlpha(float f) {
        this.mBackgroundAlpha = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBackgroundColor(String str) {
        if (this.mNvsCaption != null && !TextUtils.isEmpty(str)) {
            this.mBackgroundColor = str;
            this.mNvsCaption.setBackgroundColor(ll4.a(str));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBackgroundRadius(float f) {
        this.mBackgroundRadius = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setBackgroundRadius(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBackgroundSelectNone(boolean z) {
        this.mBackgroundSelectNone = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBold(boolean z) {
        this.mBold = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption == null) {
            return;
        }
        if (z) {
            nvsTimelineCaption.setWeight(600);
        } else {
            nvsTimelineCaption.setWeight(400);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setBoundaryPaddingRatio(float f) {
        this.mBoundaryPaddingRatio = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setBoundaryPaddingRatio(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setCaptionAlignment(int i) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setTextAlignment(i);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setCaptionStyleId(String str) {
        if (!TextUtils.isEmpty(str)) {
            applyCaptionStyle(str);
            updateCaptionProperties();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setClipAffinityEnabled(boolean z) {
        this.mClipAffinityEnabled = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setClipAffinityEnabled(z);
        }
    }

    public void setDistance(float f) {
        this.mDistance = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setDrawBackground(boolean z) {
        this.mDrawBackground = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setDrawOutline(boolean z) {
        this.mDrawOutline = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setDrawOutline(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setDrawShadow(boolean z) {
        this.mDrawShadow = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setDrawShadow(z);
        }
    }

    public void setFontByFilePath(String str) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setFontByFilePath(str);
            String fontFilePath = this.mNvsCaption.getFontFilePath();
            String fontFamily = this.mNvsCaption.getFontFamily();
            kg8.w(TAG, 3, k03.b("[setFontByFilePath] fontPath:", fontFilePath, " fontFamily:", fontFamily));
            if (fontFilePath != null) {
                this.mFontPath = fontFilePath;
            }
            if (fontFamily != null) {
                this.mFontFamily = fontFamily;
            }
            setFontWight();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setFontFamily(String str) {
        this.mFontFamily = str;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setFontFamily(str);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setFontPath(String str) {
        this.mFontPath = str;
        setFontByFilePath(str);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setFontSize(float f) {
        this.mFontSize = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && f > 0.0f) {
            nvsTimelineCaption.setFontSize(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        super.setInTime(j);
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.changeInPoint(j);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setItalic(boolean z) {
        this.mItalic = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setItalic(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setLetterSpacing(float f) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && f > 0.0f) {
            this.mLetterSpacing = f;
            nvsTimelineCaption.setLetterSpacingType(1);
            this.mNvsCaption.setLetterSpacing(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setLineSpacing(float f) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && f > 0.0f) {
            this.mLineSpacing = f;
            nvsTimelineCaption.setLineSpacing(f);
        }
    }

    public void setNvsCaption(NvsTimelineCaption nvsTimelineCaption) {
        if (nvsTimelineCaption == null) {
            kg8.j(3, TAG, "[setNvsCaption] nvsCaption is null");
            return;
        }
        nvsTimelineCaption.setCaptionTranslation(new PointF(0.0f, 0.0f));
        nvsTimelineCaption.setBold(false);
        nvsTimelineCaption.setRecordingUserOperation(false);
        this.mNvsCaption = nvsTimelineCaption;
        setFontWight();
        updateCaptionProperties();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOpacity(float f) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && f > 0.0f) {
            this.mOpacity = f;
            nvsTimelineCaption.setOpacity(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOperationAdd(boolean z) {
        this.mOperationAdd = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        super.setOutTime(j);
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.changeOutPoint(j);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOutlineAlpha(float f) {
        this.mOutlineAlpha = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOutlineColor(String str) {
        this.mOutlineColor = str;
        if (this.mNvsCaption != null && !hyl.a(str)) {
            this.mNvsCaption.setOutlineColor(ll4.a(str));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOutlineSelectNone(boolean z) {
        this.mOutlineSelectNone = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setOutlineWidth(float f) {
        this.mOutlineWidth = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setOutlineWidth(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setRotation(float f) {
        this.mRotation = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setRotationZ(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setScaleX(float f) {
        this.mScaleX = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setScaleX(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setScaleY(float f) {
        this.mScaleY = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setScaleY(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setShadowAlpha(float f) {
        this.mShadowAlpha = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setShadowColor(String str) {
        this.mShadowColor = str;
        if (this.mNvsCaption != null && !TextUtils.isEmpty(str)) {
            this.mNvsCaption.setShadowColor(ll4.a(str));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setShadowFeather(float f) {
        this.mShadowFeather = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setShadowFeather(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setShadowOffset(PointF pointF) {
        this.mShadowOffset = pointF;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setShadowOffset(pointF);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setShadowSelectNone(boolean z) {
        this.mShadowSelectNone = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setStrikeOut(boolean z) {
        this.mStrickeOut = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setStrikeOut(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setText(String str) {
        this.mText = str;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setText(str);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setTextColor(String str) {
        this.mTextColor = str;
        if (this.mNvsCaption != null && !hyl.a(str)) {
            this.mNvsCaption.setTextColor(ll4.a(str));
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setTrackIndex(int i) {
        super.setTrackIndex(i);
        setZValue((float) i);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setTranslation(PointF pointF) {
        if (pointF != null) {
            this.mTranslation = pointF;
            NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
            if (nvsTimelineCaption != null) {
                nvsTimelineCaption.setCaptionTranslation(pointF);
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setUnderline(boolean z) {
        this.mUnderline = z;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setUnderline(z);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void setZValue(float f) {
        this.mZValue = f;
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null) {
            nvsTimelineCaption.setZValue(f);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void translateCaption(PointF pointF) {
        NvsTimelineCaption nvsTimelineCaption;
        if (pointF != null && (nvsTimelineCaption = this.mNvsCaption) != null) {
            nvsTimelineCaption.translateCaption(pointF);
            this.mTranslation = this.mNvsCaption.getCaptionTranslation();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void updateCaptionSpeedParams(spa spa) {
        if (spa == null) {
            kg8.l(TAG, 3, "[updateCaptionSpeedRange]: videoTrack is null", null);
            return;
        }
        brc q3 = spa.q3(getInTime());
        if (q3 == null) {
            kg8.l(TAG, 3, "[updateCaptionSpeedRange]: inTimeVideoClip is null", null);
            return;
        }
        brc q32 = spa.q3(getOutTime());
        if (q32 == null) {
            kg8.l(TAG, 3, "[updateCaptionSpeedRange]: outTimeVideoClip is null", null);
            return;
        }
        this.mVideoClipIndexList = new ArrayList();
        for (int i = 0; i < spa.s().size(); i++) {
            if (i >= spa.i6(q3) && i <= spa.i6(q32)) {
                this.mVideoClipIndexList.add(Integer.valueOf(i));
            }
        }
        this.mCaptionTrimTimeInVideoClip = new by6(q3.h1(getInTime()), q32.h1(getOutTime()));
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption
    public void rotateCaption(float f) {
        NvsTimelineCaption nvsTimelineCaption = this.mNvsCaption;
        if (nvsTimelineCaption != null && nvsTimelineCaption.getTextBoundingRect() != null) {
            this.mNvsCaption.rotateCaption(f);
            this.mRotation = this.mNvsCaption.getRotationZ();
        }
    }

    public BaseCaption copy(ITimeline iTimeline, int i, m13 m13) {
        if (m13 == null) {
            return null;
        }
        BaseCaption appendCaption = iTimeline.appendCaption(m13);
        boolean z = i != getCaptionType();
        updateCaptionProperties();
        if (appendCaption != null && !z) {
            appendCaption.setIsDefaultCaption(getIsDefaultCaption());
            appendCaption.applyCaptionStyle(this.mCaptionStyleId);
            appendCaption.setTranslation(this.mTranslation);
            appendCaption.setScaleX(this.mScaleX);
            appendCaption.setScaleY(this.mScaleY);
            appendCaption.setRotation(this.mRotation);
            appendCaption.setCaptionAlignment(getCationAlignment());
            appendCaption.setCaptionId(getCaptionId());
            appendCaption.setBold(this.mBold);
            appendCaption.setItalic(this.mItalic);
            appendCaption.setUnderline(this.mUnderline);
            appendCaption.setTextColor(this.mTextColor);
            appendCaption.setOutlineSelectNone(this.mOutlineSelectNone);
            appendCaption.setDrawOutline(this.mDrawOutline);
            appendCaption.setOutlineColor(this.mOutlineColor);
            appendCaption.setOutlineWidth(this.mOutlineWidth);
            appendCaption.setOutlineAlpha(this.mOutlineAlpha);
            appendCaption.setShadowSelectNone(this.mShadowSelectNone);
            appendCaption.setDrawShadow(this.mDrawShadow);
            appendCaption.setShadowColor(this.mShadowColor);
            appendCaption.setShadowFeather(this.mShadowFeather);
            appendCaption.setShadowOffset(this.mShadowOffset);
            appendCaption.setShadowAlpha(this.mShadowAlpha);
            appendCaption.setBackgroundSelectNone(this.mBackgroundSelectNone);
            appendCaption.setDrawBackground(this.mDrawBackground);
            appendCaption.setBackgroundColor(this.mBackgroundColor);
            appendCaption.setBackgroundRadius(this.mBackgroundRadius);
            appendCaption.setBackgroundAlpha(this.mBackgroundAlpha);
            appendCaption.setBoundaryPaddingRatio(this.mBoundaryPaddingRatio);
            appendCaption.setFontPath(this.mFontPath);
            appendCaption.setFontSize(this.mFontSize);
            appendCaption.setFontFamily(this.mFontFamily);
            appendCaption.setStyleId(getStyleId());
            appendCaption.setFontId(getFontId());
            appendCaption.setOperationAdd(false);
        }
        return appendCaption;
    }

    public MeicamCaption() {
        super(TAG);
    }

    public BaseCaption copy(ITimeline iTimeline) {
        return copy(iTimeline, getCaptionType());
    }

    public BaseCaption copy(ITimeline iTimeline, m13 m13) {
        return copy(iTimeline, getCaptionType(), m13);
    }
}
