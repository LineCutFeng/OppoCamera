package com.coui.appcompat.seekbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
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
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.AbsSeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.coui.appcompat.view.DescendantOffsetUtil;
import com.coui.appcompat.view.ViewUtil;
import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.f8d;
import com.oplus.aiunit.vision.gb5;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.n38;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.w28;
import com.oplus.aiunit.vision.yx0;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPath;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RequiresApi(api = 22)
@Deprecated
/* loaded from: classes5.dex */
public class COUISeekBarDeprecate extends AbsSeekBar implements yx0, qy0 {
    private static final float BACKGROUND_RADIUS_SCALE = 6.0f;
    private static final int DAMPING_DISTANCE = 20;
    private static final double DEFORMATION_FORMULA_CONSTANT = -11.5d;
    protected static final int DIRECTION_180 = 180;
    private static final int DIRECTION_360 = 360;
    protected static final int DIRECTION_90 = 90;
    private static final int DURATION_150 = 150;
    private static final int DURATION_483 = 483;
    private static final int FAST_MOVE_VELOCITY = 95;
    private static final float MAX_FAST_MOVE_PERCENT = 0.95f;
    private static final float MAX_MOVE_DAMPING = 0.4f;
    private static final int MAX_VELOCITY = 8000;
    private static final float MIN_FAST_MOVE_PERCENT = 0.05f;
    public static final int MOVE_BY_DEFAULT = 0;
    public static final int MOVE_BY_DISTANCE = 2;
    public static final int MOVE_BY_FINGER = 1;
    private static final int ONE_SECOND_UNITS = 1000;
    private static final int PHYSICAL_VELOCITY_LIMIT = 100;
    private static final float PROGRESS_RADIUS_SCALE = 4.0f;
    protected static final int RELEASE_ANIM_DURATION = 183;
    private static final float SCALE_DEFORMATION_MAX = 2.0f;
    private static final float SCALE_DEFORMATION_MIN = -1.0f;
    private static final int SCALE_DEFORMATION_TIMES = 5;
    private static final float SCALE_MAX = 1.0f;
    private static final float SCALE_MIN = 0.0f;
    private static final String TAG = "COUISeekBarDeprecate";
    private static final float TEXT_SHADOW_DX = 0.0f;
    private static final float TEXT_SHADOW_DY = 8.0f;
    private static final float TEXT_SHADOW_RADIUS = 25.0f;
    private static final int THUMB_SHADOW_OFFSET = 8;
    private static final int TOUCH_ANIMATION_ENLARGE_DURATION = 183;
    private static final int VELOCITY_COMPUTE_TIME = 100;
    protected int mBackgroundColor;
    ColorStateList mBackgroundColorStateList;
    protected float mBackgroundEnlargeScale;
    protected float mBackgroundHeight;
    protected float mBackgroundRadius;
    private RectF mBackgroundRect;
    protected float mBackgroundRoundCornerWeight;
    protected AnimatorSet mClickAnimatorSet;
    protected Path mClipProgressPath;
    protected RectF mClipProgressRect;
    protected float mCurBackgroundHeight;
    protected float mCurBackgroundRadius;
    private float mCurBottomDeformationValue;
    protected float mCurPaddingHorizontal;
    protected float mCurProgressHeight;
    protected float mCurProgressRadius;
    private float mCurTopDeformationValue;
    private float mCustomProgressAnimDuration;
    private Interpolator mCustomProgressAnimInterpolator;
    private float mDamping;
    protected boolean mEnableAdaptiveVibrator;
    protected boolean mEnableVibrator;
    private PatternExploreByTouchHelper mExploreByTouchHelper;
    private float mFastMoveScaleOffsetX;
    private f4l mFastMoveSpring;
    private h4l mFastMoveSpringConfig;
    private w28 mFlingBehavior;
    private float mFlingDampingRatio;
    private float mFlingFrequency;
    private float mFlingLinearDamping;
    private n38 mFlingValueHolder;
    private float mFlingVelocity;
    private Paint.FontMetricsInt mFmi;
    protected boolean mHasMotorVibrator;
    private float mHeightBottomDeformedDownValue;
    private float mHeightBottomDeformedUpValue;
    private float mHeightTopDeformedDownValue;
    private float mHeightTopDeformedUpValue;
    protected float mHorizontalPaddingScale;
    private int mIncrement;
    private int mInnerShadowRadiusSize;
    private Interpolator mInterpolator;
    protected boolean mIsDragging;
    private boolean mIsPhysicsEnable;
    private boolean mIsProgressFull;
    private boolean mIsStartFromMiddle;
    private boolean mIsSupportDeformation;
    private boolean mIsSupportSmoothRoundCorner;
    protected float mLabelX;
    protected float mLastX;
    protected Object mLinearMotorVibrator;
    protected int mMax;
    private float mMaxHeightDeformedValue;
    private int mMaxMovingDistance;
    private int mMaxWidth;
    private float mMaxWidthDeformedValue;
    protected int mMin;
    private int mMoveType;
    protected int mOldProgress;
    private OnDeformedListener mOnDeformedListener;
    private OnSeekBarChangeListener mOnSeekBarChangeListener;
    protected float mPaddingHorizontal;
    protected Paint mPaint;
    private a3h mPhysicalAnimator;
    protected int mProgress;
    protected int mProgressColor;
    ColorStateList mProgressColorStateList;
    private String mProgressContentDescription;
    protected float mProgressEnlargeScale;
    protected float mProgressHeight;
    protected float mProgressRadius;
    protected RectF mProgressRect;
    protected float mProgressRoundCornerWeight;
    protected Interpolator mProgressScaleInterpolator;
    protected float mProgressScaleRadius;
    private int mRealProgress;
    private int mRefreshStyle;
    protected float mScale;
    private int mSeekbarMinHeight;
    private int mShadowColor;
    private int mShadowRadiusSize;
    protected boolean mShowProgress;
    private boolean mShowText;
    protected boolean mShowThumb;
    private boolean mStartDragging;
    protected RectF mTempRect;
    private int mTextColor;
    private String mTextContent;
    private TextDrawable mTextDrawable;
    private float mTextMarginTop;
    private TextPaint mTextPaint;
    protected Interpolator mThumbAnimateInterpolator;
    private Bitmap mThumbBitmap;
    protected int mThumbColor;
    ColorStateList mThumbColorStateList;
    protected float mThumbOutHeight;
    protected float mThumbOutRadius;
    protected float mThumbOutRoundCornerWeight;
    protected int mThumbShadowColor;
    private int mThumbShadowRadiusSize;
    protected AnimatorSet mTouchAnimator;
    protected float mTouchDownX;
    protected int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private ExecutorService mVibratorExecutor;
    private float mWidthDeformedValue;
    protected static final Interpolator THUMB_ANIMATE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    protected static final Interpolator PROGRESS_SCALE_INTERPOLATOR = new COUIEaseInterpolator();

    /* loaded from: classes5.dex */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUISeekBarDeprecate cOUISeekBarDeprecate, int i, boolean z);

        void onStartTrackingTouch(COUISeekBarDeprecate cOUISeekBarDeprecate);

        void onStopTrackingTouch(COUISeekBarDeprecate cOUISeekBarDeprecate);
    }

    /* loaded from: classes5.dex */
    public final class PatternExploreByTouchHelper extends ExploreByTouchHelper {
        private Rect mTempRect = new Rect();

        public PatternExploreByTouchHelper(View view) {
            super(view);
        }

        private Rect getBoundsForVirtualView(int i) {
            Rect rect = this.mTempRect;
            rect.left = 0;
            rect.top = 0;
            rect.right = COUISeekBarDeprecate.this.getWidth();
            rect.bottom = COUISeekBarDeprecate.this.getHeight();
            return rect;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public int getVirtualViewAt(float f, float f2) {
            if (f < 0.0f || f > ((float) COUISeekBarDeprecate.this.getWidth()) || f2 < 0.0f || f2 > ((float) COUISeekBarDeprecate.this.getHeight())) {
                return -1;
            }
            return 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void getVisibleVirtualViews(List<Integer> list) {
            list.add(0);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, (float) COUISeekBarDeprecate.this.getMin(), (float) COUISeekBarDeprecate.this.getMax(), (float) COUISeekBarDeprecate.this.mProgress));
            if (COUISeekBarDeprecate.this.isEnabled()) {
                int progress = COUISeekBarDeprecate.this.getProgress();
                if (progress > COUISeekBarDeprecate.this.getMin()) {
                    accessibilityNodeInfoCompat.addAction(8192);
                }
                if (progress < COUISeekBarDeprecate.this.getMax()) {
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            sendEventForVirtualView(i, 4);
            return false;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.getText().add(PatternExploreByTouchHelper.class.getSimpleName());
            accessibilityEvent.setItemCount(COUISeekBarDeprecate.this.getMax() - COUISeekBarDeprecate.this.getMin());
            accessibilityEvent.setCurrentItemIndex(COUISeekBarDeprecate.this.getProgress());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setContentDescription("");
            accessibilityNodeInfoCompat.setClassName(COUISeekBarDeprecate.class.getName());
            accessibilityNodeInfoCompat.setBoundsInParent(getBoundsForVirtualView(i));
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (!COUISeekBarDeprecate.this.isEnabled()) {
                return false;
            }
            if (i == 4096) {
                COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate.setProgress(COUISeekBarDeprecate.this.mIncrement + cOUISeekBarDeprecate.getProgress(), false, true);
                COUISeekBarDeprecate cOUISeekBarDeprecate2 = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate2.announceForAccessibility(cOUISeekBarDeprecate2.mProgressContentDescription);
                return true;
            } else if (i != 8192) {
                return false;
            } else {
                COUISeekBarDeprecate cOUISeekBarDeprecate3 = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate3.setProgress(cOUISeekBarDeprecate3.getProgress() - COUISeekBarDeprecate.this.mIncrement, false, true);
                COUISeekBarDeprecate cOUISeekBarDeprecate4 = COUISeekBarDeprecate.this;
                cOUISeekBarDeprecate4.announceForAccessibility(cOUISeekBarDeprecate4.mProgressContentDescription);
                return true;
            }
        }
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.SavedState.1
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

    public COUISeekBarDeprecate(Context context) {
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

    private float calculateDamping(float f) {
        float f2 = this.mDamping;
        if (f2 != 0.0f) {
            return f2;
        }
        float seekBarWidth = (float) getSeekBarWidth();
        float f3 = seekBarWidth / 2.0f;
        float interpolation = 1.0f - this.mInterpolator.getInterpolation(Math.abs(f - f3) / f3);
        if (f > seekBarWidth - ((float) getPaddingRight()) || f < ((float) getPaddingLeft()) || interpolation < MAX_MOVE_DAMPING) {
            return MAX_MOVE_DAMPING;
        }
        return interpolation;
    }

    private void calculateFlingDeformationValue(float f) {
        if (f > 1.0f) {
            double d = (double) (f - 1.0f);
            this.mHeightBottomDeformedUpValue = computeValue(d, (float) this.mMaxMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, ((float) this.mMaxMovingDistance) + this.mMaxHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (f < 0.0f) {
            double abs = (double) Math.abs(f);
            this.mHeightTopDeformedDownValue = computeValue(abs, (float) this.mMaxMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(abs, ((float) this.mMaxMovingDistance) + this.mMaxHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(abs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else {
            resetDeformationValue();
        }
    }

    private void calculateTouchDeformationValue() {
        float f = this.mScale;
        if (f > 1.0f) {
            double d = (double) ((f - 1.0f) / 5.0f);
            this.mHeightBottomDeformedUpValue = computeValue(d, (float) this.mMaxMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, ((float) this.mMaxMovingDistance) + this.mMaxHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (f < 0.0f) {
            double abs = (double) (Math.abs(f) / 5.0f);
            this.mHeightTopDeformedDownValue = computeValue(abs, (float) this.mMaxMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(abs, ((float) this.mMaxMovingDistance) + this.mMaxHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(abs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        }
    }

    private void clearDeformationValue() {
        int i = this.mProgress;
        if (i > this.mMin && i < this.mMax) {
            resetDeformationValue();
        }
    }

    private float computeValue(double d, float f) {
        return (float) ((1.0d - Math.exp(d * DEFORMATION_FORMULA_CONSTANT)) * ((double) f));
    }

    private void drawProgress(Canvas canvas, int i, float f, float f2) {
        boolean z;
        if (!this.mIsSupportSmoothRoundCorner || this.mProgressRoundCornerWeight == 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (this.mInnerShadowRadiusSize > 0 && this.mCurProgressRadius > this.mProgressRadius) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(0.0f);
            this.mPaint.setColor(0);
            this.mPaint.setShadowLayer((float) this.mInnerShadowRadiusSize, 0.0f, 0.0f, this.mShadowColor);
            RectF rectF = this.mProgressRect;
            int i2 = this.mInnerShadowRadiusSize;
            float f3 = this.mCurProgressRadius;
            float f4 = (float) i;
            float f5 = this.mCurProgressHeight;
            rectF.set((f - ((float) (i2 / 2))) - f3, (f4 - (f5 / 2.0f)) - ((float) (i2 / 2)), ((float) (i2 / 2)) + f2 + f3, (f5 / 2.0f) + f4 + ((float) (i2 / 2)));
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF2 = this.mProgressRect;
                float f6 = this.mCurProgressRadius;
                oplusCanvas.drawSmoothRoundRect(rectF2, f6, f6, this.mPaint, this.mProgressRoundCornerWeight);
            } else {
                RectF rectF3 = this.mProgressRect;
                float f7 = this.mCurProgressRadius;
                canvas.drawRoundRect(rectF3, f7, f7, this.mPaint);
            }
            this.mPaint.clearShadowLayer();
            this.mPaint.setStyle(Paint.Style.FILL);
        }
        this.mPaint.setColor(this.mProgressColor);
        if (this.mIsStartFromMiddle && f > f2) {
            RectF rectF4 = this.mProgressRect;
            float f8 = (float) i;
            float f9 = this.mCurProgressHeight;
            rectF4.set(f2, f8 - (f9 / 2.0f), f, (f9 / 2.0f) + f8);
        } else if (isLayoutRtl()) {
            RectF rectF5 = this.mProgressRect;
            float f10 = f - this.mHeightTopDeformedUpValue;
            float f11 = this.mHeightBottomDeformedDownValue;
            float f12 = (float) i;
            float f13 = this.mCurProgressHeight;
            float f14 = this.mWidthDeformedValue;
            rectF5.set(f10 + f11, f12 - ((f13 / 2.0f) - f14), (f2 - this.mHeightBottomDeformedUpValue) + f11, ((f13 / 2.0f) - f14) + f12);
        } else {
            RectF rectF6 = this.mProgressRect;
            float f15 = this.mHeightBottomDeformedDownValue;
            float f16 = (f - f15) + this.mHeightBottomDeformedUpValue;
            float f17 = (float) i;
            float f18 = this.mCurProgressHeight;
            float f19 = this.mWidthDeformedValue;
            rectF6.set(f16, f17 - ((f18 / 2.0f) - f19), (f2 + this.mHeightTopDeformedUpValue) - f15, ((f18 / 2.0f) - f19) + f17);
        }
        this.mClipProgressPath.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.mClipProgressPath);
            RectF rectF7 = this.mClipProgressRect;
            float f20 = this.mCurProgressRadius;
            oplusPath.addSmoothRoundRect(rectF7, f20, f20, this.mProgressRoundCornerWeight, Path.Direction.CCW);
        } else {
            Path path = this.mClipProgressPath;
            RectF rectF8 = this.mClipProgressRect;
            float f21 = this.mCurProgressRadius;
            path.addRoundRect(rectF8, f21, f21, Path.Direction.CCW);
        }
        canvas.save();
        canvas.clipPath(this.mClipProgressPath);
        if (this.mShowThumb) {
            RectF rectF9 = this.mProgressRect;
            float f22 = rectF9.left;
            float f23 = this.mThumbOutHeight;
            rectF9.left = f22 - (f23 / 2.0f);
            rectF9.right = (f23 / 2.0f) + rectF9.right;
            if (z) {
                OplusCanvas oplusCanvas2 = new OplusCanvas(canvas);
                RectF rectF10 = this.mProgressRect;
                float f24 = this.mCurProgressRadius;
                oplusCanvas2.drawSmoothRoundRect(rectF10, f24, f24, this.mPaint, this.mProgressRoundCornerWeight);
            } else {
                float f25 = this.mCurProgressRadius;
                canvas.drawRoundRect(rectF9, f25, f25, this.mPaint);
            }
        } else {
            canvas.drawRect(this.mProgressRect, this.mPaint);
        }
        canvas.restore();
    }

    private void drawText(Canvas canvas, int i) {
        float f;
        if (!TextUtils.isEmpty(this.mTextContent)) {
            this.mTextPaint.setColor(this.mTextColor);
            canvas.save();
            float measureText = this.mTextPaint.measureText(this.mTextContent);
            Paint.FontMetricsInt fontMetricsInt = this.mFmi;
            float f2 = (float) (fontMetricsInt.descent - fontMetricsInt.ascent);
            int i2 = fontMetricsInt.bottom;
            int i3 = fontMetricsInt.top;
            float f3 = (float) ((((i * 2) - (i2 - i3)) / 2) - i3);
            if (isLayoutRtl()) {
                f = (((((((float) getStart()) + this.mCurPaddingHorizontal) - this.mCurBackgroundRadius) + this.mTextMarginTop) - ((measureText / 2.0f) - (f2 / 2.0f))) - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue;
            } else {
                f = ((((((((float) (getWidth() - getEnd())) - this.mCurPaddingHorizontal) + this.mCurBackgroundRadius) - this.mTextMarginTop) - (f2 / 2.0f)) - (measureText / 2.0f)) + this.mHeightTopDeformedUpValue) - this.mHeightTopDeformedDownValue;
            }
            canvas.translate(f, 0.0f);
            canvas.rotate(-getRotation(), measureText / 2.0f, (float) i);
            canvas.drawText(this.mTextContent, 0.0f, f3, this.mTextPaint);
            canvas.restore();
        }
    }

    private void drawThumb(Canvas canvas, int i, float f, float f2) {
        Bitmap bitmap;
        if (this.mThumbShadowRadiusSize > 0 && this.mCurProgressRadius < this.mThumbOutRadius) {
            this.mPaint.setStyle(Paint.Style.FILL);
            this.mPaint.setShadowLayer((float) this.mThumbShadowRadiusSize, 0.0f, 8.0f, this.mShadowColor);
        }
        if (getThumb() == null || (bitmap = this.mThumbBitmap) == null) {
            this.mPaint.setColor(this.mThumbColor);
            if (!this.mIsSupportSmoothRoundCorner || this.mThumbOutRoundCornerWeight == 0.0f) {
                float f3 = (float) i;
                float f4 = this.mThumbOutHeight;
                float f5 = this.mThumbOutRadius;
                canvas.drawRoundRect(f, f3 - (f4 / 2.0f), f2, (f4 / 2.0f) + f3, f5, f5, this.mPaint);
            } else {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                float f6 = (float) i;
                float f7 = this.mThumbOutHeight;
                float f8 = this.mThumbOutRadius;
                oplusCanvas.drawSmoothRoundRect(f, f6 - (f7 / 2.0f), f2, (f7 / 2.0f) + f6, f8, f8, this.mPaint, this.mThumbOutRoundCornerWeight);
            }
        } else {
            canvas.drawBitmap(bitmap, f, ((float) i) - (this.mThumbOutHeight / 2.0f), this.mPaint);
        }
        this.mPaint.clearShadowLayer();
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int max = Math.max(1, drawable.getIntrinsicHeight());
        int max2 = Math.max(1, drawable.getIntrinsicWidth());
        Bitmap createBitmap = Bitmap.createBitmap(max2, max, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, max2, max);
        drawable.draw(canvas);
        return createBitmap;
    }

    private void ensureSize() {
        resetProgressSize();
        float f = 1.0f;
        if (this.mBackgroundEnlargeScale != 1.0f) {
            f = ((this.mBackgroundRadius * this.mBackgroundEnlargeScale) + ((float) getResources().getDimensionPixelSize(R$dimen.coui_seekbar_progress_pressed_padding_horizontal))) / this.mPaddingHorizontal;
        }
        this.mHorizontalPaddingScale = f;
        float f2 = this.mProgressRadius;
        this.mCurProgressRadius = f2;
        this.mCurBackgroundRadius = this.mBackgroundRadius;
        float f3 = this.mProgressEnlargeScale;
        this.mThumbOutRadius = f2 * f3;
        this.mThumbOutRoundCornerWeight = this.mProgressRoundCornerWeight;
        float f4 = this.mProgressHeight;
        this.mCurProgressHeight = f4;
        this.mCurBackgroundHeight = this.mBackgroundHeight;
        this.mThumbOutHeight = f4 * f3;
        this.mCurPaddingHorizontal = this.mPaddingHorizontal;
        COUILog.i(TAG, "COUISeekBarDeprecate ensureSize : mIsProgressFull:" + this.mIsProgressFull + ",mBackgroundRadius:" + this.mBackgroundRadius + ",mBackgroundHeight:" + this.mBackgroundHeight + ",mBackgroundEnlargeScale" + this.mBackgroundEnlargeScale + ",mProgressRadius:" + this.mProgressRadius + ",mProgressHeight:" + this.mProgressHeight + ",mProgressEnlargeScale" + this.mProgressEnlargeScale + ",mPaddingHorizontal" + this.mPaddingHorizontal);
        updateBehavior();
    }

    private void flingBehaviorAfterDeformationDrag() {
        if (this.mFlingValueHolder != null && this.mFlingBehavior != null && this.mIsSupportDeformation) {
            float f = this.mScale;
            float f2 = 0.0f;
            if (f > 1.0f || f < 0.0f) {
                int normalSeekBarWidth = getNormalSeekBarWidth();
                int i = this.mMax - this.mMin;
                if (i > 0) {
                    f2 = ((float) normalSeekBarWidth) / ((float) i);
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
        int normalSeekBarWidth = getNormalSeekBarWidth();
        int i = this.mMax - this.mMin;
        if (i > 0) {
            f2 = ((float) normalSeekBarWidth) / ((float) i);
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

    private int getNormalSeekBarWidth() {
        return (int) (((float) ((getWidth() - getStart()) - getEnd())) - (this.mPaddingHorizontal * 2.0f));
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

    private void heightDeformedChanged() {
        if (this.mOnDeformedListener != null) {
            boolean z = topDeformedChange();
            boolean bottomDeformedChange = bottomDeformedChange();
            if (z || bottomDeformedChange) {
                this.mOnDeformedListener.onHeightDeformedChanged(this.mCurTopDeformationValue, this.mCurBottomDeformationValue);
            }
        }
    }

    private void initAnimation() {
        this.mTouchAnimator.setInterpolator(PROGRESS_SCALE_INTERPOLATOR);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(183L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUISeekBarDeprecate.this.onEnlargeAnimationUpdate(valueAnimator);
                COUISeekBarDeprecate.this.invalidate();
            }
        });
        this.mTouchAnimator.play(ofFloat);
    }

    private void initFastMoveAnimation() {
        if (this.mFastMoveSpring == null) {
            f4l b = u4l.e().b();
            this.mFastMoveSpring = b;
            b.f(this.mFastMoveSpringConfig);
            this.mFastMoveSpring.a(new t4l() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.2
                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringUpdate(f4l f4l) {
                    if (((double) COUISeekBarDeprecate.this.mFastMoveScaleOffsetX) != f4l.f) {
                        if (COUISeekBarDeprecate.this.isEnabled()) {
                            COUISeekBarDeprecate.this.mFastMoveScaleOffsetX = (float) f4l.c.f3991a;
                        } else {
                            COUISeekBarDeprecate.this.mFastMoveScaleOffsetX = 0.0f;
                        }
                        COUISeekBarDeprecate.this.invalidate();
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
        int normalSeekBarWidth = getNormalSeekBarWidth();
        COUILog.i(TAG, "COUISeekBarDeprecate initPhysicsAnimator : setActiveFrame:" + normalSeekBarWidth);
        w28 w28 = new w28((float) normalSeekBarWidth);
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

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private void initView() {
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        PatternExploreByTouchHelper patternExploreByTouchHelper = new PatternExploreByTouchHelper(this);
        this.mExploreByTouchHelper = patternExploreByTouchHelper;
        ViewCompat.setAccessibilityDelegate(this, patternExploreByTouchHelper);
        ViewCompat.setImportantForAccessibility(this, 1);
        this.mExploreByTouchHelper.invalidateRoot();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setDither(true);
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.mTextPaint.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.coui_seekbar_text_size));
        this.mTextPaint.setShadowLayer(TEXT_SHADOW_RADIUS, 0.0f, 8.0f, this.mTextColor);
        this.mTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        this.mFmi = this.mTextPaint.getFontMetricsInt();
        setThumbBitmap();
    }

    private void invalidateProgress(MotionEvent motionEvent) {
        float f;
        float x = motionEvent.getX();
        float f2 = this.mCurProgressRadius;
        float seekBarWidth = (2.0f * f2) + ((float) getSeekBarWidth());
        float f3 = this.mCurPaddingHorizontal - f2;
        if (isLayoutRtl()) {
            f = (((((float) getWidth()) - x) - ((float) getStart())) - f3) / seekBarWidth;
        } else {
            f = ((x - ((float) getStart())) - f3) / seekBarWidth;
        }
        this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin())));
        int i = this.mProgress;
        int i2 = this.mRealProgress;
        setLocalProgress(progressLimit);
        invalidate();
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

    private boolean isToucheInSeekBar(MotionEvent motionEvent) {
        if (this.mIsSupportDeformation) {
            float f = this.mScale;
            if (f > 1.0f || f < 0.0f) {
                return touchInSeekBarWhenDeformation(motionEvent, this);
            }
        }
        return touchInSeekBar(motionEvent, this);
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void resetDeformationValue() {
        if (this.mIsSupportDeformation) {
            this.mHeightTopDeformedUpValue = 0.0f;
            this.mHeightBottomDeformedUpValue = 0.0f;
            this.mWidthDeformedValue = 0.0f;
            this.mHeightTopDeformedDownValue = 0.0f;
            this.mHeightBottomDeformedDownValue = 0.0f;
            heightDeformedChanged();
        }
    }

    private void resetProgressSize() {
        if (this.mIsProgressFull) {
            this.mProgressRadius = this.mBackgroundRadius;
            this.mProgressRoundCornerWeight = this.mBackgroundRoundCornerWeight;
            this.mProgressHeight = this.mBackgroundHeight;
            this.mProgressEnlargeScale = this.mBackgroundEnlargeScale;
        }
    }

    private void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = kw5.a(f, 1.0f, 5.0f, 1.0f);
        } else if (f < 0.0f) {
            f *= 5.0f;
        }
        this.mScale = Math.max(-1.0f, Math.min(f, 2.0f));
    }

    private void setFlingScale(float f) {
        if (this.mIsSupportDeformation) {
            calculateFlingDeformationValue(f);
            setDeformationScale(f);
            if (this.mOnDeformedListener != null) {
                DeformedValueBean deformedValueBean = new DeformedValueBean(this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue, this.mProgress);
                deformedValueBean.setScale(this.mScale);
                this.mOnDeformedListener.onScaleChanged(deformedValueBean);
                return;
            }
            return;
        }
        this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
    }

    private void setThumbBitmap() {
        if (getThumb() != null) {
            this.mThumbBitmap = drawableToBitmap(getThumb());
        }
    }

    private void setTouchScale(float f) {
        if (this.mIsSupportDeformation) {
            this.mScale = Math.max(-1.0f, Math.min(f, 2.0f));
            calculateTouchDeformationValue();
            if (this.mOnDeformedListener != null) {
                DeformedValueBean deformedValueBean = new DeformedValueBean(this.mHeightBottomDeformedUpValue, this.mHeightTopDeformedUpValue, this.mWidthDeformedValue, this.mHeightBottomDeformedDownValue, this.mHeightTopDeformedDownValue, this.mProgress);
                deformedValueBean.setScale(this.mScale);
                this.mOnDeformedListener.onScaleChanged(deformedValueBean);
                return;
            }
            return;
        }
        this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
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

    private boolean touchInSeekBarWhenDeformation(MotionEvent motionEvent, View view) {
        float y = motionEvent.getY();
        if (y < 0.0f || y > ((float) view.getHeight())) {
            return false;
        }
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
        setTouchScale(((f * calculateDamping(x)) / ((float) getSeekBarWidth())) + (((float) this.mProgress) / f2));
        int progressLimit = getProgressLimit(Math.round((this.mScale * f2) + ((float) getMin())));
        int i2 = this.mProgress;
        int i3 = this.mRealProgress;
        setLocalProgress(progressLimit);
        invalidate();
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
        float f;
        int i;
        int round = Math.round(((motionEvent.getX() - this.mLastX) * calculateDamping(motionEvent.getX())) + this.mLastX);
        int width = getWidth();
        int width2 = (getWidth() - getStart()) - getEnd();
        if (isLayoutRtl()) {
            if (round <= width - getStart()) {
                if (round >= getEnd()) {
                    i = (width - round) - getEnd();
                    f = ((float) i) / ((float) width2);
                }
                f = 1.0f;
            }
            f = 0.0f;
        } else {
            if (round >= getStart()) {
                if (round <= width - getEnd()) {
                    i = round - getStart();
                    f = ((float) i) / ((float) width2);
                }
                f = 1.0f;
            }
            f = 0.0f;
        }
        this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin())));
        int i2 = this.mProgress;
        int i3 = this.mRealProgress;
        setLocalProgress(progressLimit);
        invalidate();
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
            int normalSeekBarWidth = getNormalSeekBarWidth();
            COUILog.i(TAG, "COUISeekBarDeprecate updateBehavior : setActiveFrame:" + normalSeekBarWidth);
            w28 w28 = this.mFlingBehavior;
            float f = (float) normalSeekBarWidth;
            w28.getClass();
            w28.A(new RectF(0.0f, 0.0f, f, f));
        }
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
    }

    public void animForClick(float f) {
        float f2;
        float f3 = this.mCurProgressRadius;
        float seekBarWidth = (2.0f * f3) + ((float) getSeekBarWidth());
        float f4 = this.mCurPaddingHorizontal - f3;
        if (isLayoutRtl()) {
            f2 = (((((float) getWidth()) - f) - ((float) getStart())) - f4) / seekBarWidth;
        } else {
            f2 = ((f - ((float) getStart())) - f4) / seekBarWidth;
        }
        startTransitionAnim(getProgressLimit(Math.round((f2 * ((float) (getMax() - getMin()))) + ((float) getMin()))), true);
    }

    public void checkThumbPosChange(int i) {
        checkThumbPosChange(i, true, true);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public void drawActiveTrack(Canvas canvas, float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        int seekBarCenterY = getSeekBarCenterY();
        if (!this.mShowThumb) {
            float f9 = this.mCurPaddingHorizontal;
            float f10 = this.mCurProgressRadius;
            f5 = f9 - f10;
            f4 = (f10 * 2.0f) + f;
            f2 = f5;
            f3 = f4;
        } else {
            float f11 = this.mCurPaddingHorizontal;
            float f12 = this.mThumbOutHeight;
            float f13 = this.mThumbOutRadius;
            float f14 = ((f12 / 2.0f) - f13) + f11;
            f4 = f - (f12 - (f13 * 2.0f));
            float f15 = this.mCurProgressRadius;
            f3 = f + (f15 * 2.0f);
            f2 = f11 - f15;
            f5 = f14;
        }
        RectF rectF = this.mClipProgressRect;
        float f16 = (float) seekBarCenterY;
        float f17 = this.mCurProgressHeight;
        float f18 = this.mWidthDeformedValue;
        rectF.top = (f16 - (f17 / 2.0f)) + f18;
        rectF.bottom = ((f17 / 2.0f) + f16) - f18;
        if (this.mIsStartFromMiddle) {
            if (isLayoutRtl()) {
                f6 = ((float) getWidth()) / 2.0f;
                f8 = f8d.a(getRealScale(this.mScale), 0.5f, f4, f6);
                RectF rectF2 = this.mClipProgressRect;
                float f19 = f3 / 2.0f;
                rectF2.left = f6 - f19;
                rectF2.right = f19 + f6;
                f7 = f8;
            } else {
                float width = ((float) getWidth()) / 2.0f;
                float a2 = kw5.a(getRealScale(this.mScale), 0.5f, f4, width);
                RectF rectF3 = this.mClipProgressRect;
                float f20 = f3 / 2.0f;
                rectF3.left = width - f20;
                rectF3.right = f20 + width;
                f8 = width;
                f6 = a2;
                f7 = f6;
            }
        } else if (isLayoutRtl()) {
            float start = ((float) getStart()) + f5 + f4;
            f7 = start - (getRealScale(this.mScale) * f4);
            RectF rectF4 = this.mClipProgressRect;
            float f21 = this.mHeightBottomDeformedUpValue;
            rectF4.right = (((((float) getStart()) + f2) + f3) - f21) + this.mHeightBottomDeformedDownValue;
            RectF rectF5 = this.mClipProgressRect;
            rectF5.left = (rectF5.right - f3) - (this.mHeightTopDeformedUpValue - f21);
            f6 = start;
            f8 = f7;
        } else {
            f8 = f5 + ((float) getStart());
            RectF rectF6 = this.mClipProgressRect;
            float start2 = ((float) getStart()) + f2;
            float f22 = this.mHeightBottomDeformedDownValue;
            float f23 = this.mHeightBottomDeformedUpValue;
            rectF6.left = (start2 - f22) + f23;
            RectF rectF7 = this.mClipProgressRect;
            rectF7.right = ((((rectF7.left + f3) + this.mHeightTopDeformedUpValue) - f23) + f22) - this.mHeightTopDeformedDownValue;
            f6 = (getRealScale(this.mScale) * f4) + f8;
            f7 = f6;
        }
        if (this.mShowProgress) {
            drawProgress(canvas, seekBarCenterY, f8, f6);
        }
        float f24 = this.mThumbOutHeight;
        float f25 = f7 - (f24 / 2.0f);
        float f26 = (f24 / 2.0f) + f7;
        this.mLabelX = vp1.a(f26, f25, 2.0f, f25);
        if (this.mShowThumb) {
            drawThumb(canvas, seekBarCenterY, f25, f26);
        }
        if (this.mShowText) {
            drawText(canvas, seekBarCenterY);
        }
    }

    public void drawInactiveTrack(Canvas canvas) {
        boolean z;
        float start = (((float) getStart()) + this.mCurPaddingHorizontal) - this.mCurBackgroundRadius;
        float width = (((float) (getWidth() - getEnd())) - this.mCurPaddingHorizontal) + this.mCurBackgroundRadius;
        int seekBarCenterY = getSeekBarCenterY();
        if (!this.mIsSupportSmoothRoundCorner || this.mBackgroundRoundCornerWeight == 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (this.mShadowRadiusSize > 0) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            this.mPaint.setStrokeWidth(0.0f);
            this.mPaint.setColor(0);
            this.mPaint.setShadowLayer((float) this.mShadowRadiusSize, 0.0f, 0.0f, this.mShadowColor);
            RectF rectF = this.mBackgroundRect;
            int i = this.mShadowRadiusSize;
            float f = (float) seekBarCenterY;
            float f2 = this.mCurBackgroundHeight;
            rectF.set(start - ((float) (i / 2)), (f - (f2 / 2.0f)) - ((float) (i / 2)), ((float) (i / 2)) + width, (f2 / 2.0f) + f + ((float) (i / 2)));
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                RectF rectF2 = this.mBackgroundRect;
                float f3 = this.mCurBackgroundRadius;
                oplusCanvas.drawSmoothRoundRect(rectF2, f3, f3, this.mPaint, this.mBackgroundRoundCornerWeight);
            } else {
                RectF rectF3 = this.mBackgroundRect;
                float f4 = this.mCurBackgroundRadius;
                canvas.drawRoundRect(rectF3, f4, f4, this.mPaint);
            }
            this.mPaint.clearShadowLayer();
            this.mPaint.setStyle(Paint.Style.FILL);
        }
        this.mPaint.setColor(this.mBackgroundColor);
        if (isLayoutRtl()) {
            RectF rectF4 = this.mBackgroundRect;
            float f5 = (start - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue;
            float f6 = (float) seekBarCenterY;
            float f7 = this.mCurBackgroundHeight;
            float f8 = this.mWidthDeformedValue;
            rectF4.set(f5, f6 - ((f7 / 2.0f) - f8), (width - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue, ((f7 / 2.0f) - f8) + f6);
        } else {
            RectF rectF5 = this.mBackgroundRect;
            float f9 = (start - this.mHeightBottomDeformedDownValue) + this.mHeightBottomDeformedUpValue;
            float f10 = (float) seekBarCenterY;
            float f11 = this.mCurBackgroundHeight;
            float f12 = this.mWidthDeformedValue;
            rectF5.set(f9, f10 - ((f11 / 2.0f) - f12), (width + this.mHeightTopDeformedUpValue) - this.mHeightTopDeformedDownValue, ((f11 / 2.0f) - f12) + f10);
        }
        if (z) {
            OplusCanvas oplusCanvas2 = new OplusCanvas(canvas);
            RectF rectF6 = this.mBackgroundRect;
            float f13 = this.mCurBackgroundRadius;
            oplusCanvas2.drawSmoothRoundRect(rectF6, f13, f13, this.mPaint, this.mBackgroundRoundCornerWeight);
            return;
        }
        RectF rectF7 = this.mBackgroundRect;
        float f14 = this.mCurBackgroundRadius;
        canvas.drawRoundRect(rectF7, f14, f14, this.mPaint);
    }

    public void ensureLabelsAdded(String str) {
        setValueForLabel(this.mTextDrawable, str);
    }

    @SuppressLint({"RestrictedApi"})
    public void ensureLabelsRemoved() {
        ViewUtil.getContentViewOverlay(this).remove(this.mTextDrawable);
    }

    public final int getColor(View view, ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            return i;
        }
        return colorStateList.getColorForState(view.getDrawableState(), i);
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

    @Override // android.widget.ProgressBar
    public int getProgress() {
        return this.mRealProgress;
    }

    public int getSeekBarCenterY() {
        return getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) >> 1);
    }

    public int getSeekBarWidth() {
        return (int) (((float) ((getWidth() - getStart()) - getEnd())) - (this.mCurPaddingHorizontal * 2.0f));
    }

    public int getStart() {
        return getPaddingStart();
    }

    public void handleMotionEventDown(MotionEvent motionEvent) {
        this.mTouchDownX = motionEvent.getX();
        this.mLastX = motionEvent.getX();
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
                stopDeformationFling();
                startDrag();
                touchAnim();
                this.mLastX = x;
                if (isMoveFollowHand()) {
                    invalidateProgress(motionEvent);
                }
            }
        }
    }

    public void handleMotionEventUp(MotionEvent motionEvent) {
        OnSeekBarChangeListener onSeekBarChangeListener;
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
            animForClick(motionEvent.getX());
        }
    }

    public boolean isLayoutRtl() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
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
        Float h = jn1.h();
        if (h != null) {
            float floatValue = h.floatValue();
            float normalSeekBarWidth = (float) getNormalSeekBarWidth();
            if (isLayoutRtl()) {
                f = (normalSeekBarWidth - floatValue) / normalSeekBarWidth;
            } else {
                f = floatValue / normalSeekBarWidth;
            }
            setFlingScale(f);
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

    public void onEnlargeAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = this.mBackgroundRadius;
        float f2 = this.mBackgroundEnlargeScale;
        this.mCurBackgroundRadius = (((f * f2) - f) * animatedFraction) + f;
        float f3 = this.mProgressRadius;
        float f4 = this.mProgressEnlargeScale;
        this.mCurProgressRadius = (((f3 * f4) - f3) * animatedFraction) + f3;
        float f5 = this.mBackgroundHeight;
        this.mCurBackgroundHeight = (((f2 * f5) - f5) * animatedFraction) + f5;
        float f6 = this.mProgressHeight;
        this.mCurProgressHeight = (((f4 * f6) - f6) * animatedFraction) + f6;
        float f7 = this.mPaddingHorizontal;
        this.mCurPaddingHorizontal = (((this.mHorizontalPaddingScale * f7) - f7) * animatedFraction) + f7;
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
        this.mStartDragging = false;
        stopPhysicsMove();
        updateBehavior();
    }

    public void onStartTrackingTouch() {
        onStartTrackingTouch(true);
    }

    public void onStopTrackingTouch() {
        onStopTrackingTouch(true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        if (r0 != 3) goto L_0x009a;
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
            if (r0 == 0) goto L_0x0067
            if (r0 == r3) goto L_0x0038
            r2 = 2
            if (r0 == r2) goto L_0x0029
            if (r0 == r1) goto L_0x0038
            goto L_0x009a
        L_0x0029:
            r4.clearDeformationValue()
            r4.initVelocityTrackerIfNotExists()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r0.addMovement(r5)
            r4.handleMotionEventMove(r5)
            goto L_0x009a
        L_0x0038:
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            if (r0 == 0) goto L_0x0060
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
            java.lang.String r1 = "COUISeekBarDeprecate"
            com.coui.appcompat.log.COUILog.i(r1, r0)
        L_0x0060:
            r4.recycleVelocityTracker()
            r4.handleMotionEventUp(r5)
            goto L_0x009a
        L_0x0067:
            android.animation.AnimatorSet r0 = r4.mClickAnimatorSet
            if (r0 == 0) goto L_0x0073
            r0.removeAllListeners()
            android.animation.AnimatorSet r0 = r4.mClickAnimatorSet
            r0.cancel()
        L_0x0073:
            boolean r0 = r4.isDeformationFling()
            if (r0 != 0) goto L_0x007c
            r4.stopPhysicsMove()
        L_0x007c:
            boolean r0 = r4.mIsPhysicsEnable
            if (r0 == 0) goto L_0x008b
            com.oplus.aiunit.vision.a3h r0 = r4.mPhysicalAnimator
            if (r0 != 0) goto L_0x008b
            android.content.Context r0 = r4.getContext()
            r4.initPhysicsAnimator(r0)
        L_0x008b:
            r4.initOrResetVelocityTracker()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r0.addMovement(r5)
            r4.mIsDragging = r2
            r4.mStartDragging = r2
            r4.handleMotionEventDown(r5)
        L_0x009a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUISeekBarDeprecate.onTouchEvent(android.view.MotionEvent):boolean");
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
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.7
                @Override // java.lang.Runnable
                public void run() {
                    COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                    if (cOUISeekBarDeprecate.mIsDragging) {
                        LinearmotorVibrator linearmotorVibrator2 = (LinearmotorVibrator) cOUISeekBarDeprecate.mLinearMotorVibrator;
                        int i3 = cOUISeekBarDeprecate.mProgress;
                        int i4 = cOUISeekBarDeprecate.mMin;
                        VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator2, VibrateUtils.TYPE_STEPABLE_REGULATE, i3 - i4, cOUISeekBarDeprecate.mMax - i4, 200, 2000);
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
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.6
                @Override // java.lang.Runnable
                public void run() {
                    COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                    if (cOUISeekBarDeprecate.mIsDragging) {
                        cOUISeekBarDeprecate.performHapticFeedback(305, 0);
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
            this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_color_normal));
            this.mBackgroundColor = getColor(this, typedArray.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
            this.mThumbShadowColor = typedArray.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_shadow_color));
            this.mTextColor = typedArray.getColor(R$styleable.COUISeekBar_couiSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
            invalidate();
            typedArray.recycle();
        }
    }

    public void releaseAnim() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.mCurProgressRadius, this.mProgressRadius), PropertyValuesHolder.ofFloat("backgroundRadius", this.mCurBackgroundRadius, this.mBackgroundRadius), PropertyValuesHolder.ofFloat("progressHeight", this.mCurProgressHeight, this.mProgressHeight), PropertyValuesHolder.ofFloat("backgroundHeight", this.mCurBackgroundHeight, this.mBackgroundHeight), PropertyValuesHolder.ofFloat("animatePadding", this.mCurPaddingHorizontal, this.mPaddingHorizontal));
        valueAnimator.setDuration(183L);
        valueAnimator.setInterpolator(PROGRESS_SCALE_INTERPOLATOR);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUISeekBarDeprecate.this.mCurProgressRadius = ((Float) valueAnimator2.getAnimatedValue("progressRadius")).floatValue();
                COUISeekBarDeprecate.this.mCurBackgroundRadius = ((Float) valueAnimator2.getAnimatedValue("backgroundRadius")).floatValue();
                COUISeekBarDeprecate.this.mCurProgressHeight = ((Float) valueAnimator2.getAnimatedValue("progressHeight")).floatValue();
                COUISeekBarDeprecate.this.mCurBackgroundHeight = ((Float) valueAnimator2.getAnimatedValue("backgroundHeight")).floatValue();
                COUISeekBarDeprecate.this.mCurPaddingHorizontal = ((Float) valueAnimator2.getAnimatedValue("animatePadding")).floatValue();
                COUISeekBarDeprecate.this.invalidate();
            }
        });
        this.mTouchAnimator.cancel();
        valueAnimator.start();
    }

    public void setBackgroundEnlargeScale(float f) {
        this.mBackgroundEnlargeScale = f;
        ensureSize();
        invalidate();
    }

    public void setBackgroundHeight(float f) {
        this.mBackgroundHeight = f;
        ensureSize();
        invalidate();
    }

    public void setBackgroundRadius(float f) {
        this.mBackgroundRadius = f;
        ensureSize();
        invalidate();
    }

    public void setBackgroundRoundCornerWeight(float f) {
        this.mBackgroundRoundCornerWeight = f;
        invalidate();
    }

    public void setCustomProgressAnimDuration(float f) {
        if (f > 0.0f) {
            this.mCustomProgressAnimDuration = f;
        }
    }

    public void setCustomProgressAnimInterpolator(Interpolator interpolator) {
        this.mCustomProgressAnimInterpolator = interpolator;
    }

    public void setDeformedListener(OnDeformedListener onDeformedListener) {
        this.mOnDeformedListener = onDeformedListener;
    }

    public void setDeformedParams(DeformedValueBean deformedValueBean) {
        this.mScale = deformedValueBean.getScale();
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
        ColorStateList colorStateList = this.mProgressColorStateList;
        Context context = getContext();
        int i = R$color.coui_seekbar_progress_color_normal;
        this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(context, i));
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, COUIContextUtil.getColor(getContext(), i));
        if (z) {
            this.mThumbShadowRadiusSize = getContext().getResources().getDimensionPixelSize(R$dimen.coui_seekbar_thumb_shadow_size);
        } else {
            this.mThumbShadowRadiusSize = 0;
        }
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

    @Override // android.widget.ProgressBar
    public void setInterpolator(Interpolator interpolator) {
        this.mInterpolator = interpolator;
    }

    public void setLocalMax(int i) {
        this.mMax = i;
        updateScale();
        super.setMax(i);
    }

    public void setLocalMin(int i) {
        this.mMin = i;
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

    public void setPaddingHorizontal(float f) {
        this.mPaddingHorizontal = f;
        ensureSize();
        invalidate();
    }

    public void setPhysicalEnabled(boolean z) {
        if (z != this.mIsPhysicsEnable) {
            if (z) {
                this.mIsPhysicsEnable = z;
                updateBehavior();
                return;
            }
            stopPhysicsMove();
            this.mIsPhysicsEnable = z;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i) {
        setProgress(i, false);
    }

    public void setProgressColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mProgressColorStateList = colorStateList;
            this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public void setProgressContentDescription(String str) {
        this.mProgressContentDescription = str;
    }

    public void setProgressEnlargeScale(float f) {
        this.mProgressEnlargeScale = f;
        ensureSize();
        invalidate();
    }

    public void setProgressFull() {
        this.mIsProgressFull = true;
        ensureSize();
    }

    public void setProgressHeight(float f) {
        this.mProgressHeight = f;
        ensureSize();
        invalidate();
    }

    public void setProgressRadius(float f) {
        this.mProgressRadius = f;
        ensureSize();
        invalidate();
    }

    public void setProgressRoundCornerWeight(float f) {
        this.mProgressRoundCornerWeight = f;
        ensureSize();
        invalidate();
    }

    public void setSeekBarBackgroundColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mBackgroundColorStateList = colorStateList;
            this.mBackgroundColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
            invalidate();
        }
    }

    public void setStartFromMiddle(boolean z) {
        this.mIsStartFromMiddle = z;
    }

    public void setSupportDeformation(boolean z) {
        this.mIsSupportDeformation = z;
    }

    public void setText(String str) {
        this.mTextContent = str;
        invalidate();
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
        setThumbBitmap();
    }

    public void setThumbColor(@NonNull ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mThumbColorStateList = colorStateList;
            this.mThumbColor = getColor(this, colorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_color_normal));
            invalidate();
        }
    }

    public void showText(boolean z) {
        this.mShowText = z;
        invalidate();
    }

    public void startDrag() {
        setPressed(true);
        onStartTrackingTouch(true);
        attemptClaimDrag();
    }

    public void startTransitionAnim(int i, final boolean z) {
        final float f;
        Interpolator interpolator;
        AnimatorSet animatorSet = this.mClickAnimatorSet;
        if (animatorSet == null) {
            this.mClickAnimatorSet = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.mClickAnimatorSet.cancel();
        }
        this.mClickAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (COUISeekBarDeprecate.this.mOnSeekBarChangeListener != null) {
                    OnSeekBarChangeListener onSeekBarChangeListener = COUISeekBarDeprecate.this.mOnSeekBarChangeListener;
                    COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                    onSeekBarChangeListener.onProgressChanged(cOUISeekBarDeprecate, cOUISeekBarDeprecate.mRealProgress, z);
                }
                COUISeekBarDeprecate.this.onStopTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUISeekBarDeprecate.this.mOnSeekBarChangeListener != null) {
                    OnSeekBarChangeListener onSeekBarChangeListener = COUISeekBarDeprecate.this.mOnSeekBarChangeListener;
                    COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                    onSeekBarChangeListener.onProgressChanged(cOUISeekBarDeprecate, cOUISeekBarDeprecate.mRealProgress, z);
                }
                COUISeekBarDeprecate.this.onStopTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUISeekBarDeprecate.this.onStartTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        int i2 = this.mProgress;
        final int seekBarWidth = getSeekBarWidth();
        int i3 = this.mMax - this.mMin;
        float f2 = 0.0f;
        if (i3 > 0) {
            f = ((float) seekBarWidth) / ((float) i3);
        } else {
            f = 0.0f;
        }
        if (f > 0.0f) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(((float) i2) * f, ((float) i) * f);
            if (z || (interpolator = this.mCustomProgressAnimInterpolator) == null) {
                ofFloat.setInterpolator(THUMB_ANIMATE_INTERPOLATOR);
            } else {
                ofFloat.setInterpolator(interpolator);
            }
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISeekBarDeprecate.4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    COUISeekBarDeprecate.this.setLocalProgress((int) (floatValue / f));
                    COUISeekBarDeprecate cOUISeekBarDeprecate = COUISeekBarDeprecate.this;
                    cOUISeekBarDeprecate.mScale = (floatValue - (((float) cOUISeekBarDeprecate.mMin) * f)) / ((float) seekBarWidth);
                    cOUISeekBarDeprecate.invalidate();
                }
            });
            if (!z) {
                float f3 = this.mCustomProgressAnimDuration;
                if (f3 != -1.0f) {
                    this.mClickAnimatorSet.setDuration((long) f3);
                    this.mClickAnimatorSet.play(ofFloat);
                    this.mClickAnimatorSet.start();
                }
            }
            if (i3 > 0) {
                f2 = ((float) Math.abs(i - i2)) / ((float) i3);
            }
            long j = (long) (f2 * 483.0f);
            if (j < 150) {
                j = 150;
            }
            this.mClickAnimatorSet.setDuration(j);
            this.mClickAnimatorSet.play(ofFloat);
            this.mClickAnimatorSet.start();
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
        if (this.mTouchAnimator.isRunning()) {
            this.mTouchAnimator.cancel();
        }
        this.mTouchAnimator.start();
    }

    public boolean touchInSeekBar(MotionEvent motionEvent, View view) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (x < ((float) view.getPaddingLeft()) || x > ((float) (view.getWidth() - view.getPaddingRight())) || y < 0.0f || y > ((float) view.getHeight())) {
            return false;
        }
        return true;
    }

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet) {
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
        setValueForLabel(this.mTextDrawable, Integer.toString(this.mProgress));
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

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.COUISeekBar_Dark : R$style.COUISeekBar);
    }

    public void setProgress(int i, boolean z, boolean z2) {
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

    public COUISeekBarDeprecate(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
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
        this.mIsProgressFull = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mCustomProgressAnimDuration = -1.0f;
        this.mCustomProgressAnimInterpolator = null;
        this.mClipProgressPath = new Path();
        this.mClipProgressRect = new RectF();
        this.mProgressRect = new RectF();
        this.mTempRect = new RectF();
        this.mTouchAnimator = new AnimatorSet();
        this.mProgressScaleInterpolator = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
        this.mThumbAnimateInterpolator = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.mShowProgress = false;
        this.mShowThumb = false;
        this.mIncrement = 1;
        this.mStartDragging = false;
        this.mBackgroundRect = new RectF();
        this.mMoveType = 1;
        this.mFastMoveSpringConfig = h4l.b(500.0d, 30.0d);
        this.mIsStartFromMiddle = false;
        this.mDamping = 0.0f;
        this.mInterpolator = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.mIsPhysicsEnable = false;
        this.mFlingVelocity = 0.0f;
        this.mFlingFrequency = 2.8f;
        this.mFlingDampingRatio = 1.0f;
        this.mFlingLinearDamping = 15.0f;
        this.mMaxMovingDistance = 30;
        this.mMaxHeightDeformedValue = 28.5f;
        this.mMaxWidthDeformedValue = 4.7f;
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
        this.mIsStartFromMiddle = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarStartMiddle, false);
        this.mIsProgressFull = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarProgressFull, false);
        this.mBackgroundColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarBackgroundColor);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarProgressColor);
        this.mProgressColorStateList = colorStateList;
        if (colorStateList == null) {
            this.mProgressColorStateList = COUIStateListUtil.createColorStateList(COUIContextUtil.getAttrColor(context, R$attr.couiColorContainerTheme, 0), COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorDisable));
        }
        this.mThumbColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUISeekBar_couiSeekBarThumbColor);
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
        ColorStateList colorStateList2 = this.mProgressColorStateList;
        Context context2 = getContext();
        int i3 = R$color.coui_seekbar_progress_color_normal;
        this.mProgressColor = getColor(this, colorStateList2, COUIContextUtil.getColor(context2, i3));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, COUIContextUtil.getColor(getContext(), i3));
        this.mShadowColor = obtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarShadowColor, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_shadow_color));
        this.mThumbShadowColor = obtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarThumbShadowColor, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_thumb_shadow_color));
        this.mBackgroundRadius = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarBackgroundRadius, getResources().getDimension(R$dimen.coui_seekbar_background_radius));
        this.mProgressRadius = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressRadius, getResources().getDimension(R$dimen.coui_seekbar_progress_radius));
        this.mBackgroundRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.mProgressRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressRoundCornerWeight, 0.0f);
        this.mShadowRadiusSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarShadowSize, 0);
        this.mThumbShadowRadiusSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarThumbShadowSize, 0);
        this.mInnerShadowRadiusSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarInnerShadowSize, 0);
        this.mPaddingHorizontal = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarProgressPaddingHorizontal, getResources().getDimension(R$dimen.coui_seekbar_progress_padding_horizontal));
        this.mBackgroundHeight = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarBackgroundHeight, (int) (this.mBackgroundRadius * 2.0f));
        this.mProgressHeight = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarProgressHeight, (int) (this.mProgressRadius * 2.0f));
        this.mSeekbarMinHeight = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUISeekBar_couiSeekBarMinHeight, getResources().getDimensionPixelSize(R$dimen.coui_seekbar_view_min_height));
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISeekBar_couiSeekBarMaxWidth, 0);
        this.mBackgroundEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarBackGroundEnlargeScale, BACKGROUND_RADIUS_SCALE);
        this.mProgressEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUISeekBar_couiSeekBarProgressEnlargeScale, 4.0f);
        this.mShowText = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarShowText, false);
        this.mTextContent = obtainStyledAttributes.getString(R$styleable.COUISeekBar_couiSeekBarText);
        this.mTextColor = obtainStyledAttributes.getColor(R$styleable.COUISeekBar_couiSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
        this.mTextMarginTop = obtainStyledAttributes.getDimension(R$styleable.COUISeekBar_couiSeekBarTextMarginTop, getResources().getDimension(R$dimen.coui_seekbar_text_margin_top));
        this.mIsSupportDeformation = obtainStyledAttributes.getBoolean(R$styleable.COUISeekBar_couiSeekBarDeformation, false);
        obtainStyledAttributes.recycle();
        this.mTextDrawable = new TextDrawable(getContext());
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion(context);
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
        initView();
        ensureSize();
        initAnimation();
    }

    /* loaded from: classes5.dex */
    public interface OnDeformedListener {
        default void onScaleChanged(DeformedValueBean deformedValueBean) {
        }

        default void onHeightDeformedChanged(float f, float f2) {
        }
    }

    @Override // com.oplus.aiunit.vision.yx0
    public /* bridge */ /* synthetic */ void onAnimationStart(jn1 jn1) {
    }
}
