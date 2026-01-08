package com.coui.appcompat.seekbar;

import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.coui.appcompat.view.DescendantOffsetUtil;
import com.coui.appcompat.view.ViewUtil;
import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.an4;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.c92;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.gb5;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.ll2;
import com.oplus.aiunit.vision.ml2;
import com.oplus.aiunit.vision.n38;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.uan;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.w28;
import com.oplus.aiunit.vision.xj2;
import com.oplus.aiunit.vision.yx0;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$string;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RequiresApi(api = 22)
/* loaded from: classes5.dex */
public class COUISeekBar extends AbsSeekBar implements yx0, qy0 {
    private static final float BACKGROUND_RADIUS_SCALE;
    private static final float CLICK_SPRING_RESPONSE;
    private static final int DAMPING_DISTANCE;
    private static final int DEFORMATION_SCALE_FACTOR;
    private static final float DEFORMATION_SPRING_RESPONSE;
    protected static final int DIRECTION_180;
    protected static final int DIRECTION_90;
    private static final int DURATION_150;
    private static final int DURATION_483;
    private static final int FAST_MOVE_VELOCITY;
    private static final int FLEXIBLE_FOLLOW_HAND_SCALE_FACTOR;
    private static final float FLEXIBLE_FOLLOW_HAND_SPRING_RESPONSE;
    private static final float GLITTER_EFFECT_SPRING_RESPONSE;
    private static final float MAX_FAST_MOVE_PERCENT;
    private static final float MAX_MOVE_DAMPING;
    private static final int MAX_VELOCITY;
    private static final float MIN_FAST_MOVE_PERCENT;
    public static final int MOVE_BY_DEFAULT;
    public static final int MOVE_BY_DISTANCE;
    public static final int MOVE_BY_FINGER;
    private static final int ONE_SECOND_UNITS;
    private static final int PHYSICAL_VELOCITY_LIMIT;
    protected static final int RELEASE_ANIM_DURATION;
    private static final float SCALE_DEFORMATION_MAX;
    private static final float SCALE_DEFORMATION_MIN;
    private static final int SCALE_DEFORMATION_TIMES;
    protected static final float SCALE_MAX;
    protected static final float SCALE_MIN;
    protected static final float SPRING_BOUNCE;
    private static final String TAG;
    private static final float THUMB_SCALE_SPRING_RESPONSE;
    private static final int TOUCH_ANIMATION_ENLARGE_DURATION;
    private static final int VELOCITY_COMPUTE_TIME;
    protected int mBackgroundColor;
    ColorStateList mBackgroundColorStateList;
    protected float mBackgroundEnlargeScale;
    protected float mBackgroundHeight;
    private Path mBackgroundPath;
    protected float mBackgroundRadius;
    protected RectF mBackgroundRect;
    protected float mBackgroundRoundCornerWeight;
    protected SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    private Locale mCachedLocale;
    protected COUISpringAnimation mClickAnim;
    protected ValueAnimator mClickAnimator;
    protected AnimatorSet mClickAnimatorSet;
    protected Path mClipProgressPath;
    protected RectF mClipProgressRect;
    protected float mCurBackgroundHeight;
    protected float mCurBackgroundRadius;
    protected float mCurBottomDeformationValue;
    private int mCurGlitterEffectAlpha;
    private float mCurGlitterEffectValue;
    protected float mCurPaddingHorizontal;
    protected float mCurProgressHeight;
    protected float mCurProgressRadius;
    protected float mCurThumbRadius;
    protected float mCurTopDeformationValue;
    private float mDamping;
    private COUISpringAnimation mDeformationAnim;
    protected float mDrawProgressScale;
    protected boolean mEnableAdaptiveVibrator;
    protected boolean mEnableVibrator;
    private float mFastMoveScaleOffsetX;
    private f4l mFastMoveSpring;
    private h4l mFastMoveSpringConfig;
    private COUISpringAnimation mFlexibleFollowHandAnim;
    private w28 mFlingBehavior;
    private float mFlingDampingRatio;
    private float mFlingFrequency;
    private float mFlingLinearDamping;
    private n38 mFlingValueHolder;
    private float mFlingVelocity;
    private COUISpringAnimation mGlitterEffectAnim;
    private int mGlitterEffectMaxColor;
    private int mGlitterEffectMinColor;
    private Paint mGlitterEffectPaint;
    private FloatPropertyCompat<COUISeekBar> mGlitterEffectTransition;
    protected boolean mHasMotorVibrator;
    protected float mHeightBottomDeformedDownValue;
    protected float mHeightBottomDeformedUpValue;
    protected float mHeightTopDeformedDownValue;
    protected float mHeightTopDeformedUpValue;
    protected float mHorizontalPaddingScale;
    private int mIncrement;
    protected boolean mIsBumpingEdges;
    protected boolean mIsDragging;
    private boolean mIsPhysicsEnable;
    private boolean mIsStartFromMiddle;
    private boolean mIsSupportDeformation;
    protected float mLabelX;
    protected COUIDynamicAnimation.OnAnimationEndListener mLastEndClickListener;
    protected float mLastX;
    protected Object mLinearMotorVibrator;
    protected int mMax;
    private float mMaxBackgroundHeight;
    private float mMaxHeightDeformedValue;
    private int mMaxMovingDistance;
    private LinearGradient mMaxToMinLinearGradient;
    private int mMaxWidth;
    private float mMaxWidthDeformedValue;
    protected int mMin;
    private LinearGradient mMinToMaxLinearGradient;
    private int mMoveType;
    protected int mOldProgress;
    private OnDeformedListener mOnDeformedListener;
    private OnSeekBarChangeListener mOnSeekBarChangeListener;
    protected float mPaddingHorizontal;
    protected Paint mPaint;
    private NumberFormat mPercentFormat;
    private a3h mPhysicalAnimator;
    private float mPixPerProgress;
    protected int mProgress;
    protected int mProgressColor;
    ColorStateList mProgressColorStateList;
    protected float mProgressEnlargeScale;
    protected float mProgressHeight;
    protected Path mProgressPath;
    protected float mProgressRadius;
    protected RectF mProgressRect;
    protected float mProgressRoundCornerWeight;
    protected Interpolator mProgressScaleInterpolator;
    protected float mProgressScaleRadius;
    protected SmoothRoundCornerHelper mProgressSmoothRoundCornerHelper;
    private int mRealProgress;
    private int mRefreshStyle;
    protected float mScale;
    private final String mSeekBarRoleDescription;
    private int mSeekbarMinHeight;
    protected int mShadowColor;
    private boolean mShowGlitterEffect;
    protected boolean mShowProgress;
    protected boolean mShowThumb;
    private boolean mStartDragging;
    protected RectF mTempRect;
    private TextDrawable mTextDrawable;
    protected Interpolator mThumbAnimateInterpolator;
    protected int mThumbColor;
    ColorStateList mThumbColorStateList;
    protected float mThumbMaxRadius;
    protected float mThumbOutHeight;
    protected float mThumbOutRadius;
    protected float mThumbOutRoundCornerWeight;
    protected float mThumbPosition;
    protected float mThumbRadius;
    private COUISpringAnimation mThumbScaleAnim;
    private FloatPropertyCompat<COUISeekBar> mThumbScaleTransition;
    protected int mThumbShadowColor;
    protected float mThumbShadowOffsetY;
    protected int mThumbShadowRadiusSize;
    protected AnimatorSet mTouchAnimator;
    protected float mTouchDownX;
    protected ValueAnimator mTouchEnlargeAnimator;
    protected ValueAnimator mTouchReleaseAnimator;
    protected int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private ExecutorService mVibratorExecutor;
    protected float mWidthDeformedValue;
    protected static final Interpolator THUMB_ANIMATE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    protected static final Interpolator PROGRESS_SCALE_INTERPOLATOR = new COUIEaseInterpolator();

    /* loaded from: classes5.dex */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z);

        void onStartTrackingTouch(COUISeekBar cOUISeekBar);

        void onStopTrackingTouch(COUISeekBar cOUISeekBar);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.seekbar.COUISeekBar.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mSaveProgress;

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mSaveProgress);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mSaveProgress = parcel.readInt();
        }
    }

    /* loaded from: classes5.dex */
    public final class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothStyleType;

        public SmoothRoundCornerHelper(Path path) {
            COUISeekBar.this = r2;
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothStyleType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(path, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothStyleType() {
            return this.mSmoothStyleType;
        }
    }

    public COUISeekBar(Context context) {
        this(context, null);
    }

    private void attemptClaimDrag() {
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).requestDisallowInterceptTouchEvent(true);
        }
    }

    private boolean bottomDeformedChange() {
        if (!this.mIsSupportDeformation) {
            return false;
        }
        float heightBottomDeformedValue = getHeightBottomDeformedValue();
        if (this.mCurBottomDeformationValue == heightBottomDeformedValue) {
            return false;
        }
        this.mCurBottomDeformationValue = heightBottomDeformedValue;
        return true;
    }

    private float calculateDamping() {
        float f = this.mDamping;
        if (f != 0.0f) {
            return f;
        }
        return 1.0f;
    }

    private void calculateFlingDeformationValue(float f) {
        if (f > 1.0f) {
            this.mDeformationAnim.animateToFinalPosition((f - 1.0f) * 100000.0f);
        } else if (f < 0.0f) {
            this.mDeformationAnim.animateToFinalPosition(Math.abs(f) * 100000.0f);
        } else {
            resetDeformationValue();
        }
    }

    private void clearDeformationValue() {
        float f = this.mScale;
        if (f > 0.0f && f < 1.0f) {
            resetDeformationValue();
        }
    }

    private int computeGlitterEffectAlpha(float f) {
        return (int) Math.round((1.0d - Math.exp((-(Math.log(85.0d) / 360.0d)) * ((double) f))) * 255.0d);
    }

    public float computeValue(double d, float f) {
        return (float) ((1.0d - Math.exp(d * -11.5d)) * ((double) f));
    }

    private void drawProgress(Canvas canvas) {
        if (this.mShowProgress) {
            int smoothStyleType = this.mProgressSmoothRoundCornerHelper.getSmoothStyleType();
            if (smoothStyleType == 0) {
                this.mPaint.setColor(this.mProgressColor);
                if (this.mProgressRoundCornerWeight != 0.0f) {
                    OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                    RectF rectF = this.mProgressRect;
                    float f = this.mProgressHeight;
                    oplusCanvas.drawSmoothRoundRect(rectF, f / 2.0f, f / 2.0f, this.mPaint, this.mProgressRoundCornerWeight);
                    return;
                }
                RectF rectF2 = this.mProgressRect;
                float f2 = this.mProgressHeight;
                canvas.drawRoundRect(rectF2, f2 / 2.0f, f2 / 2.0f, this.mPaint);
            } else if (smoothStyleType != 1) {
                this.mPaint.setColor(this.mProgressColor);
                RectF rectF3 = this.mProgressRect;
                float f3 = this.mProgressHeight;
                canvas.drawRoundRect(rectF3, f3 / 2.0f, f3 / 2.0f, this.mPaint);
            } else {
                this.mProgressPath.reset();
                canvas.save();
                OplusPathAdapter pathAdapter = this.mProgressSmoothRoundCornerHelper.getPathAdapter();
                RectF rectF4 = this.mProgressRect;
                float f4 = this.mProgressHeight;
                pathAdapter.addSmoothRoundRect(rectF4, f4 / 2.0f, f4 / 2.0f, Path.Direction.CCW);
                canvas.clipPath(this.mProgressPath);
                canvas.drawColor(this.mProgressColor);
                canvas.restore();
            }
        }
    }

    private void drawThumb(Canvas canvas) {
        if (this.mShowThumb) {
            int seekBarCenterY = getSeekBarCenterY();
            float f = this.mThumbPosition;
            float f2 = this.mCurThumbRadius;
            float f3 = f - f2;
            float f4 = f + f2;
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.setStyle(Paint.Style.FILL);
                this.mPaint.setShadowLayer((float) this.mThumbShadowRadiusSize, 0.0f, this.mThumbShadowOffsetY, this.mThumbShadowColor);
            }
            this.mPaint.setColor(this.mThumbColor);
            float f5 = (float) seekBarCenterY;
            float f6 = this.mCurThumbRadius;
            canvas.drawRoundRect(f3, f5 - f6, f4, f5 + f6, f6, f6, this.mPaint);
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.clearShadowLayer();
            }
        }
    }

    private void ensureSize() {
        this.mCurBackgroundHeight = this.mBackgroundHeight;
        this.mCurThumbRadius = this.mThumbRadius;
        float f = this.mProgressHeight;
        this.mCurProgressRadius = f / 2.0f;
        this.mThumbOutRadius = f / 2.0f;
        this.mCurPaddingHorizontal = this.mPaddingHorizontal;
        COUILog.i(TAG, "COUISeekBar ensureSize : mPaddingHorizontal:" + this.mPaddingHorizontal + ",mBackgroundHeight:" + this.mBackgroundHeight + ",mBackgroundEnlargeScale" + this.mBackgroundEnlargeScale + ",mProgressHeight:" + this.mProgressHeight + ",mThumbRadius" + this.mThumbRadius);
        updateBehavior();
    }

    private void executeFlingGlitterEffectAnim(jn1 jn1, float f) {
        uan uan;
        c92 c92 = jn1.i;
        if (c92 != null) {
            uan = c92.e;
        } else {
            uan = new uan(0.0f, 0.0f);
        }
        float min = Math.min(uan.f10727a * an4.c, 8000.0f);
        if (this.mIsStartFromMiddle) {
            float f2 = this.mScale;
            if (f2 >= 1.0f && !this.mIsBumpingEdges && f < 1.0f) {
                startGlitterEffectAnim(min);
            } else if (f2 <= 0.0f && !this.mIsBumpingEdges && f > 0.0f) {
                startGlitterEffectAnim(min);
            }
        } else if (this.mScale >= 1.0f && !this.mIsBumpingEdges && f < 1.0f) {
            startGlitterEffectAnim(min);
        }
    }

    private void flingBehaviorAfterDeformationDrag() {
        if (this.mFlingValueHolder != null && this.mFlingBehavior != null && this.mIsSupportDeformation) {
            float f = this.mScale;
            float f2 = 0.0f;
            if (f > 1.0f || f < 0.0f) {
                int seekBarWidth = getSeekBarWidth();
                int i = this.mMax - this.mMin;
                if (i > 0) {
                    f2 = ((float) seekBarWidth) / ((float) i);
                }
                if (isLayoutRtl()) {
                    this.mFlingValueHolder.b((((float) this.mMax) - (getDeformationFlingScale() * ((float) i))) * f2);
                } else {
                    this.mFlingValueHolder.b(getDeformationFlingScale() * ((float) i) * f2);
                }
                this.mFlingBehavior.C();
            }
        }
    }

    private void flingBehaviorAfterEndDrag(float f) {
        float f2;
        if (this.mFlingValueHolder != null && this.mFlingBehavior != null) {
            int seekBarWidth = getSeekBarWidth();
            int i = this.mMax - this.mMin;
            if (i > 0) {
                f2 = ((float) seekBarWidth) / ((float) i);
            } else {
                f2 = 0.0f;
            }
            if (isLayoutRtl()) {
                if (this.mIsSupportDeformation) {
                    this.mFlingValueHolder.b((((float) this.mMax) - (getDeformationFlingScale() * ((float) i))) * f2);
                } else {
                    this.mFlingValueHolder.b(((float) ((this.mMax - this.mProgress) + this.mMin)) * f2);
                }
            } else if (this.mIsSupportDeformation) {
                this.mFlingValueHolder.b(getDeformationFlingScale() * ((float) i) * f2);
            } else {
                this.mFlingValueHolder.b(((float) (this.mProgress - this.mMin)) * f2);
            }
            this.mFlingBehavior.D(f);
        }
    }

    public String formatStateDescription(int i) {
        Locale locale = getResources().getConfiguration().getLocales().get(0);
        if (locale != null && !locale.equals(this.mCachedLocale)) {
            this.mCachedLocale = locale;
            this.mPercentFormat = NumberFormat.getPercentInstance(locale);
        }
        NumberFormat numberFormat = this.mPercentFormat;
        if (numberFormat != null) {
            return numberFormat.format((double) getPercent(i));
        }
        return Integer.toString(i);
    }

    public float getCurGlitterEffectValue() {
        return this.mCurGlitterEffectValue;
    }

    public float getCurThumbRadius() {
        return this.mCurThumbRadius;
    }

    private float getDeformationFlingScale() {
        float f = this.mScale;
        if (f > 1.0f) {
            return vp1.a(f, 1.0f, 5.0f, 1.0f);
        }
        if (f < 0.0f) {
            return f / 5.0f;
        }
        return f;
    }

    private ValueAnimator getEnlargeAnimator(long j, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ml2(this, 0));
        return valueAnimator;
    }

    @NonNull
    private f4l getFastMoveSpring() {
        if (this.mFastMoveSpring == null) {
            initFastMoveAnimation();
        }
        return this.mFastMoveSpring;
    }

    private float getHeightBottomDeformedValue() {
        float f;
        float f2;
        if (isLayoutRtl()) {
            f = this.mHeightBottomDeformedDownValue;
            f2 = this.mHeightBottomDeformedUpValue;
        } else {
            f = this.mHeightBottomDeformedUpValue;
            f2 = this.mHeightBottomDeformedDownValue;
        }
        return f - f2;
    }

    private float getHeightTopDeformedValue() {
        float f;
        float f2;
        if (isLayoutRtl()) {
            f = this.mHeightTopDeformedDownValue;
            f2 = this.mHeightTopDeformedUpValue;
        } else {
            f = this.mHeightTopDeformedUpValue;
            f2 = this.mHeightTopDeformedDownValue;
        }
        return f - f2;
    }

    private float getPercent(int i) {
        float min = (float) getMin();
        float f = (float) i;
        float max = ((float) getMax()) - min;
        if (max <= 0.0f) {
            return 0.0f;
        }
        return Math.max(0.0f, Math.min(1.0f, (f - min) / max));
    }

    private int getProgressLimit(int i) {
        int i2 = this.mMax;
        int i3 = this.mMin;
        int i4 = i2 - i3;
        return Math.max(i3 - i4, Math.min(i, i2 + i4));
    }

    private int getRealProgress(int i) {
        return Math.max(this.mMin, Math.min(i, this.mMax));
    }

    private float getRealScale(float f) {
        return Math.max(0.0f, Math.min(f, 1.0f));
    }

    private ValueAnimator getReleaseAnimator(long j, Interpolator interpolator) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(j);
        valueAnimator.setInterpolator(interpolator);
        valueAnimator.addUpdateListener(new ll2(this, 0));
        return valueAnimator;
    }

    public void heightDeformedChanged() {
        if (this.mOnDeformedListener != null) {
            boolean z = topDeformedChange();
            boolean bottomDeformedChange = bottomDeformedChange();
            if (z || bottomDeformedChange) {
                this.mOnDeformedListener.onHeightDeformedChanged(this.mCurTopDeformationValue, this.mCurBottomDeformationValue);
            }
        }
    }

    private void initAnim() {
        initEnlargeAnim();
        initThumbScaleAnim();
        initGlitterEffectAnim();
        initFlexibleFollowHandAnim();
        initClickAnim();
        initDeformationAnim();
    }

    private void initClickAnim() {
        if (this.mClickAnim == null) {
            FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(xj2.a(0.0f, 0.3f));
            this.mClickAnim = spring;
            spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBar.4
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUISeekBar.this.onClickAnimationUpdate(f);
                }
            });
        }
    }

    private void initDeformationAnim() {
        if (this.mDeformationAnim == null) {
            FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(xj2.a(0.0f, 0.1f));
            this.mDeformationAnim = spring;
            spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBar.5
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    float f3 = f / 100000.0f;
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    float f4 = cOUISeekBar.mScale;
                    if (f4 > 1.0f) {
                        double d = (double) f3;
                        cOUISeekBar.mHeightBottomDeformedUpValue = cOUISeekBar.computeValue(d, (float) cOUISeekBar.mMaxMovingDistance);
                        COUISeekBar cOUISeekBar2 = COUISeekBar.this;
                        cOUISeekBar2.mHeightTopDeformedUpValue = cOUISeekBar2.computeValue(d, COUISeekBar.this.mMaxHeightDeformedValue + ((float) cOUISeekBar2.mMaxMovingDistance));
                        COUISeekBar cOUISeekBar3 = COUISeekBar.this;
                        cOUISeekBar3.mWidthDeformedValue = cOUISeekBar3.computeValue(d, cOUISeekBar3.mMaxWidthDeformedValue);
                        COUISeekBar.this.heightDeformedChanged();
                        COUISeekBar.this.invalidate();
                    } else if (f4 < 0.0f) {
                        double d2 = (double) f3;
                        cOUISeekBar.mHeightTopDeformedDownValue = cOUISeekBar.computeValue(d2, (float) cOUISeekBar.mMaxMovingDistance);
                        COUISeekBar cOUISeekBar4 = COUISeekBar.this;
                        cOUISeekBar4.mHeightBottomDeformedDownValue = cOUISeekBar4.computeValue(d2, COUISeekBar.this.mMaxHeightDeformedValue + ((float) cOUISeekBar4.mMaxMovingDistance));
                        COUISeekBar cOUISeekBar5 = COUISeekBar.this;
                        cOUISeekBar5.mWidthDeformedValue = cOUISeekBar5.computeValue(d2, cOUISeekBar5.mMaxWidthDeformedValue);
                        COUISeekBar.this.heightDeformedChanged();
                        COUISeekBar.this.invalidate();
                    }
                }
            });
        }
    }

    private void initEnlargeAnim() {
        ValueAnimator valueAnimator = this.mTouchEnlargeAnimator;
        if (valueAnimator == null) {
            this.mTouchEnlargeAnimator = getEnlargeAnimator(183, PROGRESS_SCALE_INTERPOLATOR);
        } else {
            cancelAnim(valueAnimator);
        }
        setEnlargeAnimatorValues(this.mTouchEnlargeAnimator);
    }

    private void initFastMoveAnimation() {
        if (this.mFastMoveSpring == null) {
            f4l b = u4l.e().b();
            this.mFastMoveSpring = b;
            b.f(this.mFastMoveSpringConfig);
            this.mFastMoveSpring.a(new t4l() { // from class: com.coui.appcompat.seekbar.COUISeekBar.7
                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringUpdate(f4l f4l) {
                    if (((double) COUISeekBar.this.mFastMoveScaleOffsetX) != f4l.f) {
                        if (COUISeekBar.this.isEnabled()) {
                            COUISeekBar.this.mFastMoveScaleOffsetX = (float) f4l.c.f3991a;
                        } else {
                            COUISeekBar.this.mFastMoveScaleOffsetX = 0.0f;
                        }
                        COUISeekBar.this.invalidate();
                    }
                }

                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringActivate(f4l f4l) {
                }

                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringAtRest(f4l f4l) {
                }

                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringEndStateChange(f4l f4l) {
                }
            });
        }
    }

    private void initFlexibleFollowHandAnim() {
        if (this.mFlexibleFollowHandAnim == null) {
            FloatValueHolder floatValueHolder = new FloatValueHolder(0.0f);
            COUISpringAnimation spring = new COUISpringAnimation(floatValueHolder).setSpring(xj2.a(0.0f, 0.1f));
            this.mFlexibleFollowHandAnim = spring;
            spring.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBar.3
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    cOUISeekBar.mDrawProgressScale = f / 1000.0f;
                    cOUISeekBar.invalidate();
                }
            });
        }
    }

    private void initGlitterEffectAnim() {
        if (this.mGlitterEffectAnim == null) {
            this.mGlitterEffectAnim = new COUISpringAnimation(this, this.mGlitterEffectTransition);
            this.mGlitterEffectAnim.setSpring(xj2.a(0.0f, 0.6f));
        }
    }

    private void initOrResetVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    private void initPhysicsAnimator(Context context) {
        this.mPhysicalAnimator = new a3h(context);
        this.mFlingValueHolder = new n38();
        int seekBarWidth = getSeekBarWidth();
        COUILog.i(TAG, "COUISeekBar initPhysicsAnimator : setActiveFrame:" + seekBarWidth);
        w28 w28 = new w28((float) seekBarWidth);
        w28.t(this.mFlingValueHolder);
        w28.B(this.mFlingFrequency, this.mFlingDampingRatio);
        w28.l = null;
        w28.s();
        this.mFlingBehavior = w28;
        w28.v = this.mFlingLinearDamping;
        this.mPhysicalAnimator.c(w28);
        this.mPhysicalAnimator.a(this.mFlingBehavior, this);
        this.mPhysicalAnimator.b(this.mFlingBehavior, this);
    }

    private void initThumbScaleAnim() {
        if (this.mThumbScaleAnim == null) {
            this.mThumbScaleAnim = new COUISpringAnimation(this, this.mThumbScaleTransition);
            this.mThumbScaleAnim.setSpring(xj2.a(0.0f, 0.2f));
        }
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initView() {
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.seekbar.COUISeekBar.6
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
                accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, (float) COUISeekBar.this.getMin(), (float) COUISeekBar.this.getMax(), (float) COUISeekBar.this.getProgress()));
                accessibilityNodeInfoCompat.setRoleDescription(COUISeekBar.this.mSeekBarRoleDescription);
                COUISeekBar cOUISeekBar = COUISeekBar.this;
                accessibilityNodeInfoCompat.setStateDescription(cOUISeekBar.formatStateDescription(cOUISeekBar.getProgress()));
                if (COUISeekBar.this.isEnabled()) {
                    int progress = COUISeekBar.this.getProgress();
                    if (progress > COUISeekBar.this.getMin()) {
                        accessibilityNodeInfoCompat.addAction(8192);
                    }
                    if (progress < COUISeekBar.this.getMax()) {
                        accessibilityNodeInfoCompat.addAction(4096);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
                if (!COUISeekBar.this.isEnabled()) {
                    return false;
                }
                if (i == 4096) {
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    cOUISeekBar.setProgress(COUISeekBar.this.mIncrement + cOUISeekBar.getProgress(), false, true);
                    COUISeekBar cOUISeekBar2 = COUISeekBar.this;
                    cOUISeekBar2.announceForAccessibility(cOUISeekBar2.formatStateDescription(cOUISeekBar2.getProgress()));
                    return true;
                } else if (i != 8192) {
                    return super.performAccessibilityAction(view, i, bundle);
                } else {
                    COUISeekBar cOUISeekBar3 = COUISeekBar.this;
                    cOUISeekBar3.setProgress(cOUISeekBar3.getProgress() - COUISeekBar.this.mIncrement, false, true);
                    COUISeekBar cOUISeekBar4 = COUISeekBar.this;
                    cOUISeekBar4.announceForAccessibility(cOUISeekBar4.formatStateDescription(cOUISeekBar4.getProgress()));
                    return true;
                }
            }
        });
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setDither(true);
        TextPaint textPaint = new TextPaint(1);
        this.mGlitterEffectPaint = textPaint;
        textPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.mBackgroundSmoothRoundCornerHelper = new SmoothRoundCornerHelper(this.mBackgroundPath);
        this.mProgressSmoothRoundCornerHelper = new SmoothRoundCornerHelper(this.mProgressPath);
    }

    private void invalidateProgress(MotionEvent motionEvent) {
        float f;
        float x = motionEvent.getX();
        if (isLayoutRtl()) {
            f = (((((float) getWidth()) - x) - ((float) getEnd())) - this.mPaddingHorizontal) / ((float) getSeekBarWidth());
        } else {
            f = ((x - ((float) getStart())) - this.mPaddingHorizontal) / ((float) getSeekBarWidth());
        }
        setTouchScale(f, true);
        this.mFlexibleFollowHandAnim.animateToFinalPosition(this.mScale * 1000.0f);
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin())));
        int i = this.mProgress;
        int i2 = this.mRealProgress;
        setLocalProgress(progressLimit);
        if (i != this.mProgress) {
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, true);
            }
            if (i2 != this.mRealProgress) {
                performFeedback();
            }
        }
    }

    private boolean isDeformationFling() {
        a3h a3h;
        if (this.mIsSupportDeformation) {
            float f = this.mScale;
            if ((f > 1.0f || f < 0.0f) && (a3h = this.mPhysicalAnimator) != null && a3h.c) {
                return true;
            }
        }
        return false;
    }

    private boolean isMoveFollowHand() {
        if (this.mMoveType != 2) {
            return true;
        }
        return false;
    }

    private boolean isWithinThumbBounds(float f, float f2) {
        int seekBarCenterY = getSeekBarCenterY();
        float f3 = this.mThumbPosition;
        float f4 = this.mPaddingHorizontal;
        if (f >= f3 - f4 && f <= f3 + f4) {
            float f5 = (float) seekBarCenterY;
            if (f2 >= f5 - f4 && f2 <= f5 + f4) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ void lambda$getEnlargeAnimator$0(ValueAnimator valueAnimator) {
        getCurAnimatorValues(valueAnimator);
        invalidate();
    }

    public /* synthetic */ void lambda$getReleaseAnimator$1(ValueAnimator valueAnimator) {
        getCurAnimatorValues(valueAnimator);
        invalidate();
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public void setCurGlitterEffectValue(float f) {
        this.mCurGlitterEffectValue = f;
        this.mCurGlitterEffectAlpha = computeGlitterEffectAlpha(f);
        invalidate();
    }

    public void setCurThumbRadius(float f) {
        this.mCurThumbRadius = f;
        invalidate();
    }

    private void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = kw5.a(f, 1.0f, 5.0f, 1.0f);
        } else if (f < 0.0f) {
            f *= 5.0f;
        }
        float max = Math.max(-1.0f, Math.min(f, 2.0f));
        this.mScale = max;
        this.mDrawProgressScale = max;
    }

    private void setFlingScale(float f) {
        if (this.mIsSupportDeformation) {
            calculateFlingDeformationValue(f);
            setDeformationScale(f);
            if (this.mOnDeformedListener != null) {
                DeformedValueBean deformedValueBean = new DeformedValueBean(this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue, this.mProgress);
                deformedValueBean.setScale(this.mScale);
                deformedValueBean.setDrawProgressScale(this.mDrawProgressScale);
                this.mOnDeformedListener.onScaleChanged(deformedValueBean);
                return;
            }
            return;
        }
        float max = Math.max(0.0f, Math.min(f, 1.0f));
        this.mScale = max;
        this.mDrawProgressScale = max;
    }

    private void setMaxToMinLinearGradient() {
        if (this.mMaxToMinLinearGradient == null) {
            RectF rectF = this.mProgressRect;
            this.mMaxToMinLinearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.mGlitterEffectMaxColor, this.mGlitterEffectMinColor, Shader.TileMode.CLAMP);
        }
        this.mGlitterEffectPaint.setShader(this.mMaxToMinLinearGradient);
    }

    private void setMinToMaxLinearGradient() {
        if (this.mMinToMaxLinearGradient == null) {
            RectF rectF = this.mProgressRect;
            this.mMinToMaxLinearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, this.mGlitterEffectMinColor, this.mGlitterEffectMaxColor, Shader.TileMode.CLAMP);
        }
        this.mGlitterEffectPaint.setShader(this.mMinToMaxLinearGradient);
    }

    @SuppressLint({"RestrictedApi"})
    private void setValueForLabel(TextDrawable textDrawable, String str) {
        textDrawable.setText(str);
        if (isLayoutRtl()) {
            int start = getStart();
            textDrawable.setBounds(start, 0 - textDrawable.getIntrinsicHeight(), textDrawable.getIntrinsicWidth() + start, 0);
        } else {
            int width = getWidth() - getEnd();
            textDrawable.setBounds(width, 0 - textDrawable.getIntrinsicHeight(), width - textDrawable.getIntrinsicWidth(), 0);
        }
        Rect rect = new Rect(textDrawable.getBounds());
        DescendantOffsetUtil.offsetDescendantRect(ViewUtil.getContentView(this), this, rect);
        textDrawable.setBounds(rect);
        ViewUtil.getContentViewOverlay(this).add(textDrawable);
    }

    private void startFastMoveAnimation(float f) {
        f4l fastMoveSpring = getFastMoveSpring();
        if (fastMoveSpring.c.f3991a == fastMoveSpring.f) {
            int i = this.mMax - this.mMin;
            if (f >= 95.0f) {
                float f2 = (float) this.mProgress;
                float f3 = (float) i;
                if (f2 <= MAX_FAST_MOVE_PERCENT * f3 && f2 >= f3 * 0.05f) {
                    fastMoveSpring.e(1.0d);
                }
            } else if (f <= -95.0f) {
                float f4 = (float) this.mProgress;
                float f5 = (float) i;
                if (f4 <= MAX_FAST_MOVE_PERCENT * f5 && f4 >= f5 * 0.05f) {
                    fastMoveSpring.e(-1.0d);
                }
            } else {
                fastMoveSpring.e(0.0d);
            }
        }
    }

    private void startGlitterEffectAnim(float f) {
        this.mIsBumpingEdges = true;
        this.mGlitterEffectAnim.setStartValue(this.mCurGlitterEffectValue);
        this.mGlitterEffectAnim.animateToFinalPosition(0.0f);
        this.mGlitterEffectAnim.setStartVelocity(Math.abs(f));
    }

    private void stopDeformationFling() {
        if (isDeformationFling()) {
            stopPhysicsMove();
        }
    }

    private boolean topDeformedChange() {
        if (!this.mIsSupportDeformation) {
            return false;
        }
        float heightTopDeformedValue = getHeightTopDeformedValue();
        if (this.mCurTopDeformationValue == heightTopDeformedValue) {
            return false;
        }
        this.mCurTopDeformationValue = heightTopDeformedValue;
        return true;
    }

    private void trackTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float f = x - this.mLastX;
        int i = this.mMax - this.mMin;
        if (isLayoutRtl()) {
            f = -f;
        }
        float f2 = (float) i;
        setTouchScale(((f * calculateDamping()) / ((float) getSeekBarWidth())) + (((float) this.mProgress) / f2), false);
        executeTouchGlitterEffectAnim();
        this.mFlexibleFollowHandAnim.animateToFinalPosition(this.mScale * 1000.0f);
        int progressLimit = getProgressLimit(Math.round((this.mScale * f2) + ((float) getMin())));
        int i2 = this.mProgress;
        int i3 = this.mRealProgress;
        setLocalProgress(progressLimit);
        if (i2 != this.mProgress) {
            this.mLastX = x;
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, true);
            }
            if (i3 != this.mRealProgress) {
                performFeedback();
            }
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(100);
            startFastMoveAnimation(this.mVelocityTracker.getXVelocity());
        }
    }

    private void trackTouchEventByFinger(MotionEvent motionEvent) {
        int i;
        float f;
        int round = Math.round(((motionEvent.getX() - this.mLastX) * calculateDamping()) + this.mLastX);
        if (isLayoutRtl()) {
            f = ((float) ((getWidth() - round) - getEnd())) - this.mPaddingHorizontal;
            i = getSeekBarWidth();
        } else {
            f = ((float) (round - getStart())) - this.mPaddingHorizontal;
            i = getSeekBarWidth();
        }
        setTouchScale(f / ((float) i), false);
        executeTouchGlitterEffectAnim();
        this.mFlexibleFollowHandAnim.animateToFinalPosition(this.mScale * 1000.0f);
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin())));
        int i2 = this.mProgress;
        int i3 = this.mRealProgress;
        setLocalProgress(progressLimit);
        if (i2 != this.mProgress) {
            this.mLastX = (float) round;
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, true);
            }
            if (i3 != this.mRealProgress) {
                performFeedback();
            }
        }
    }

    private void updateBehavior() {
        if (this.mIsPhysicsEnable && this.mPhysicalAnimator != null && this.mFlingBehavior != null) {
            int seekBarWidth = getSeekBarWidth();
            COUILog.i(TAG, "COUISeekBar updateBehavior : setActiveFrame:" + seekBarWidth);
            w28 w28 = this.mFlingBehavior;
            float f = (float) seekBarWidth;
            w28.getClass();
            w28.A(new RectF(0.0f, 0.0f, f, f));
        }
    }

    private void updatePixPerProgress() {
        float f;
        int seekBarWidth = getSeekBarWidth();
        int i = this.mMax - this.mMin;
        if (i > 0) {
            f = ((float) seekBarWidth) / ((float) i);
        } else {
            f = 0.0f;
        }
        this.mPixPerProgress = f;
    }

    private void updateScale() {
        float f;
        int i = this.mMax;
        int i2 = this.mMin;
        int i3 = i - i2;
        if (i3 > 0) {
            f = ((float) (this.mProgress - i2)) / ((float) i3);
        } else {
            f = 0.0f;
        }
        this.mScale = f;
        this.mDrawProgressScale = f;
    }

    public void animForClick(float f) {
        float f2;
        float f3 = this.mProgressHeight;
        float seekBarWidth = ((f3 / 2.0f) * 2.0f) + ((float) getSeekBarWidth());
        float f4 = this.mPaddingHorizontal - (f3 / 2.0f);
        if (isLayoutRtl()) {
            f2 = (((((float) getWidth()) - f) - ((float) getStart())) - f4) / seekBarWidth;
        } else {
            f2 = ((f - ((float) getStart())) - f4) / seekBarWidth;
        }
        clearDeformationValue();
        startTransitionAnim(getProgressLimit(Math.round((f2 * ((float) (getMax() - getMin()))) + ((float) getMin()))), true);
    }

    public void calculateTouchDeformationValue() {
        float f = this.mScale;
        if (f > 1.0f) {
            this.mDeformationAnim.animateToFinalPosition(((f - 1.0f) / 5.0f) * 100000.0f);
        } else if (f < 0.0f) {
            this.mDeformationAnim.animateToFinalPosition((Math.abs(f) / 5.0f) * 100000.0f);
        }
    }

    public void cancelAnim(ValueAnimator valueAnimator) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    public void checkThumbPosChange(int i) {
        checkThumbPosChange(i, true, true);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        setBackgroundRect();
        setProgressRect();
        super.draw(canvas);
    }

    public void drawActiveTrack(Canvas canvas, float f) {
        drawProgress(canvas);
        drawGlitterEffect(canvas);
        drawThumb(canvas);
    }

    public void drawGlitterEffect(Canvas canvas) {
        if (this.mShowGlitterEffect) {
            if (this.mIsStartFromMiddle) {
                if (isLayoutRtl()) {
                    float f = this.mScale;
                    if (f >= 1.0f) {
                        setMaxToMinLinearGradient();
                    } else if (f <= 0.0f) {
                        setMinToMaxLinearGradient();
                    }
                } else {
                    float f2 = this.mScale;
                    if (f2 >= 1.0f) {
                        setMinToMaxLinearGradient();
                    } else if (f2 <= 0.0f) {
                        setMaxToMinLinearGradient();
                    }
                }
            } else if (isLayoutRtl()) {
                if (this.mScale >= 1.0f) {
                    setMaxToMinLinearGradient();
                }
            } else if (this.mScale >= 1.0f) {
                setMinToMaxLinearGradient();
            }
            this.mGlitterEffectPaint.setAlpha(this.mCurGlitterEffectAlpha);
            RectF rectF = this.mProgressRect;
            float f3 = this.mProgressHeight;
            canvas.drawRoundRect(rectF, f3 / 2.0f, f3 / 2.0f, this.mGlitterEffectPaint);
        }
    }

    public void drawInactiveTrack(Canvas canvas) {
        int smoothStyleType = this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType();
        if (smoothStyleType == 0) {
            this.mPaint.setColor(this.mBackgroundColor);
            if (this.mBackgroundRoundCornerWeight != 0.0f) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF = this.mBackgroundRect;
                float f = this.mCurBackgroundHeight;
                oplusCanvas.drawSmoothRoundRect(rectF, f / 2.0f, f / 2.0f, this.mPaint, this.mBackgroundRoundCornerWeight);
                return;
            }
            RectF rectF2 = this.mBackgroundRect;
            float f2 = this.mCurBackgroundHeight;
            canvas.drawRoundRect(rectF2, f2 / 2.0f, f2 / 2.0f, this.mPaint);
        } else if (smoothStyleType != 1) {
            this.mPaint.setColor(this.mBackgroundColor);
            RectF rectF3 = this.mBackgroundRect;
            float f3 = this.mCurBackgroundHeight;
            canvas.drawRoundRect(rectF3, f3 / 2.0f, f3 / 2.0f, this.mPaint);
        } else {
            this.mBackgroundPath.reset();
            canvas.save();
            OplusPathAdapter pathAdapter = this.mBackgroundSmoothRoundCornerHelper.getPathAdapter();
            RectF rectF4 = this.mBackgroundRect;
            float f4 = this.mCurBackgroundHeight;
            pathAdapter.addSmoothRoundRect(rectF4, f4 / 2.0f, f4 / 2.0f, Path.Direction.CCW);
            canvas.clipPath(this.mBackgroundPath);
            canvas.drawColor(this.mBackgroundColor);
            canvas.restore();
        }
    }

    public void ensureLabelsAdded(String str) {
        setValueForLabel(this.mTextDrawable, str);
    }

    @SuppressLint({"RestrictedApi"})
    public void ensureLabelsRemoved() {
        if (ViewUtil.getContentViewOverlay(this) != null) {
            ViewUtil.getContentViewOverlay(this).remove(this.mTextDrawable);
        }
    }

    public void executeThumbScaleAnim(MotionEvent motionEvent) {
        if (this.mShowThumb && isWithinThumbBounds(motionEvent.getX(), motionEvent.getY())) {
            this.mThumbScaleAnim.setStartValue(this.mCurThumbRadius);
            this.mThumbScaleAnim.animateToFinalPosition(this.mThumbMaxRadius);
        }
    }

    public void executeTouchGlitterEffectAnim() {
        this.mVelocityTracker.computeCurrentVelocity(1000, 8000.0f);
        float xVelocity = this.mVelocityTracker.getXVelocity();
        if (this.mIsStartFromMiddle) {
            if (isLayoutRtl()) {
                float f = this.mScale;
                if (f <= 0.0f && !this.mIsBumpingEdges && xVelocity > 0.0f) {
                    startGlitterEffectAnim(xVelocity);
                } else if (f >= 1.0f && !this.mIsBumpingEdges && xVelocity < 0.0f) {
                    startGlitterEffectAnim(xVelocity);
                }
            } else {
                float f2 = this.mScale;
                if (f2 <= 0.0f && !this.mIsBumpingEdges && xVelocity < 0.0f) {
                    startGlitterEffectAnim(xVelocity);
                } else if (f2 >= 1.0f && !this.mIsBumpingEdges && xVelocity > 0.0f) {
                    startGlitterEffectAnim(xVelocity);
                }
            }
        } else if (isLayoutRtl()) {
            if (this.mScale >= 1.0f && !this.mIsBumpingEdges && xVelocity < 0.0f) {
                startGlitterEffectAnim(xVelocity);
            }
        } else if (this.mScale >= 1.0f && !this.mIsBumpingEdges && xVelocity > 0.0f) {
            startGlitterEffectAnim(xVelocity);
        }
    }

    public int getColor(View view, ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            return i;
        }
        return colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public void getCurAnimatorValues(ValueAnimator valueAnimator) {
        this.mCurBackgroundHeight = ((Float) valueAnimator.getAnimatedValue("backgroundHeight")).floatValue();
    }

    public int getEnd() {
        return getPaddingEnd();
    }

    public int getLabelHeight() {
        return this.mTextDrawable.getIntrinsicHeight();
    }

    @Override // android.widget.ProgressBar
    public int getMax() {
        return this.mMax;
    }

    @Override // android.widget.ProgressBar
    public int getMin() {
        return this.mMin;
    }

    public float getMoveDamping() {
        return this.mDamping;
    }

    public int getMoveType() {
        return this.mMoveType;
    }

    @Deprecated
    public int getNormalSeekBarWidth() {
        return getSeekBarWidth();
    }

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.mRealProgress;
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarWidth() {
        return (int) (((float) ((getWidth() - getStart()) - getEnd())) - (this.mPaddingHorizontal * 2.0f));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public void handleMotionEventDown(MotionEvent motionEvent) {
        this.mTouchDownX = motionEvent.getX();
        this.mLastX = motionEvent.getX();
        this.mIsBumpingEdges = false;
        executeThumbScaleAnim(motionEvent);
    }

    public void handleMotionEventMove(MotionEvent motionEvent) {
        float f;
        float seekBarWidth = (float) getSeekBarWidth();
        int i = this.mMax;
        int i2 = this.mMin;
        int i3 = i - i2;
        if (i3 > 0) {
            f = (((float) this.mProgress) * seekBarWidth) / ((float) i3);
        } else {
            f = 0.0f;
        }
        float f2 = f + ((float) i2);
        if (this.mIsStartFromMiddle && Float.compare(f2, seekBarWidth / 2.0f) == 0 && Math.abs(motionEvent.getX() - this.mLastX) < 20.0f) {
            return;
        }
        if (this.mIsDragging && this.mStartDragging) {
            int i4 = this.mMoveType;
            if (i4 != 0) {
                if (i4 == 1) {
                    trackTouchEventByFinger(motionEvent);
                    return;
                } else if (i4 != 2) {
                    return;
                }
            }
            trackTouchEvent(motionEvent);
        } else if (isToucheInSeekBar(motionEvent)) {
            float x = motionEvent.getX();
            if (Math.abs(x - this.mTouchDownX) > ((float) this.mTouchSlop)) {
                COUILog.i(TAG, "start drag mScale = " + this.mScale);
                this.mClickAnim.cancel();
                stopDeformationFling();
                startDrag();
                touchAnim();
                this.mLastX = x;
                this.mFlexibleFollowHandAnim.setStartValue(this.mScale * 1000.0f);
                if (isMoveFollowHand()) {
                    invalidateProgress(motionEvent);
                }
            }
        }
    }

    public void handleMotionEventUp(MotionEvent motionEvent) {
        OnSeekBarChangeListener onSeekBarChangeListener;
        releaseThumbScaleAnim();
        getFastMoveSpring().e(0.0d);
        if (this.mIsDragging) {
            this.mIsDragging = false;
            this.mStartDragging = false;
            COUILog.i(TAG, "handleMotionEventUp mFlingVelocity = " + this.mFlingVelocity);
            if (!this.mIsPhysicsEnable || Math.abs(this.mFlingVelocity) < 100.0f) {
                float f = this.mScale;
                if (f >= 0.0f && f <= 1.0f && (onSeekBarChangeListener = this.mOnSeekBarChangeListener) != null) {
                    onSeekBarChangeListener.onStopTrackingTouch(this);
                }
                flingBehaviorAfterDeformationDrag();
            } else {
                flingBehaviorAfterEndDrag(this.mFlingVelocity);
            }
            setPressed(false);
            releaseAnim();
        } else if (isEnabled() && touchInSeekBar(motionEvent, this) && isMoveFollowHand()) {
            stopDeformationFling();
            animForClick(motionEvent.getX());
        }
    }

    public boolean isLayoutRtl() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public boolean isToucheInSeekBar(MotionEvent motionEvent) {
        return touchInSeekBar(motionEvent, this);
    }

    public void onAnimationCancel(jn1 jn1) {
        onStopTrackingTouch(true);
    }

    @Override // com.oplus.aiunit.vision.yx0
    public void onAnimationEnd(jn1 jn1) {
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    @Override // com.oplus.aiunit.vision.qy0
    public void onAnimationUpdate(jn1 jn1) {
        float f;
        float f2 = this.mScale;
        Float h = jn1.h();
        if (h != null) {
            float floatValue = h.floatValue();
            float seekBarWidth = (float) getSeekBarWidth();
            if (isLayoutRtl()) {
                f = (seekBarWidth - floatValue) / seekBarWidth;
            } else {
                f = floatValue / seekBarWidth;
            }
            setFlingScale(f);
            executeFlingGlitterEffectAnim(jn1, f2);
            setLocalProgress(getProgressLimit(Math.round(((float) (this.mMax - this.mMin)) * this.mScale) + this.mMin));
            invalidate();
            if (((float) this.mProgress) != ((float) this.mProgress)) {
                this.mLastX = floatValue + ((float) getStart());
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, true);
                }
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        VibrateUtils.registerHapticObserver(getContext());
    }

    public void onClickAnimationUpdate(float f) {
        float f2 = this.mPixPerProgress;
        float f3 = 0.0f;
        if (f2 > 0.0f) {
            setLocalProgress((int) (f / f2));
            if (getSeekBarWidth() > 0) {
                f3 = (f - (((float) this.mMin) * this.mPixPerProgress)) / ((float) getSeekBarWidth());
            }
            this.mScale = f3;
            this.mDrawProgressScale = f3;
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopPhysicsMove();
        VibrateUtils.unRegisterHapticObserver();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onDraw(Canvas canvas) {
        drawInactiveTrack(canvas);
        drawActiveTrack(canvas, (float) getSeekBarWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int paddingBottom = getPaddingBottom() + getPaddingTop() + this.mSeekbarMinHeight;
        if (1073741824 != mode || size < paddingBottom) {
            size = paddingBottom;
        }
        int i3 = this.mMaxWidth;
        if (i3 > 0 && size2 > i3) {
            size2 = i3;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            setProgress(savedState.mSaveProgress);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mSaveProgress = this.mProgress;
        return savedState;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mMaxToMinLinearGradient = null;
        this.mMinToMaxLinearGradient = null;
        this.mStartDragging = false;
        stopPhysicsMove();
        updateBehavior();
        updatePixPerProgress();
    }

    public void onStartTrackingTouch() {
        onStartTrackingTouch(true);
    }

    public void onStopTrackingTouch() {
        onStopTrackingTouch(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        if (r0 != 3) goto L_0x009b;
     */
    @Override // android.widget.AbsSeekBar, android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            r1 = 3
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L_0x001b
            int r0 = r5.getAction()
            if (r0 == r3) goto L_0x0017
            int r0 = r5.getAction()
            if (r0 != r1) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            return r2
        L_0x0017:
            r4.handleMotionEventUp(r5)
            return r3
        L_0x001b:
            int r0 = r5.getAction()
            if (r0 == 0) goto L_0x0074
            if (r0 == r3) goto L_0x003b
            r2 = 2
            if (r0 == r2) goto L_0x0029
            if (r0 == r1) goto L_0x003b
            goto L_0x009b
        L_0x0029:
            r4.resetBumpingEdges()
            r4.clearDeformationValue()
            r4.initVelocityTrackerIfNotExists()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r0.addMovement(r5)
            r4.handleMotionEventMove(r5)
            goto L_0x009b
        L_0x003b:
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r0 = r4.mClickAnim
            r0.cancel()
            com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation r0 = r4.mFlexibleFollowHandAnim
            r0.cancel()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            if (r0 == 0) goto L_0x006d
            r1 = 1000(0x3e8, float:1.401E-42)
            r2 = 1174011904(0x45fa0000, float:8000.0)
            r0.computeCurrentVelocity(r1, r2)
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            float r0 = r0.getXVelocity()
            r4.mFlingVelocity = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onTouchEvent ACTION_UP mFlingVelocity = "
            r0.<init>(r1)
            float r1 = r4.mFlingVelocity
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "COUISeekBar"
            com.coui.appcompat.log.COUILog.i(r1, r0)
        L_0x006d:
            r4.recycleVelocityTracker()
            r4.handleMotionEventUp(r5)
            goto L_0x009b
        L_0x0074:
            boolean r0 = r4.isDeformationFling()
            if (r0 != 0) goto L_0x007d
            r4.stopPhysicsMove()
        L_0x007d:
            boolean r0 = r4.mIsPhysicsEnable
            if (r0 == 0) goto L_0x008c
            com.oplus.aiunit.vision.a3h r0 = r4.mPhysicalAnimator
            if (r0 != 0) goto L_0x008c
            android.content.Context r0 = r4.getContext()
            r4.initPhysicsAnimator(r0)
        L_0x008c:
            r4.initOrResetVelocityTracker()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r0.addMovement(r5)
            r4.mIsDragging = r2
            r4.mStartDragging = r2
            r4.handleMotionEventDown(r5)
        L_0x009b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUISeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean performAdaptiveFeedback() {
        boolean z;
        if (this.mLinearMotorVibrator == null) {
            LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(getContext());
            this.mLinearMotorVibrator = linearMotorVibrator;
            if (linearMotorVibrator != null) {
                z = true;
            } else {
                z = false;
            }
            this.mHasMotorVibrator = z;
        }
        if (this.mLinearMotorVibrator == null) {
            return false;
        }
        if (this.mRealProgress == getMax() || this.mRealProgress == getMin()) {
            LinearmotorVibrator linearmotorVibrator = (LinearmotorVibrator) this.mLinearMotorVibrator;
            int i = this.mRealProgress;
            int i2 = this.mMin;
            VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator, VibrateUtils.TYPE_STEPABLE_EDGE, i - i2, this.mMax - i2, 800, 1200);
        } else {
            if (this.mVibratorExecutor == null) {
                this.mVibratorExecutor = Executors.newSingleThreadExecutor();
            }
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUISeekBar.10
                @Override // java.lang.Runnable
                public void run() {
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    if (cOUISeekBar.mIsDragging) {
                        LinearmotorVibrator linearmotorVibrator2 = (LinearmotorVibrator) cOUISeekBar.mLinearMotorVibrator;
                        int i3 = cOUISeekBar.mProgress;
                        int i4 = cOUISeekBar.mMin;
                        VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator2, VibrateUtils.TYPE_STEPABLE_REGULATE, i3 - i4, cOUISeekBar.mMax - i4, 200, 2000);
                    }
                }
            });
        }
        return true;
    }

    public void performFeedback() {
        if (this.mEnableVibrator) {
            if (this.mHasMotorVibrator && this.mEnableAdaptiveVibrator && performAdaptiveFeedback()) {
                return;
            }
            if (this.mRealProgress == getMax() || this.mRealProgress == getMin()) {
                performHapticFeedback(306, 0);
                return;
            }
            if (this.mVibratorExecutor == null) {
                this.mVibratorExecutor = Executors.newSingleThreadExecutor();
            }
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUISeekBar.9
                @Override // java.lang.Runnable
                public void run() {
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    if (cOUISeekBar.mIsDragging) {
                        cOUISeekBar.performHapticFeedback(305, 0);
                    }
                }
            });
        }
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
        TypedArray typedArray = null;
        if (TextUtils.equals(resourceTypeName, "attr")) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISeekBar, this.mRefreshStyle, 0);
        } else if (TextUtils.equals(resourceTypeName, TtmlNode.TAG_STYLE)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUISeekBar, 0, this.mRefreshStyle);
        }
        if (typedArray != null) {
            ColorStateList colorStateList = typedArray.getColorStateList(R$styleable.COUISeekBar_couiSeekBarProgressColor);
            if (colorStateList == null) {
                colorStateList = COUIStateListUtil.createColorStateList(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorContainerTheme, 0), COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDisable));
            }
            this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_selector));
            this.mBackgroundColor = getColor(this, typedArray.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_selector));
            this.mThumbColor = getColor(this, typedArray.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_selector));
            this.mThumbShadowColor = typedArray.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_shadow_color));
            invalidate();
            typedArray.recycle();
        }
    }

    public void releaseAnim() {
        cancelAnim(this.mTouchEnlargeAnimator);
        ValueAnimator valueAnimator = this.mTouchReleaseAnimator;
        if (valueAnimator == null) {
            this.mTouchReleaseAnimator = getReleaseAnimator(183, PROGRESS_SCALE_INTERPOLATOR);
        } else {
            cancelAnim(valueAnimator);
        }
        setReleaseAnimatorValues(this.mTouchReleaseAnimator);
        this.mTouchReleaseAnimator.start();
    }

    public void releaseThumbScaleAnim() {
        if (this.mShowThumb) {
            float f = this.mCurThumbRadius;
            if (f != this.mThumbRadius) {
                this.mThumbScaleAnim.setStartValue(f);
                this.mThumbScaleAnim.animateToFinalPosition(this.mThumbRadius);
            }
        }
    }

    public void resetBumpingEdges() {
        if (this.mIsStartFromMiddle) {
            float f = this.mScale;
            if (f < 1.0f && f > 0.0f) {
                this.mIsBumpingEdges = false;
            }
        } else if (this.mScale < 1.0f) {
            this.mIsBumpingEdges = false;
        }
    }

    public void resetDeformationValue() {
        if (this.mIsSupportDeformation) {
            this.mHeightTopDeformedUpValue = 0.0f;
            this.mHeightBottomDeformedUpValue = 0.0f;
            this.mWidthDeformedValue = 0.0f;
            this.mHeightTopDeformedDownValue = 0.0f;
            this.mHeightBottomDeformedDownValue = 0.0f;
            heightDeformedChanged();
        }
    }

    public void setBackgroundRect() {
        int seekBarCenterY = getSeekBarCenterY();
        float start = (((float) getStart()) + this.mPaddingHorizontal) - (this.mCurBackgroundHeight / 2.0f);
        float width = (this.mCurBackgroundHeight / 2.0f) + (((float) (getWidth() - getEnd())) - this.mPaddingHorizontal);
        if (isLayoutRtl()) {
            RectF rectF = this.mBackgroundRect;
            float f = (start - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue;
            float f2 = (float) seekBarCenterY;
            float f3 = this.mCurBackgroundHeight;
            float f4 = this.mWidthDeformedValue;
            rectF.set(f, f2 - ((f3 / 2.0f) - f4), (width - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue, ((f3 / 2.0f) - f4) + f2);
            return;
        }
        RectF rectF2 = this.mBackgroundRect;
        float f5 = (start - this.mHeightBottomDeformedDownValue) + this.mHeightBottomDeformedUpValue;
        float f6 = (float) seekBarCenterY;
        float f7 = this.mCurBackgroundHeight;
        float f8 = this.mWidthDeformedValue;
        rectF2.set(f5, f6 - ((f7 / 2.0f) - f8), (width + this.mHeightTopDeformedUpValue) - this.mHeightTopDeformedDownValue, ((f7 / 2.0f) - f8) + f6);
    }

    public void setBackgroundRoundCornerWeight(float f) {
        this.mBackgroundRoundCornerWeight = f;
        invalidate();
    }

    public void setDeformedListener(OnDeformedListener onDeformedListener) {
        this.mOnDeformedListener = onDeformedListener;
    }

    public void setDeformedParams(DeformedValueBean deformedValueBean) {
        this.mScale = deformedValueBean.getScale();
        this.mDrawProgressScale = deformedValueBean.getDrawProgressScale();
        this.mProgress = deformedValueBean.getProgress();
        this.mHeightBottomDeformedUpValue = deformedValueBean.getHeightBottomDeformedUpValue();
        this.mHeightTopDeformedUpValue = deformedValueBean.getHeightTopDeformedUpValue();
        this.mWidthDeformedValue = deformedValueBean.getWidthDeformedValue();
        this.mHeightBottomDeformedDownValue = deformedValueBean.getHeightBottomDeformedDownValue();
        this.mHeightTopDeformedDownValue = deformedValueBean.getHeightTopDeformedDownValue();
        invalidate();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        this.mEnableAdaptiveVibrator = z;
    }

    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mProgressColor = getColor(this, this.mProgressColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_selector));
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_selector));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_selector));
    }

    public void setEnlargeAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("backgroundHeight", this.mBackgroundHeight, this.mMaxBackgroundHeight));
    }

    public void setFlingLinearDamping(float f) {
        w28 w28;
        if (this.mIsPhysicsEnable) {
            this.mFlingLinearDamping = f;
            if (this.mPhysicalAnimator != null && (w28 = this.mFlingBehavior) != null) {
                w28.v = f;
            }
        }
    }

    public void setFlingProperty(float f, float f2) {
        w28 w28;
        if (this.mIsPhysicsEnable) {
            this.mFlingFrequency = f;
            this.mFlingDampingRatio = f2;
            if (this.mPhysicalAnimator != null && (w28 = this.mFlingBehavior) != null) {
                w28.B(f, f2);
            }
        }
    }

    public void setIncrement(int i) {
        this.mIncrement = Math.abs(i);
    }

    public void setLocalMax(int i) {
        this.mMax = i;
        updatePixPerProgress();
        updateScale();
        super.setMax(i);
    }

    public void setLocalMin(int i) {
        this.mMin = i;
        updatePixPerProgress();
        updateScale();
        super.setMin(i);
    }

    public void setLocalProgress(int i) {
        this.mProgress = i;
        this.mRealProgress = getRealProgress(i);
        super.setProgress(i);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (i < getMin()) {
            int min = getMin();
            gb5.a(be8.a("setMax : the input params is lower than min. (inputMax:", i, ",mMin:"), this.mMin, ")", TAG);
            i = min;
        }
        if (i != this.mMax) {
            setLocalMax(i);
            if (this.mProgress > i) {
                setProgress(i);
            }
        }
        invalidate();
    }

    public void setMaxHeightDeformed(float f) {
        this.mMaxHeightDeformedValue = f;
    }

    public void setMaxMovingDistance(int i) {
        this.mMaxMovingDistance = i;
    }

    public void setMaxWidthDeformed(float f) {
        this.mMaxWidthDeformedValue = f;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMin(int i) {
        int i2;
        if (i < 0) {
            i2 = 0;
        } else {
            i2 = i;
        }
        if (i > getMax()) {
            i2 = getMax();
            gb5.a(be8.a("setMin : the input params is greater than max. (inputMin:", i, ",mMax:"), this.mMax, ")", TAG);
        }
        if (i2 != this.mMin) {
            setLocalMin(i2);
            if (this.mProgress < i2) {
                setProgress(i2);
            }
        }
        invalidate();
    }

    public void setMoveDamping(float f) {
        this.mDamping = f;
    }

    public void setMoveType(int i) {
        this.mMoveType = i;
    }

    public void setOnSeekBarChangeListener(OnSeekBarChangeListener onSeekBarChangeListener) {
        this.mOnSeekBarChangeListener = onSeekBarChangeListener;
    }

    public void setPhysicalEnabled(boolean z) {
        if (z != this.mIsPhysicsEnable) {
            if (z) {
                this.mIsPhysicsEnable = true;
                updateBehavior();
                return;
            }
            stopPhysicsMove();
            this.mIsPhysicsEnable = false;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        setProgress(i, false);
    }

    public void setProgressColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mProgressColorStateList = colorStateList;
            this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_selector));
            invalidate();
        }
    }

    public void setProgressRect() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float seekBarWidth = (float) getSeekBarWidth();
        int seekBarCenterY = getSeekBarCenterY();
        if (this.mIsStartFromMiddle) {
            if (isLayoutRtl()) {
                f6 = ((float) getWidth()) / 2.0f;
                f3 = f8d.a(getRealScale(this.mDrawProgressScale), 0.5f, seekBarWidth, f6);
                f = f6;
                f2 = f3;
            } else {
                f4 = ((float) getWidth()) / 2.0f;
                f5 = kw5.a(getRealScale(this.mDrawProgressScale), 0.5f, seekBarWidth, f4);
                f = f5;
                f3 = f4;
                f2 = f;
            }
        } else if (isLayoutRtl()) {
            f6 = ((float) getStart()) + this.mPaddingHorizontal + seekBarWidth;
            f3 = f6 - (getRealScale(this.mDrawProgressScale) * seekBarWidth);
            f = f6;
            f2 = f3;
        } else {
            f4 = ((float) getStart()) + this.mPaddingHorizontal;
            f5 = (getRealScale(this.mDrawProgressScale) * seekBarWidth) + f4;
            f = f5;
            f3 = f4;
            f2 = f;
        }
        if (!this.mIsStartFromMiddle || f3 <= f) {
            if (isLayoutRtl()) {
                RectF rectF = this.mProgressRect;
                float f7 = f3 - this.mHeightTopDeformedUpValue;
                float f8 = this.mHeightBottomDeformedDownValue;
                float f9 = (float) seekBarCenterY;
                float f10 = this.mProgressHeight;
                float f11 = this.mWidthDeformedValue;
                rectF.set(f7 + f8, f9 - ((f10 / 2.0f) - f11), (f - this.mHeightBottomDeformedUpValue) + f8, ((f10 / 2.0f) - f11) + f9);
            } else {
                RectF rectF2 = this.mProgressRect;
                float f12 = this.mHeightBottomDeformedDownValue;
                float f13 = (f3 - f12) + this.mHeightBottomDeformedUpValue;
                float f14 = (float) seekBarCenterY;
                float f15 = this.mProgressHeight;
                float f16 = this.mWidthDeformedValue;
                rectF2.set(f13, f14 - ((f15 / 2.0f) - f16), (f + this.mHeightTopDeformedUpValue) - f12, ((f15 / 2.0f) - f16) + f14);
            }
        } else if (isLayoutRtl()) {
            RectF rectF3 = this.mProgressRect;
            float f17 = f - this.mHeightTopDeformedUpValue;
            float f18 = this.mHeightBottomDeformedDownValue;
            float f19 = (float) seekBarCenterY;
            float f20 = this.mProgressHeight;
            float f21 = this.mWidthDeformedValue;
            rectF3.set(f17 + f18, f19 - ((f20 / 2.0f) - f21), (f3 - this.mHeightBottomDeformedUpValue) + f18, ((f20 / 2.0f) - f21) + f19);
        } else {
            RectF rectF4 = this.mProgressRect;
            float f22 = this.mHeightBottomDeformedDownValue;
            float f23 = (f - f22) + this.mHeightBottomDeformedUpValue;
            float f24 = (float) seekBarCenterY;
            float f25 = this.mProgressHeight;
            float f26 = this.mWidthDeformedValue;
            rectF4.set(f23, f24 - ((f25 / 2.0f) - f26), (f3 + this.mHeightTopDeformedUpValue) - f22, ((f25 / 2.0f) - f26) + f24);
        }
        RectF rectF5 = this.mProgressRect;
        float f27 = rectF5.left;
        float f28 = this.mProgressHeight;
        rectF5.left = f27 - (f28 / 2.0f);
        rectF5.right = (f28 / 2.0f) + rectF5.right;
        float f29 = this.mHeightTopDeformedUpValue - this.mHeightBottomDeformedDownValue;
        if (isLayoutRtl()) {
            f29 = -f29;
        }
        this.mThumbPosition = f2 + f29;
    }

    public void setProgressRoundCornerWeight(float f) {
        this.mProgressRoundCornerWeight = f;
        ensureSize();
        invalidate();
    }

    public void setReleaseAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("backgroundHeight", this.mCurBackgroundHeight, this.mBackgroundHeight));
    }

    public void setSeekBarBackgroundColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mBackgroundColorStateList = colorStateList;
            this.mBackgroundColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_selector));
            invalidate();
        }
    }

    public void setStartFromMiddle(boolean z) {
        this.mIsStartFromMiddle = z;
    }

    public void setSupportDeformation(boolean z) {
        this.mIsSupportDeformation = z;
    }

    public void setThumbColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mThumbColorStateList = colorStateList;
            this.mThumbColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_selector));
            invalidate();
        }
    }

    public void setTouchScale(float f, boolean z) {
        if (this.mIsSupportDeformation) {
            if (z) {
                float max = Math.max(-1.0f, Math.min(f, 2.0f));
                this.mScale = max;
                this.mDrawProgressScale = max;
            } else {
                this.mScale = Math.max(-1.0f, Math.min(f, 2.0f));
            }
            calculateTouchDeformationValue();
            if (this.mOnDeformedListener != null) {
                DeformedValueBean deformedValueBean = new DeformedValueBean(this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue, this.mProgress);
                deformedValueBean.setScale(this.mScale);
                deformedValueBean.setDrawProgressScale(this.mDrawProgressScale);
                this.mOnDeformedListener.onScaleChanged(deformedValueBean);
            }
        } else if (z) {
            float max2 = Math.max(0.0f, Math.min(f, 1.0f));
            this.mScale = max2;
            this.mDrawProgressScale = max2;
        } else {
            this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
        }
    }

    public void startDrag() {
        setPressed(true);
        onStartTrackingTouch(true);
        attemptClaimDrag();
    }

    public void startTransitionAnim(int i, final boolean z) {
        AnonymousClass8 r0 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.seekbar.COUISeekBar.8
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                if (COUISeekBar.this.mOnSeekBarChangeListener != null) {
                    OnSeekBarChangeListener onSeekBarChangeListener = COUISeekBar.this.mOnSeekBarChangeListener;
                    COUISeekBar cOUISeekBar = COUISeekBar.this;
                    onSeekBarChangeListener.onProgressChanged(cOUISeekBar, cOUISeekBar.mRealProgress, z);
                }
                COUISeekBar.this.onStopTrackingTouch(z);
            }
        };
        float max = (this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin());
        this.mClickAnim.cancel();
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.mLastEndClickListener;
        if (onAnimationEndListener != null) {
            this.mClickAnim.removeEndListener(onAnimationEndListener);
        }
        this.mClickAnim.addEndListener(r0);
        this.mClickAnim.setStartValue(max * this.mPixPerProgress);
        onStartTrackingTouch(z);
        this.mClickAnim.animateToFinalPosition(((float) i) * this.mPixPerProgress);
        this.mLastEndClickListener = r0;
    }

    public void stopClikAnim() {
        if (this.mClickAnim.isRunning()) {
            this.mClickAnim.cancelComplete();
        }
    }

    public void stopPhysicsMove() {
        w28 w28;
        if (this.mIsPhysicsEnable && this.mPhysicalAnimator != null && (w28 = this.mFlingBehavior) != null) {
            w28.p();
        }
    }

    public float subtract(float f, float f2) {
        return new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(f2))).floatValue();
    }

    public void touchAnim() {
        cancelAnim(this.mTouchEnlargeAnimator);
        this.mTouchEnlargeAnimator.start();
    }

    public boolean touchInSeekBar(MotionEvent motionEvent, View view) {
        float y = motionEvent.getY();
        if (this.mTouchDownX < ((float) view.getPaddingStart()) || this.mTouchDownX > ((float) (view.getWidth() - view.getPaddingEnd())) || y < 0.0f || y > ((float) view.getHeight())) {
            return false;
        }
        return true;
    }

    public COUISeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.seekbar.R$attr.couiSeekBarStyle);
    }

    public void checkThumbPosChange(int i, boolean z, boolean z2) {
        if (this.mProgress != i) {
            int i2 = this.mRealProgress;
            setLocalProgress(i);
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, z2);
            }
            if (z && i2 != this.mRealProgress) {
                performFeedback();
            }
        }
    }

    public void ensureLabelsAdded() {
        setValueForLabel(this.mTextDrawable, Integer.toString(this.mRealProgress));
    }

    public void onStartTrackingTouch(boolean z) {
        OnSeekBarChangeListener onSeekBarChangeListener;
        this.mIsDragging = true;
        this.mStartDragging = true;
        if (z && (onSeekBarChangeListener = this.mOnSeekBarChangeListener) != null) {
            onSeekBarChangeListener.onStartTrackingTouch(this);
        }
    }

    public void onStopTrackingTouch(boolean z) {
        OnSeekBarChangeListener onSeekBarChangeListener;
        this.mIsDragging = false;
        this.mStartDragging = false;
        if (z && (onSeekBarChangeListener = this.mOnSeekBarChangeListener) != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i, boolean z) {
        setProgress(i, z, false);
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.COUISeekBar);
    }

    public void setProgress(int i, boolean z, boolean z2) {
        COUISpringAnimation cOUISpringAnimation = this.mFlexibleFollowHandAnim;
        if (cOUISpringAnimation != null) {
            cOUISpringAnimation.cancel();
        }
        this.mOldProgress = this.mProgress;
        int max = Math.max(this.mMin, Math.min(i, this.mMax));
        if (this.mOldProgress != max) {
            if (z) {
                startTransitionAnim(max, z2);
            } else {
                setLocalProgress(max);
                this.mOldProgress = max;
                updateScale();
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, getRealProgress(max), z2);
                }
                invalidate();
            }
            resetDeformationValue();
        }
    }

    public COUISeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSeekBarRoleDescription = getResources().getString(R$string.coui_seek_bar_role_description);
        this.mDrawProgressScale = 0.0f;
        this.mScale = 0.0f;
        this.mEnableVibrator = true;
        this.mEnableAdaptiveVibrator = true;
        this.mHasMotorVibrator = true;
        this.mLinearMotorVibrator = null;
        this.mTouchSlop = 0;
        this.mProgress = 0;
        this.mOldProgress = 0;
        this.mMax = 100;
        this.mMin = 0;
        this.mIsDragging = false;
        this.mProgressColorStateList = null;
        this.mBackgroundColorStateList = null;
        this.mThumbColorStateList = null;
        this.mBackgroundRect = new RectF();
        this.mProgressRect = new RectF();
        this.mShowProgress = false;
        this.mShowThumb = false;
        this.mBackgroundPath = new Path();
        this.mProgressPath = new Path();
        this.mIncrement = 1;
        this.mStartDragging = false;
        this.mMoveType = 1;
        this.mFastMoveSpringConfig = h4l.b(500.0d, 30.0d);
        this.mIsStartFromMiddle = false;
        this.mDamping = 0.0f;
        this.mIsPhysicsEnable = false;
        this.mFlingVelocity = 0.0f;
        this.mFlingFrequency = 2.8f;
        this.mFlingDampingRatio = 1.0f;
        this.mFlingLinearDamping = 15.0f;
        this.mMaxMovingDistance = 30;
        this.mMaxHeightDeformedValue = 28.5f;
        this.mMaxWidthDeformedValue = 4.7f;
        this.mThumbScaleTransition = new FloatPropertyCompat<COUISeekBar>("thumbScaleTransition") { // from class: com.coui.appcompat.seekbar.COUISeekBar.1
            public float getValue(COUISeekBar cOUISeekBar) {
                return cOUISeekBar.getCurThumbRadius();
            }

            public void setValue(COUISeekBar cOUISeekBar, float f) {
                cOUISeekBar.setCurThumbRadius(f);
            }
        };
        this.mGlitterEffectTransition = new FloatPropertyCompat<COUISeekBar>("glitterEffectTransition") { // from class: com.coui.appcompat.seekbar.COUISeekBar.2
            public float getValue(COUISeekBar cOUISeekBar) {
                return cOUISeekBar.getCurGlitterEffectValue();
            }

            public void setValue(COUISeekBar cOUISeekBar, float f) {
                cOUISeekBar.setCurGlitterEffectValue(f);
            }
        };
        this.mClipProgressPath = new Path();
        this.mClipProgressRect = new RectF();
        this.mTouchAnimator = new AnimatorSet();
        this.mProgressScaleInterpolator = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        this.mThumbAnimateInterpolator = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.mTempRect = new RectF();
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISeekBar, i, i2);
        this.mEnableVibrator = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarEnableVibrator, true);
        this.mEnableAdaptiveVibrator = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarAdaptiveVibrator, false);
        this.mIsPhysicsEnable = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarPhysicsEnable, true);
        this.mShowProgress = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowProgress, true);
        this.mShowThumb = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowThumb, true);
        this.mShowGlitterEffect = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowGlitterEffect, true);
        this.mIsStartFromMiddle = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarStartMiddle, false);
        this.mBackgroundColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarProgressColor);
        this.mProgressColorStateList = colorStateList;
        if (colorStateList == null) {
            this.mProgressColorStateList = COUIStateListUtil.createColorStateList(COUIContextUtil.getAttrColor(context, R$attr.couiColorContainerTheme, 0), COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDisable));
        }
        this.mThumbColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor);
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_selector));
        this.mProgressColor = getColor(this, this.mProgressColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_selector));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_selector));
        this.mThumbShadowColor = obtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_shadow_color));
        this.mThumbShadowOffsetY = getResources().getDimension(R$dimen.coui_seekbar_shadow_offset_y);
        this.mThumbRadius = getResources().getDimension(R$dimen.coui_seekbar_thumb_radius);
        this.mThumbMaxRadius = getResources().getDimension(R$dimen.coui_seekbar_thumb_max_radius);
        this.mGlitterEffectMinColor = getResources().getColor(R$color.coui_seekbar_glitter_effect_min_color);
        this.mGlitterEffectMaxColor = getResources().getColor(R$color.coui_seekbar_glitter_effect_max_color);
        this.mBackgroundRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.mProgressRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressRoundCornerWeight, 0.0f);
        this.mThumbShadowRadiusSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarThumbShadowSize, 0);
        this.mBackgroundHeight = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarBackgroundHeight, getResources().getDimension(R$dimen.coui_seekbar_background_height));
        this.mProgressHeight = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressHeight, getResources().getDimension(R$dimen.coui_seekbar_progress_height));
        this.mSeekbarMinHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMinHeight, getResources().getDimensionPixelSize(R$dimen.coui_seekbar_view_min_height));
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMaxWidth, 0);
        this.mBackgroundEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackGroundEnlargeScale, BACKGROUND_RADIUS_SCALE);
        this.mIsSupportDeformation = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarDeformation, true);
        obtainStyledAttributes.recycle();
        this.mTextDrawable = new TextDrawable(getContext());
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion(context);
        float f = this.mBackgroundHeight * this.mBackgroundEnlargeScale;
        this.mMaxBackgroundHeight = f;
        this.mPaddingHorizontal = f / 2.0f;
        initView();
        ensureSize();
        initAnim();
    }

    /* loaded from: classes5.dex */
    public interface OnDeformedListener {
        default void onScaleChanged(DeformedValueBean deformedValueBean) {
        }

        default void onHeightDeformedChanged(float f, float f2) {
        }
    }

    @Deprecated
    public void setProgressFull() {
    }

    @Override // com.oplus.aiunit.vision.yx0
    public /* bridge */ /* synthetic */ void onAnimationStart(jn1 jn1) {
    }

    @Deprecated
    public void setBackgroundEnlargeScale(float f) {
    }

    @Deprecated
    public void setBackgroundHeight(float f) {
    }

    @Deprecated
    public void setBackgroundRadius(float f) {
    }

    @Deprecated
    public void setCustomProgressAnimDuration(float f) {
    }

    @Deprecated
    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
    }

    @Override // android.widget.ProgressBar
    @Deprecated
    public void setInterpolator(Interpolator interpolator) {
    }

    @Deprecated
    public void setPaddingHorizontal(float f) {
    }

    @Deprecated
    public void setProgressContentDescription(String str) {
    }

    @Deprecated
    public void setProgressEnlargeScale(float f) {
    }

    @Deprecated
    public void setProgressHeight(float f) {
    }

    @Deprecated
    public void setProgressRadius(float f) {
    }

    @Deprecated
    public void setText(String str) {
    }

    @Deprecated
    public void showText(boolean z) {
    }
}
