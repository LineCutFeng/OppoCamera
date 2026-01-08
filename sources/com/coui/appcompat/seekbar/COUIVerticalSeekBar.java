package com.coui.appcompat.seekbar;

import android.animation.Animator;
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
import android.util.Log;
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
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.coui.appcompat.view.ViewUtil;
import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.f4l;
import com.oplus.aiunit.vision.gb5;
import com.oplus.aiunit.vision.h4l;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.n38;
import com.oplus.aiunit.vision.qm2;
import com.oplus.aiunit.vision.qy0;
import com.oplus.aiunit.vision.rm2;
import com.oplus.aiunit.vision.sm2;
import com.oplus.aiunit.vision.t4l;
import com.oplus.aiunit.vision.tm2;
import com.oplus.aiunit.vision.u4l;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.w28;
import com.oplus.aiunit.vision.yx0;
import com.oplus.aiunit.vision.zl2;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPath;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$string;
import com.support.seekbar.R$style;
import com.support.seekbar.R$styleable;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RequiresApi(api = 22)
/* loaded from: classes5.dex */
public class COUIVerticalSeekBar extends AbsSeekBar implements yx0, qy0 {
    private static final float BACKGROUND_RADIUS_SCALE = 6.0f;
    private static final long BUTTON_DEFORMATION_ANIM_DURATION = 350;
    private static final int DAMPING_DISTANCE = 20;
    private static final double DEFORMATION_FORMULA_CONSTANT = -11.5d;
    private static final int DURATION_150 = 150;
    private static final int DURATION_483 = 483;
    private static final int FAST_MOVE_VELOCITY = 95;
    private static final String HOLDER_SCALE = "HOLDER_SCALE";
    public static final int LOG_QUEUE_MAX_SIZE = 20;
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
    private static final String TAG = "COUIVerticalSeekBar";
    private static final float TEXT_SHADOW_DX = 0.0f;
    private static final float TEXT_SHADOW_DY = 8.0f;
    private static final float TEXT_SHADOW_RADIUS = 25.0f;
    private static final float TEXT_SIZE = 12.0f;
    private static final int TOUCH_ANIMATION_ENLARGE_DURATION = 183;
    public static final int TYPE_ENLARGE = 1;
    public static final int TYPE_NORMAL = 0;
    private static final int VELOCITY_COMPUTE_TIME = 100;
    protected int mBackgroundColor;
    protected ColorStateList mBackgroundColorStateList;
    protected float mBackgroundEnlargeScale;
    protected Paint mBackgroundPaint;
    private Path mBackgroundPath;
    protected float mBackgroundRadius;
    protected float mBackgroundRadiusEnlargeScale;
    protected Rect mBackgroundRect;
    protected float mBackgroundRoundCornerWeight;
    protected float mBackgroundWidth;
    private ValueAnimator mButtonDeformationAnimator;
    private Locale mCachedLocale;
    protected ValueAnimator mClickAnimator;
    protected Path mClipProgressPath;
    protected Rect mClipProgressRect;
    protected float mCurBackgroundRadius;
    protected float mCurBackgroundWidth;
    protected float mCurBottomDeformationValue;
    protected float mCurPaddingVertical;
    protected float mCurProgressRadius;
    protected float mCurProgressWidth;
    protected float mCurTopDeformationValue;
    protected float mCustomProgressAnimDuration;
    private Interpolator mCustomProgressAnimInterpolator;
    private float mDamping;
    private float mDefaultPaddingVertical;
    protected boolean mEnableAdaptiveVibrator;
    private boolean mEnableCustomEnlarge;
    protected boolean mEnableVibrator;
    private ValueAnimator mEnlargeAnimator;
    private float mFastMoveScaleOffsetY;
    private f4l mFastMoveSpring;
    private h4l mFastMoveSpringConfig;
    private w28 mFlingBehavior;
    private float mFlingDampingRatio;
    private float mFlingFrequency;
    private float mFlingLinearDamping;
    private n38 mFlingValueHolder;
    private float mFlingVelocity;
    private Paint.FontMetricsInt mFmi;
    private boolean mHasEnlarge;
    protected boolean mHasMotorVibrator;
    protected float mHeightBottomDeformedDownValue;
    protected float mHeightBottomDeformedUpValue;
    protected float mHeightTopDeformedDownValue;
    protected float mHeightTopDeformedUpValue;
    private boolean mHistoryLogEnable;
    private final Queue<String> mHistoryLogQueue;
    private float mHistorySeekBarHeight;
    private Drawable mInactiveTrackDrawable;
    private int mIncrement;
    private Interpolator mInterpolator;
    protected boolean mIsDragging;
    private boolean mIsPhysicsEnable;
    private boolean mIsProgressFull;
    private boolean mIsSupportDeformation;
    protected boolean mIsSupportSmoothRoundCorner;
    protected float mLastY;
    protected Object mLinearMotorVibrator;
    protected int mMax;
    private float mMaxBottomHeightDeformedValue;
    private int mMaxBottomMovingDistance;
    private int mMaxHeight;
    private float mMaxTopHeightDeformedValue;
    private int mMaxTopMovingDistance;
    private float mMaxWidthDeformedValue;
    protected int mMin;
    private int mMoveType;
    protected int mOldProgress;
    private OnDeformedListener mOnDeformedListener;
    private OnSeekBarChangeListener mOnSeekBarChangeListener;
    protected float mPaddingVertical;
    private NumberFormat mPercentFormat;
    private a3h mPhysicalAnimator;
    private float mPixPerProgress;
    protected int mProgress;
    protected int mProgressColor;
    protected ColorStateList mProgressColorStateList;
    private String mProgressContentDescription;
    protected float mProgressEnlargeScale;
    protected Paint mProgressPaint;
    protected float mProgressRadius;
    protected float mProgressRadiusEnlargeScale;
    protected Rect mProgressRect;
    protected float mProgressRoundCornerWeight;
    protected float mProgressWidth;
    private int mRealProgress;
    private int mRefreshStyle;
    private ValueAnimator mReleaseAnimator;
    protected float mScale;
    private final String mSeekBarRoleDescription;
    private int mSeekbarMinWidth;
    protected boolean mShowProgress;
    private boolean mShowText;
    protected boolean mShowThumb;
    private boolean mStartDragging;
    protected Rect mTempRect;
    private int mTextColor;
    private String mTextContent;
    private TextDrawable mTextDrawable;
    protected float mTextMarginTop;
    private TextPaint mTextPaint;
    private Bitmap mThumbBitmap;
    protected int mThumbColor;
    protected ColorStateList mThumbColorStateList;
    protected float mThumbOutRadius;
    protected float mThumbOutRoundCornerWeight;
    protected float mThumbOutWidth;
    protected Paint mThumbPaint;
    private float mThumbPosition;
    protected float mTouchDownY;
    protected ValueAnimator mTouchEnlargeAnimator;
    protected ValueAnimator mTouchReleaseAnimator;
    protected int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    protected float mVerticalPaddingScale;
    private ExecutorService mVibratorExecutor;
    private float mWidthDeformedValue;
    private static final Interpolator THUMB_ANIMATE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final Interpolator PROGRESS_SCALE_INTERPOLATOR = new COUIEaseInterpolator();

    /* loaded from: classes5.dex */
    public interface OnSeekBarChangeListener {
        void onProgressChanged(COUIVerticalSeekBar cOUIVerticalSeekBar, int i, boolean z);

        void onStartTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar);

        void onStopTrackingTouch(COUIVerticalSeekBar cOUIVerticalSeekBar);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.SavedState.1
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

    public COUIVerticalSeekBar(Context context) {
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
        return MAX_MOVE_DAMPING;
    }

    private void calculateFlingDeformationValue(float f) {
        if (f > 1.0f) {
            double d = (double) (f - 1.0f);
            this.mHeightBottomDeformedUpValue = computeValue(d, (float) this.mMaxBottomMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, ((float) this.mMaxTopMovingDistance) + this.mMaxTopHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (f < 0.0f) {
            double abs = (double) Math.abs(f);
            this.mHeightTopDeformedDownValue = computeValue(abs, (float) this.mMaxTopMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(abs, ((float) this.mMaxBottomMovingDistance) + this.mMaxBottomHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(abs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else {
            resetDeformationValue();
        }
    }

    private void calculateTouchDeformationValue() {
        float f = this.mScale;
        if (f >= 1.0f) {
            double d = (double) ((f - 1.0f) / 5.0f);
            this.mHeightBottomDeformedUpValue = computeValue(d, (float) this.mMaxBottomMovingDistance);
            this.mHeightTopDeformedUpValue = computeValue(d, ((float) this.mMaxTopMovingDistance) + this.mMaxTopHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(d, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        } else if (f <= 0.0f) {
            double abs = (double) (Math.abs(f) / 5.0f);
            this.mHeightTopDeformedDownValue = computeValue(abs, (float) this.mMaxTopMovingDistance);
            this.mHeightBottomDeformedDownValue = computeValue(abs, ((float) this.mMaxBottomMovingDistance) + this.mMaxBottomHeightDeformedValue);
            this.mWidthDeformedValue = computeValue(abs, this.mMaxWidthDeformedValue);
            heightDeformedChanged();
        }
    }

    private void cancelAnim(ValueAnimator valueAnimator) {
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
    }

    private void clearDeformationValue() {
        int i = this.mProgress;
        if (i > this.mMin && i < this.mMax) {
            resetDeformationValue();
        }
    }

    private float computeValue(double d, float f) {
        return (float) ((int) ((1.0d - Math.exp(d * DEFORMATION_FORMULA_CONSTANT)) * ((double) f)));
    }

    private ValueAnimator createClickAnimator(final boolean z) {
        Interpolator interpolator;
        ValueAnimator valueAnimator = new ValueAnimator();
        if (z || (interpolator = this.mCustomProgressAnimInterpolator) == null) {
            valueAnimator.setInterpolator(THUMB_ANIMATE_INTERPOLATOR);
        } else {
            valueAnimator.setInterpolator(interpolator);
        }
        valueAnimator.addUpdateListener(new tm2(this, 0));
        valueAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (COUIVerticalSeekBar.this.mOnSeekBarChangeListener != null) {
                    OnSeekBarChangeListener onSeekBarChangeListener = COUIVerticalSeekBar.this.mOnSeekBarChangeListener;
                    COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                    onSeekBarChangeListener.onProgressChanged(cOUIVerticalSeekBar, cOUIVerticalSeekBar.mRealProgress, z);
                }
                COUIVerticalSeekBar.this.onStopTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUIVerticalSeekBar.this.mOnSeekBarChangeListener != null) {
                    OnSeekBarChangeListener onSeekBarChangeListener = COUIVerticalSeekBar.this.mOnSeekBarChangeListener;
                    COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                    onSeekBarChangeListener.onProgressChanged(cOUIVerticalSeekBar, cOUIVerticalSeekBar.mRealProgress, z);
                }
                COUIVerticalSeekBar.this.onStopTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIVerticalSeekBar.this.onStartTrackingTouch(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        return valueAnimator;
    }

    private Paint createPaint() {
        Paint paint = new Paint(1);
        paint.setDither(true);
        return paint;
    }

    private void drawBackgroundByClip(Canvas canvas, boolean z) {
        this.mBackgroundPath.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.mBackgroundPath);
            Rect rect = this.mBackgroundRect;
            float f = this.mCurBackgroundRadius;
            oplusPath.addSmoothRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f, f, this.mProgressRoundCornerWeight, Path.Direction.CCW);
        } else {
            Path path = this.mBackgroundPath;
            Rect rect2 = this.mBackgroundRect;
            float f2 = (float) rect2.bottom;
            float f3 = this.mCurBackgroundRadius;
            path.addRoundRect((float) rect2.left, (float) rect2.top, (float) rect2.right, f2, f3, f3, Path.Direction.CCW);
        }
        canvas.save();
        canvas.clipPath(this.mBackgroundPath);
        this.mInactiveTrackDrawable.draw(canvas);
        canvas.restore();
    }

    private void drawBackgroundByPaint(Canvas canvas, boolean z) {
        this.mBackgroundPaint.setColor(this.mBackgroundColor);
        if (z) {
            OplusCanvas oplusCanvas = new OplusCanvas(canvas);
            Rect rect = this.mBackgroundRect;
            float f = this.mCurBackgroundRadius;
            oplusCanvas.drawSmoothRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f, f, this.mBackgroundPaint, this.mBackgroundRoundCornerWeight);
            return;
        }
        Rect rect2 = this.mBackgroundRect;
        float f2 = this.mCurBackgroundRadius;
        canvas.drawRoundRect((float) rect2.left, (float) rect2.top, (float) rect2.right, (float) rect2.bottom, f2, f2, this.mBackgroundPaint);
    }

    private void drawProgress(Canvas canvas) {
        boolean z;
        if (!this.mIsSupportSmoothRoundCorner || this.mProgressRoundCornerWeight == 0.0f) {
            z = false;
        } else {
            z = true;
        }
        this.mProgressPaint.setColor(this.mProgressColor);
        this.mClipProgressPath.reset();
        if (z) {
            OplusPath oplusPath = new OplusPath(this.mClipProgressPath);
            Rect rect = this.mClipProgressRect;
            float f = this.mCurProgressRadius;
            oplusPath.addSmoothRoundRect((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom, f, f, this.mProgressRoundCornerWeight, Path.Direction.CCW);
        } else {
            Path path = this.mClipProgressPath;
            Rect rect2 = this.mClipProgressRect;
            float f2 = this.mCurProgressRadius;
            path.addRoundRect((float) rect2.left, (float) rect2.top, (float) rect2.right, (float) rect2.bottom, f2, f2, Path.Direction.CCW);
        }
        canvas.save();
        canvas.clipPath(this.mClipProgressPath);
        if (this.mShowThumb) {
            Rect rect3 = this.mProgressRect;
            float f3 = this.mThumbOutWidth;
            int i = (int) (((float) rect3.top) - (f3 / 2.0f));
            rect3.top = i;
            int i2 = (int) ((f3 / 2.0f) + ((float) rect3.bottom));
            rect3.bottom = i2;
            if (z) {
                OplusCanvas oplusCanvas = new OplusCanvas(canvas);
                Rect rect4 = this.mProgressRect;
                float f4 = this.mCurProgressRadius;
                oplusCanvas.drawSmoothRoundRect((float) rect4.left, (float) rect4.top, (float) rect4.right, (float) rect4.bottom, f4, f4, this.mProgressPaint, this.mProgressRoundCornerWeight);
            } else {
                float f5 = this.mCurProgressRadius;
                canvas.drawRoundRect((float) rect3.left, (float) i, (float) rect3.right, (float) i2, f5, f5, this.mProgressPaint);
            }
        } else {
            canvas.drawRect(this.mProgressRect, this.mProgressPaint);
        }
        canvas.restore();
    }

    private void drawText(Canvas canvas) {
        if (!TextUtils.isEmpty(this.mTextContent)) {
            float measureText = this.mTextPaint.measureText(this.mTextContent);
            float f = ((this.mTextMarginTop - ((float) this.mFmi.ascent)) + this.mHeightTopDeformedDownValue) - this.mHeightTopDeformedUpValue;
            canvas.drawText(this.mTextContent, (((float) getWidth()) - measureText) / 2.0f, f, this.mTextPaint);
        }
    }

    private void drawThumb(Canvas canvas) {
        Bitmap bitmap;
        float f = this.mThumbPosition;
        float f2 = this.mThumbOutWidth;
        float f3 = f - (f2 / 2.0f);
        float f4 = (f2 / 2.0f) + f;
        int seekBarCenterX = getSeekBarCenterX();
        if (getThumb() == null || (bitmap = this.mThumbBitmap) == null) {
            this.mThumbPaint.setColor(this.mThumbColor);
            if (!this.mIsSupportSmoothRoundCorner || this.mThumbOutRoundCornerWeight == 0.0f) {
                float f5 = (float) seekBarCenterX;
                float f6 = this.mThumbOutWidth;
                float f7 = this.mThumbOutRadius;
                canvas.drawRoundRect(f5 - (f6 / 2.0f), f3, (f6 / 2.0f) + f5, f4, f7, f7, this.mThumbPaint);
                return;
            }
            OplusCanvas oplusCanvas = new OplusCanvas(canvas);
            float f8 = (float) seekBarCenterX;
            float f9 = this.mThumbOutWidth;
            float f10 = this.mThumbOutRadius;
            oplusCanvas.drawSmoothRoundRect(f8 - (f9 / 2.0f), f3, (f9 / 2.0f) + f8, f4, f10, f10, this.mThumbPaint, this.mThumbOutRoundCornerWeight);
            return;
        }
        canvas.drawBitmap(bitmap, ((float) seekBarCenterX) - (this.mThumbOutWidth / 2.0f), f3, this.mThumbPaint);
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
            f = ((this.mBackgroundRadius * this.mBackgroundRadiusEnlargeScale) + ((float) getResources().getDimensionPixelSize(R$dimen.coui_vertical_seekbar_progress_pressed_padding_vertical))) / this.mPaddingVertical;
        }
        this.mVerticalPaddingScale = f;
        float f2 = this.mProgressRadius;
        this.mCurProgressRadius = f2;
        this.mCurBackgroundRadius = this.mBackgroundRadius;
        this.mThumbOutRadius = f2 * this.mProgressRadiusEnlargeScale;
        this.mThumbOutRoundCornerWeight = this.mProgressRoundCornerWeight;
        float f3 = this.mProgressWidth;
        this.mCurProgressWidth = f3;
        this.mCurBackgroundWidth = this.mBackgroundWidth;
        this.mThumbOutWidth = f3 * this.mProgressEnlargeScale;
        this.mCurPaddingVertical = this.mPaddingVertical;
        COUILog.i(TAG, "COUIVerticalSeekBar ensureSize : mIsProgressFull:" + this.mIsProgressFull + ",mBackgroundRadius:" + this.mBackgroundRadius + ",mBackgroundWidth:" + this.mBackgroundWidth + ",mBackgroundEnlargeScale" + this.mBackgroundEnlargeScale + ",mProgressRadius:" + this.mProgressRadius + ",mProgressWidth:" + this.mProgressWidth + ",mProgressEnlargeScale" + this.mProgressEnlargeScale + ",mPaddingVertical" + this.mPaddingVertical);
        updateBehavior();
        updatePixPerProgress();
        initAnimation();
    }

    private void executeEnlargeAnim(long j, Interpolator interpolator) {
        if (this.mEnlargeAnimator == null) {
            ValueAnimator enlargeAnimator = getEnlargeAnimator(j, interpolator);
            this.mEnlargeAnimator = enlargeAnimator;
            enlargeAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.4
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    COUIVerticalSeekBar.this.mHasEnlarge = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }
            });
        }
        setEnlargeAnimatorValues(this.mEnlargeAnimator);
        this.mEnlargeAnimator.start();
    }

    private void executeReleaseAnim(long j, Interpolator interpolator) {
        if (this.mReleaseAnimator == null) {
            this.mReleaseAnimator = getReleaseAnimator(j, interpolator);
        }
        setReleaseAnimatorValues(this.mReleaseAnimator);
        this.mHasEnlarge = false;
        this.mReleaseAnimator.start();
    }

    private void flingBehaviorAfterDeformationDrag() {
        if (this.mFlingValueHolder != null && this.mFlingBehavior != null && this.mIsSupportDeformation) {
            float f = this.mScale;
            float f2 = 0.0f;
            if (f > 1.0f || f < 0.0f) {
                float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
                int i = this.mMax - this.mMin;
                if (i > 0) {
                    f2 = normalSeekBarHeightFloat / ((float) i);
                }
                float deformationFlingScale = getDeformationFlingScale();
                float f3 = ((float) i) * deformationFlingScale * f2;
                this.mFlingValueHolder.b(f3);
                this.mFlingBehavior.C();
                COUILog.i(TAG, "flingBehaviorAfterDeformationDrag ** range = " + i + " height = " + normalSeekBarHeightFloat + " pixPerProgress = " + f2 + " scale = " + deformationFlingScale + " startValue = " + f3);
            }
        }
    }

    private void flingBehaviorAfterEndDrag(float f) {
        float f2;
        if (this.mFlingValueHolder != null && this.mFlingBehavior != null) {
            float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
            int i = this.mMax;
            int i2 = this.mMin;
            int i3 = i - i2;
            if (i3 > 0) {
                f2 = normalSeekBarHeightFloat / ((float) i3);
            } else {
                f2 = 0.0f;
            }
            if (this.mIsSupportDeformation) {
                float deformationFlingScale = getDeformationFlingScale();
                float f3 = ((float) i3) * deformationFlingScale * f2;
                this.mFlingValueHolder.b(f3);
                StringBuilder sb = new StringBuilder("flingBehaviorAfterEndDrag ** range = ");
                sb.append(i3);
                sb.append(" height = ");
                zl2.a(sb, normalSeekBarHeightFloat, " pixPerProgress = ", f2, " scale = ");
                zl2.a(sb, deformationFlingScale, " startValue = ", f3, " velocity = ");
                sb.append(f);
                COUILog.i(TAG, sb.toString());
            } else {
                this.mFlingValueHolder.b(((float) (this.mProgress - i2)) * f2);
            }
            this.mFlingBehavior.D(-f);
        }
    }

    /* access modifiers changed from: private */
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

    private ValueAnimator getButtonDeformationAnimator() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.addUpdateListener(new sm2(this, 0));
        return valueAnimator;
    }

    private void getCurAnimatorValues(ValueAnimator valueAnimator) {
        this.mCurProgressRadius = (float) ((int) ((Float) valueAnimator.getAnimatedValue("progressRadius")).floatValue());
        this.mCurBackgroundRadius = (float) ((int) ((Float) valueAnimator.getAnimatedValue("backgroundRadius")).floatValue());
        this.mCurProgressWidth = (float) ((int) ((Float) valueAnimator.getAnimatedValue("progressWidth")).floatValue());
        this.mCurBackgroundWidth = (float) ((int) ((Float) valueAnimator.getAnimatedValue("backgroundWidth")).floatValue());
        this.mCurPaddingVertical = ((Float) valueAnimator.getAnimatedValue("animatePadding")).floatValue();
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
        valueAnimator.addUpdateListener(new rm2(this, 0));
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
        return this.mHeightBottomDeformedDownValue - this.mHeightBottomDeformedUpValue;
    }

    private float getHeightTopDeformedValue() {
        return this.mHeightTopDeformedDownValue - this.mHeightTopDeformedUpValue;
    }

    private int getNormalSeekBarHeight() {
        return (int) getNormalSeekBarHeightFloat();
    }

    private float getNormalSeekBarHeightFloat() {
        return ((float) ((getHeight() - getPaddingTop()) - getPaddingBottom())) - (this.mPaddingVertical * 2.0f);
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
        valueAnimator.addUpdateListener(new qm2(this, 0));
        return valueAnimator;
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
            this.mFastMoveSpring.a(new t4l() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.2
                @Override // com.oplus.aiunit.vision.t4l
                public void onSpringUpdate(f4l f4l) {
                    if (((double) COUIVerticalSeekBar.this.mFastMoveScaleOffsetY) != f4l.f) {
                        if (COUIVerticalSeekBar.this.isEnabled()) {
                            COUIVerticalSeekBar.this.mFastMoveScaleOffsetY = (float) f4l.c.f3991a;
                        } else {
                            COUIVerticalSeekBar.this.mFastMoveScaleOffsetY = 0.0f;
                        }
                        COUIVerticalSeekBar.this.invalidate();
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
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        this.mHistorySeekBarHeight = normalSeekBarHeightFloat;
        String str = "COUIVerticalSeekBar initPhysicsAnimator : setActiveFrame:" + normalSeekBarHeightFloat + ",mPaddingVertical = " + this.mPaddingVertical + ",Thread_name = " + Thread.currentThread().getName() + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        COUILog.i(TAG, str);
        updateParameter(str);
        w28 w28 = new w28(normalSeekBarHeightFloat);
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
        this.mBackgroundColor = getColor(this, this.mBackgroundColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
        ColorStateList colorStateList = this.mProgressColorStateList;
        Context context = getContext();
        int i = R$color.coui_seekbar_progress_color_normal;
        this.mProgressColor = getColor(this, colorStateList, COUIContextUtil.getColor(context, i));
        this.mThumbColor = getColor(this, this.mThumbColorStateList, COUIContextUtil.getColor(getContext(), i));
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
                accessibilityNodeInfoCompat.setRangeInfo(AccessibilityNodeInfoCompat.RangeInfoCompat.obtain(1, (float) COUIVerticalSeekBar.this.getMin(), (float) COUIVerticalSeekBar.this.getMax(), (float) COUIVerticalSeekBar.this.getProgress()));
                accessibilityNodeInfoCompat.setRoleDescription(COUIVerticalSeekBar.this.mSeekBarRoleDescription);
                COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                accessibilityNodeInfoCompat.setStateDescription(cOUIVerticalSeekBar.formatStateDescription(cOUIVerticalSeekBar.getProgress()));
                if (COUIVerticalSeekBar.this.isEnabled()) {
                    int progress = COUIVerticalSeekBar.this.getProgress();
                    if (progress > COUIVerticalSeekBar.this.getMin()) {
                        accessibilityNodeInfoCompat.addAction(8192);
                    }
                    if (progress < COUIVerticalSeekBar.this.getMax()) {
                        accessibilityNodeInfoCompat.addAction(4096);
                    }
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(@NonNull View view, int i2, Bundle bundle) {
                if (!COUIVerticalSeekBar.this.isEnabled()) {
                    return false;
                }
                if (i2 == 4096) {
                    COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                    cOUIVerticalSeekBar.setProgress(COUIVerticalSeekBar.this.mIncrement + cOUIVerticalSeekBar.getProgress(), false, true);
                    COUIVerticalSeekBar cOUIVerticalSeekBar2 = COUIVerticalSeekBar.this;
                    cOUIVerticalSeekBar2.announceForAccessibility(cOUIVerticalSeekBar2.formatStateDescription(cOUIVerticalSeekBar2.getProgress()));
                    return true;
                } else if (i2 != 8192) {
                    return super.performAccessibilityAction(view, i2, bundle);
                } else {
                    COUIVerticalSeekBar cOUIVerticalSeekBar3 = COUIVerticalSeekBar.this;
                    cOUIVerticalSeekBar3.setProgress(cOUIVerticalSeekBar3.getProgress() - COUIVerticalSeekBar.this.mIncrement, false, true);
                    COUIVerticalSeekBar cOUIVerticalSeekBar4 = COUIVerticalSeekBar.this;
                    cOUIVerticalSeekBar4.announceForAccessibility(cOUIVerticalSeekBar4.formatStateDescription(cOUIVerticalSeekBar4.getProgress()));
                    return true;
                }
            }
        });
        this.mBackgroundPaint = createPaint();
        this.mProgressPaint = createPaint();
        this.mThumbPaint = createPaint();
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.setTextSize((float) getResources().getDimensionPixelSize(R$dimen.coui_seekbar_text_size));
        refreshTextColor();
        this.mTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        this.mFmi = this.mTextPaint.getFontMetricsInt();
    }

    private void invalidateProgress(MotionEvent motionEvent) {
        float f;
        float y = motionEvent.getY();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f2 = this.mCurProgressRadius;
        float f3 = (2.0f * f2) + seekBarHeightFloat;
        float f4 = this.mCurPaddingVertical - f2;
        if (f3 > 0.0f) {
            f = ((((float) (getHeight() - getPaddingBottom())) - f4) - y) / f3;
        } else {
            f = 0.0f;
        }
        this.mScale = Math.max(0.0f, Math.min(f, 1.0f));
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) (getMax() - getMin()))) + ((float) getMin())));
        int i = this.mRealProgress;
        setLocalProgress(progressLimit);
        invalidate();
        int i2 = this.mRealProgress;
        if (i != i2) {
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(this, i2, true);
            }
            performFeedback();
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

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createClickAnimator$0(ValueAnimator valueAnimator) {
        float f = 0.0f;
        if (this.mPixPerProgress > 0.0f) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            setLocalProgress((int) (floatValue / this.mPixPerProgress));
            if (getSeekBarHeightFloat() > 0.0f) {
                f = (floatValue - (((float) this.mMin) * this.mPixPerProgress)) / getSeekBarHeightFloat();
            }
            this.mScale = f;
            invalidate();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getButtonDeformationAnimator$1(ValueAnimator valueAnimator) {
        setTouchScale(((Float) valueAnimator.getAnimatedValue(HOLDER_SCALE)).floatValue());
        setLocalProgress(getProgressLimit(Math.round(((float) (this.mMax - this.mMin)) * this.mScale) + this.mMin));
        invalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getEnlargeAnimator$2(ValueAnimator valueAnimator) {
        getCurAnimatorValues(valueAnimator);
        invalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getReleaseAnimator$3(ValueAnimator valueAnimator) {
        getCurAnimatorValues(valueAnimator);
        invalidate();
    }

    private void logOnAnimationEnd(jn1 jn1) {
        Float h = jn1.h();
        if (h != null) {
            float floatValue = h.floatValue();
            float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
            float f = 0.0f;
            if (normalSeekBarHeightFloat > 0.0f) {
                f = floatValue / normalSeekBarHeightFloat;
            }
            StringBuilder a2 = d0f.a("logOnAnimationEnd ** flingValue = ", floatValue, " height = ", normalSeekBarHeightFloat, " scale = ");
            a2.append(f);
            a2.append(" mScale = ");
            a2.append(this.mScale);
            a2.append(" mClipProgressRect = ");
            a2.append(this.mClipProgressRect.toString());
            a2.append(" mBackgroundRect = ");
            a2.append(this.mBackgroundRect.toString());
            a2.append(" mProgressRect = ");
            a2.append(this.mProgressRect.toString());
            COUILog.i(TAG, a2.toString());
            printLogHistory();
        }
    }

    private void printLogHistory() {
        if (this.mHistoryLogQueue.isEmpty()) {
            Log.d(TAG, "No parameter history available.");
            return;
        }
        StringBuilder sb = new StringBuilder("Parameter Log History:\n");
        for (String str : this.mHistoryLogQueue) {
            sb.append("-> ");
            sb.append((Object) str);
            sb.append('\n');
        }
        COUILog.i(TAG, sb.toString());
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void refreshTextColor() {
        this.mTextPaint.setColor(this.mTextColor);
        this.mTextPaint.setShadowLayer(TEXT_SHADOW_RADIUS, 0.0f, 8.0f, this.mTextColor);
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
            this.mProgressWidth = this.mBackgroundWidth;
            this.mProgressEnlargeScale = this.mBackgroundEnlargeScale;
            this.mProgressRadiusEnlargeScale = this.mBackgroundRadiusEnlargeScale;
        }
    }

    private void setBackgroundRect(int i) {
        float paddingTop = (((float) getPaddingTop()) + this.mCurPaddingVertical) - this.mCurBackgroundRadius;
        float height = (((float) (getHeight() - getPaddingBottom())) - this.mCurPaddingVertical) + this.mCurBackgroundRadius;
        Rect rect = this.mBackgroundRect;
        float f = (float) i;
        float f2 = this.mCurBackgroundWidth;
        float f3 = this.mWidthDeformedValue;
        rect.set((int) (f - ((f2 / 2.0f) - f3)), (int) ((paddingTop - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue), (int) (((f2 / 2.0f) - f3) + f), (int) ((height - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue));
    }

    private void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = kw5.a(f, 1.0f, 5.0f, 1.0f);
        } else if (f < 0.0f) {
            f *= 5.0f;
        }
        this.mScale = Math.max(-1.0f, Math.min(f, 2.0f));
    }

    private void setDrawableBounds(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        if (this.mIsSupportDeformation) {
            drawable.setBounds(0, -(this.mMaxTopMovingDistance + ((int) Math.ceil((double) this.mMaxTopHeightDeformedValue))), getWidth(), getHeight() + this.mMaxBottomMovingDistance + ((int) Math.ceil((double) this.mMaxBottomHeightDeformedValue)));
            return;
        }
        drawable.setBounds(0, 0, getWidth(), getHeight());
    }

    private void setEnlargeAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.mCurProgressRadius, this.mProgressRadius * this.mProgressRadiusEnlargeScale), PropertyValuesHolder.ofFloat("backgroundRadius", this.mCurBackgroundRadius, this.mBackgroundRadius * this.mBackgroundRadiusEnlargeScale), PropertyValuesHolder.ofFloat("progressWidth", this.mCurProgressWidth, this.mProgressWidth * this.mProgressEnlargeScale), PropertyValuesHolder.ofFloat("backgroundWidth", this.mCurBackgroundWidth, this.mBackgroundWidth * this.mBackgroundEnlargeScale), PropertyValuesHolder.ofFloat("animatePadding", this.mCurPaddingVertical, this.mPaddingVertical * this.mVerticalPaddingScale));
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

    private void setProgressRect(int i, float f, float f2) {
        Rect rect = this.mProgressRect;
        float f3 = (float) i;
        float f4 = this.mCurProgressWidth;
        float f5 = this.mWidthDeformedValue;
        float f6 = f - this.mHeightTopDeformedUpValue;
        float f7 = this.mHeightBottomDeformedDownValue;
        rect.set((int) (f3 - ((f4 / 2.0f) - f5)), (int) (f6 + f7), (int) (((f4 / 2.0f) - f5) + f3), (int) ((f2 - this.mHeightBottomDeformedUpValue) + f7));
    }

    private void setReleaseAnimatorValues(ValueAnimator valueAnimator) {
        valueAnimator.setValues(PropertyValuesHolder.ofFloat("progressRadius", this.mCurProgressRadius, this.mProgressRadius), PropertyValuesHolder.ofFloat("backgroundRadius", this.mCurBackgroundRadius, this.mBackgroundRadius), PropertyValuesHolder.ofFloat("progressWidth", this.mCurProgressWidth, this.mProgressWidth), PropertyValuesHolder.ofFloat("backgroundWidth", this.mCurBackgroundWidth, this.mBackgroundWidth), PropertyValuesHolder.ofFloat("animatePadding", this.mCurPaddingVertical, this.mPaddingVertical));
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

    private void startFastMoveAnimation(float f) {
        f4l fastMoveSpring = getFastMoveSpring();
        if (fastMoveSpring.c.f3991a == fastMoveSpring.f) {
            int i = this.mMax - this.mMin;
            if (f <= -95.0f) {
                float f2 = (float) this.mProgress;
                float f3 = (float) i;
                if (f2 <= MAX_FAST_MOVE_PERCENT * f3 && f2 >= f3 * 0.05f) {
                    fastMoveSpring.e(1.0d);
                }
            } else if (f >= 95.0f) {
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

    private void trackTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        int i = this.mMax - this.mMin;
        float calculateDamping = (this.mLastY - y) * calculateDamping();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f = 0.0f;
        if (i > 0 && seekBarHeightFloat > 0.0f) {
            f = (((float) this.mProgress) / ((float) i)) + (calculateDamping / seekBarHeightFloat);
        }
        setTouchScale(f);
        int progressLimit = getProgressLimit(Math.round((this.mScale * ((float) i)) + ((float) getMin())));
        int i2 = this.mProgress;
        int i3 = this.mRealProgress;
        setLocalProgress(progressLimit);
        invalidate();
        if (i2 != this.mProgress) {
            this.mLastY = y;
            int i4 = this.mRealProgress;
            if (i3 != i4) {
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.onProgressChanged(this, i4, true);
                }
                performFeedback();
            }
        }
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(100);
            startFastMoveAnimation(this.mVelocityTracker.getYVelocity());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void trackTouchEventByFinger(android.view.MotionEvent r6) {
        /*
            r5 = this;
            float r0 = r5.mLastY
            float r6 = r6.getY()
            float r6 = r0 - r6
            float r1 = r5.calculateDamping()
            float r6 = r6 * r1
            float r0 = r0 - r6
            int r6 = java.lang.Math.round(r0)
            int r0 = r5.getHeight()
            int r1 = r5.getPaddingTop()
            int r0 = r0 - r1
            int r1 = r5.getPaddingBottom()
            int r0 = r0 - r1
            int r1 = r5.getHeight()
            int r2 = r5.getPaddingBottom()
            int r1 = r1 - r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r6 <= r1) goto L_0x0030
        L_0x002e:
            r1 = r3
            goto L_0x0047
        L_0x0030:
            int r1 = r5.getPaddingTop()
            if (r6 >= r1) goto L_0x0038
            r1 = r2
            goto L_0x0047
        L_0x0038:
            if (r0 <= 0) goto L_0x002e
            int r1 = r5.getHeight()
            int r4 = r5.getPaddingBottom()
            int r1 = r1 - r4
            int r1 = r1 - r6
            float r1 = (float) r1
            float r0 = (float) r0
            float r1 = r1 / r0
        L_0x0047:
            float r0 = java.lang.Math.min(r1, r2)
            float r0 = java.lang.Math.max(r3, r0)
            r5.mScale = r0
            int r0 = r5.getMax()
            int r1 = r5.getMin()
            int r0 = r0 - r1
            float r1 = r5.mScale
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = r5.getMin()
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = java.lang.Math.round(r1)
            int r0 = r5.getProgressLimit(r0)
            int r1 = r5.mProgress
            int r2 = r5.mRealProgress
            r5.setLocalProgress(r0)
            r5.invalidate()
            int r0 = r5.mProgress
            if (r1 == r0) goto L_0x008c
            float r6 = (float) r6
            r5.mLastY = r6
            int r6 = r5.mRealProgress
            if (r2 == r6) goto L_0x008c
            com.coui.appcompat.seekbar.COUIVerticalSeekBar$OnSeekBarChangeListener r0 = r5.mOnSeekBarChangeListener
            if (r0 == 0) goto L_0x0089
            r1 = 1
            r0.onProgressChanged(r5, r6, r1)
        L_0x0089:
            r5.performFeedback()
        L_0x008c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUIVerticalSeekBar.trackTouchEventByFinger(android.view.MotionEvent):void");
    }

    private void updateBehavior() {
        w28 w28;
        float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
        String str = "updateBehavior * normalSeekBarHeight = " + normalSeekBarHeightFloat + ",mPaddingVertical = " + this.mPaddingVertical + ",mIsPhysicsEnable = " + this.mIsPhysicsEnable + ",mPhysicalAnimator = " + this.mPhysicalAnimator + ",mFlingBehavior = " + this.mFlingBehavior + ",Thread_name = " + Thread.currentThread().getName() + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        COUILog.i(TAG, str);
        updateParameter(str);
        if (this.mIsPhysicsEnable && this.mPhysicalAnimator != null && (w28 = this.mFlingBehavior) != null) {
            this.mHistorySeekBarHeight = normalSeekBarHeightFloat;
            w28.A(new RectF(0.0f, 0.0f, normalSeekBarHeightFloat, normalSeekBarHeightFloat));
        }
    }

    private void updateParameter(String str) {
        if (this.mHistoryLogEnable) {
            this.mHistoryLogQueue.offer(str);
            while (this.mHistoryLogQueue.size() > 20) {
                this.mHistoryLogQueue.poll();
            }
        }
    }

    private void updatePixPerProgress() {
        float f;
        float seekBarHeightFloat = getSeekBarHeightFloat();
        int i = this.mMax - this.mMin;
        if (i > 0) {
            f = seekBarHeightFloat / ((float) i);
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
    }

    public void animForClick(float f) {
        float seekBarHeightFloat = getSeekBarHeightFloat();
        float f2 = this.mCurProgressRadius;
        float f3 = (2.0f * f2) + seekBarHeightFloat;
        float f4 = this.mCurPaddingVertical - f2;
        float f5 = 0.0f;
        if (f3 > 0.0f) {
            f5 = ((((float) (getHeight() - getPaddingBottom())) - f4) - f) / f3;
        }
        startTransitionAnim(getProgressLimit(Math.round((f5 * ((float) (getMax() - getMin()))) + ((float) getMin()))), true);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        int seekBarCenterX = getSeekBarCenterX();
        float seekBarHeightFloat = getSeekBarHeightFloat();
        if (!this.mShowThumb) {
            float f5 = this.mCurPaddingVertical;
            float f6 = this.mCurProgressRadius;
            f3 = f5 - f6;
            f2 = (f6 * 2.0f) + seekBarHeightFloat;
            f4 = f3;
            f = f2;
        } else {
            float f7 = this.mCurPaddingVertical;
            float f8 = this.mThumbOutWidth;
            float f9 = this.mThumbOutRadius;
            float f10 = ((f8 / 2.0f) - f9) + f7;
            f2 = seekBarHeightFloat - (f8 - (f9 * 2.0f));
            float f11 = this.mCurProgressRadius;
            f = seekBarHeightFloat + (f11 * 2.0f);
            f4 = f7 - f11;
            f3 = f10;
        }
        Rect rect = this.mClipProgressRect;
        float f12 = (float) seekBarCenterX;
        float f13 = this.mCurProgressWidth;
        float f14 = this.mWidthDeformedValue;
        rect.left = (int) ((f12 - (f13 / 2.0f)) + f14);
        rect.right = (int) (((f13 / 2.0f) + f12) - f14);
        float paddingTop = ((float) getPaddingTop()) + f3 + f2;
        float realScale = paddingTop - (getRealScale(this.mScale) * f2);
        this.mThumbPosition = realScale;
        float paddingTop2 = ((float) getPaddingTop()) + f4;
        float f15 = this.mHeightTopDeformedDownValue;
        float f16 = this.mHeightTopDeformedUpValue;
        float f17 = (paddingTop2 + f15) - f16;
        Rect rect2 = this.mClipProgressRect;
        rect2.top = (int) f17;
        rect2.bottom = (int) (((((f17 + f) + f16) - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue) - f15);
        setBackgroundRect(seekBarCenterX);
        setProgressRect(seekBarCenterX, realScale, paddingTop);
        super.draw(canvas);
    }

    public void drawActiveTrack(Canvas canvas) {
        if (this.mShowProgress) {
            drawProgress(canvas);
        }
        if (this.mShowThumb) {
            drawThumb(canvas);
        }
        if (this.mShowText) {
            drawText(canvas);
        }
    }

    public void drawInactiveTrack(Canvas canvas) {
        boolean z;
        if (!this.mIsSupportSmoothRoundCorner || this.mBackgroundRoundCornerWeight == 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (this.mInactiveTrackDrawable != null) {
            drawBackgroundByClip(canvas, z);
        } else {
            drawBackgroundByPaint(canvas, z);
        }
    }

    public void endCustomDeformation() {
        cancelAnim(this.mButtonDeformationAnimator);
        setTouchScale(Math.max(0.0f, Math.min(this.mScale, 1.0f)));
        setLocalProgress(getProgressLimit(Math.round(((float) (this.mMax - this.mMin)) * this.mScale) + this.mMin));
        invalidate();
    }

    public void endEnlargeAnim() {
        ValueAnimator valueAnimator = this.mEnlargeAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mEnlargeAnimator.end();
        }
        ValueAnimator valueAnimator2 = this.mReleaseAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mReleaseAnimator.end();
        }
    }

    @SuppressLint({"RestrictedApi"})
    public void ensureLabelsRemoved() {
        if (ViewUtil.getContentViewOverlay(this) != null) {
            ViewUtil.getContentViewOverlay(this).remove(this.mTextDrawable);
        }
    }

    public Paint getBackgroundPaint() {
        return this.mBackgroundPaint;
    }

    public int getColor(View view, ColorStateList colorStateList, int i) {
        if (colorStateList == null) {
            return i;
        }
        return colorStateList.getColorForState(view.getDrawableState(), i);
    }

    public boolean getHasEnlarge() {
        return this.mHasEnlarge;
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

    public Paint getProgressPaint() {
        return this.mProgressPaint;
    }

    public int getSeekBarCenterX() {
        return getPaddingStart() + (((getWidth() - getPaddingStart()) - getPaddingEnd()) >> 1);
    }

    public int getSeekBarHeight() {
        return (int) getSeekBarHeightFloat();
    }

    public float getSeekBarHeightFloat() {
        return ((float) ((getHeight() - getPaddingTop()) - getPaddingBottom())) - (this.mCurPaddingVertical * 2.0f);
    }

    public Paint getThumbPaint() {
        return this.mThumbPaint;
    }

    public void handleMotionEventDown(MotionEvent motionEvent) {
        this.mTouchDownY = motionEvent.getY();
        this.mLastY = motionEvent.getY();
    }

    public void handleMotionEventMove(MotionEvent motionEvent) {
        if (!this.mIsDragging || !this.mStartDragging) {
            float y = motionEvent.getY();
            if (Math.abs(y - this.mTouchDownY) > ((float) this.mTouchSlop)) {
                if (!isMoveFollowHand()) {
                    cancelAnim(this.mClickAnimator);
                }
                stopDeformationFling();
                startDrag();
                touchAnim();
                this.mLastY = y;
                if (isMoveFollowHand()) {
                    invalidateProgress(motionEvent);
                    return;
                }
                return;
            }
            return;
        }
        cancelAnim(this.mButtonDeformationAnimator);
        int i = this.mMoveType;
        if (i != 0) {
            if (i == 1) {
                trackTouchEventByFinger(motionEvent);
                return;
            } else if (i != 2) {
                return;
            }
        }
        trackTouchEvent(motionEvent);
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
            animForClick(motionEvent.getY());
        }
    }

    @Override // android.widget.ProgressBar, android.graphics.drawable.Drawable.Callback, android.view.View
    public void invalidateDrawable(@NonNull Drawable drawable) {
        if (this.mInactiveTrackDrawable != null) {
            Rect dirtyBounds = drawable.getDirtyBounds();
            invalidate(dirtyBounds.left + 0, dirtyBounds.top + 0, dirtyBounds.right + 0, dirtyBounds.bottom + 0);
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
        logOnAnimationEnd(jn1);
        OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
        if (onSeekBarChangeListener != null) {
            onSeekBarChangeListener.onStopTrackingTouch(this);
        }
    }

    @Override // com.oplus.aiunit.vision.qy0
    public void onAnimationUpdate(jn1 jn1) {
        int i;
        Float h = jn1.h();
        if (h != null) {
            float floatValue = h.floatValue();
            float normalSeekBarHeightFloat = getNormalSeekBarHeightFloat();
            float f = 0.0f;
            if (normalSeekBarHeightFloat > 0.0f) {
                f = floatValue / normalSeekBarHeightFloat;
            }
            setFlingScale(f);
            int i2 = this.mRealProgress;
            setLocalProgress(getProgressLimit(Math.round(((float) (this.mMax - this.mMin)) * this.mScale) + this.mMin));
            invalidate();
            if (((float) this.mProgress) != ((float) this.mProgress)) {
                this.mLastY = ((float) (getHeight() - getPaddingBottom())) - floatValue;
                OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
                if (onSeekBarChangeListener != null && i2 != (i = this.mRealProgress)) {
                    onSeekBarChangeListener.onProgressChanged(this, i, true);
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
        drawActiveTrack(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingEnd = getPaddingEnd() + getPaddingStart() + this.mSeekbarMinWidth;
        if (1073741824 != mode || size < paddingEnd) {
            size = paddingEnd;
        }
        int i3 = this.mMaxHeight;
        if (i3 > 0 && size2 > i3) {
            size2 = i3;
        }
        setMeasuredDimension(size, size2);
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
        setDrawableBounds(this.mInactiveTrackDrawable);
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
        if (r0 != 3) goto L_0x00a6;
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
            if (r0 == 0) goto L_0x0068
            if (r0 == r3) goto L_0x0039
            r2 = 2
            if (r0 == r2) goto L_0x002a
            if (r0 == r1) goto L_0x0039
            goto L_0x00a6
        L_0x002a:
            r4.clearDeformationValue()
            r4.initVelocityTrackerIfNotExists()
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            r0.addMovement(r5)
            r4.handleMotionEventMove(r5)
            goto L_0x00a6
        L_0x0039:
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            if (r0 == 0) goto L_0x0061
            r1 = 1000(0x3e8, float:1.401E-42)
            r2 = 1174011904(0x45fa0000, float:8000.0)
            r0.computeCurrentVelocity(r1, r2)
            android.view.VelocityTracker r0 = r4.mVelocityTracker
            float r0 = r0.getYVelocity()
            r4.mFlingVelocity = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onTouchEvent ACTION_UP mFlingVelocity = "
            r0.<init>(r1)
            float r1 = r4.mFlingVelocity
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "COUIVerticalSeekBar"
            com.coui.appcompat.log.COUILog.i(r1, r0)
        L_0x0061:
            r4.recycleVelocityTracker()
            r4.handleMotionEventUp(r5)
            goto L_0x00a6
        L_0x0068:
            boolean r0 = r4.isMoveFollowHand()
            if (r0 == 0) goto L_0x0073
            android.animation.ValueAnimator r0 = r4.mClickAnimator
            r4.cancelAnim(r0)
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
            float r0 = r4.mHistorySeekBarHeight
            float r1 = r4.getNormalSeekBarHeightFloat()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x00a3
            r4.mHistoryLogEnable = r2
        L_0x00a3:
            r4.handleMotionEventDown(r5)
        L_0x00a6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.seekbar.COUIVerticalSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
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
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.6
                @Override // java.lang.Runnable
                public void run() {
                    COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                    if (cOUIVerticalSeekBar.mIsDragging) {
                        LinearmotorVibrator linearmotorVibrator2 = (LinearmotorVibrator) cOUIVerticalSeekBar.mLinearMotorVibrator;
                        int i3 = cOUIVerticalSeekBar.mProgress;
                        int i4 = cOUIVerticalSeekBar.mMin;
                        VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator2, VibrateUtils.TYPE_STEPABLE_REGULATE, i3 - i4, cOUIVerticalSeekBar.mMax - i4, 200, 2000);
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
            this.mVibratorExecutor.execute(new Runnable() { // from class: com.coui.appcompat.seekbar.COUIVerticalSeekBar.5
                @Override // java.lang.Runnable
                public void run() {
                    COUIVerticalSeekBar cOUIVerticalSeekBar = COUIVerticalSeekBar.this;
                    if (cOUIVerticalSeekBar.mIsDragging) {
                        cOUIVerticalSeekBar.performHapticFeedback(305, 0);
                    }
                }
            });
        }
    }

    public void preCalcClipPath() {
        int seekBarCenterX = getSeekBarCenterX();
        float paddingTop = (((float) getPaddingTop()) + this.mCurPaddingVertical) - this.mCurBackgroundRadius;
        float height = (((float) (getHeight() - getPaddingBottom())) - this.mCurPaddingVertical) + this.mCurBackgroundRadius;
        Rect rect = this.mBackgroundRect;
        float f = (float) seekBarCenterX;
        float f2 = this.mCurBackgroundWidth;
        float f3 = this.mWidthDeformedValue;
        rect.set((int) (f - ((f2 / 2.0f) - f3)), (int) ((paddingTop - this.mHeightTopDeformedUpValue) + this.mHeightTopDeformedDownValue), (int) (((f2 / 2.0f) - f3) + f), (int) ((height - this.mHeightBottomDeformedUpValue) + this.mHeightBottomDeformedDownValue));
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mRefreshStyle);
        TypedArray typedArray = null;
        if (TextUtils.equals(resourceTypeName, "attr")) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIVerticalSeekBar, this.mRefreshStyle, 0);
        } else if (TextUtils.equals(resourceTypeName, TtmlNode.TAG_STYLE)) {
            typedArray = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIVerticalSeekBar, 0, this.mRefreshStyle);
        }
        if (typedArray != null) {
            this.mProgressColor = getColor(this, typedArray.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressColor), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_progress_color_normal));
            this.mBackgroundColor = getColor(this, typedArray.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundColor), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_background_color_normal));
            this.mTextColor = typedArray.getColor(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
            invalidate();
            typedArray.recycle();
        }
    }

    public void releaseAnim() {
        if (!this.mEnableCustomEnlarge) {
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
    }

    public void setBackgroundEnlargeScale(float f) {
        this.mBackgroundEnlargeScale = f;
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

    public void setBackgroundWidth(float f) {
        this.mBackgroundWidth = f;
        ensureSize();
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

    public void setEnableCustomEnlarge(boolean z) {
        this.mEnableCustomEnlarge = z;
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

    public void setInactiveTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.mInactiveTrackDrawable;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.mInactiveTrackDrawable = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setDrawableBounds(this.mInactiveTrackDrawable);
        }
        invalidate();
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
        setMaxHeightDeformed(f, f);
    }

    public void setMaxMovingDistance(int i) {
        setMaxMovingDistance(i, i);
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

    public void setPaddingVertical(float f) {
        String str = "setPaddingVertical * paddingVertical = " + f + ",hashCode = " + hashCode() + ",time = " + System.currentTimeMillis();
        COUILog.i(TAG, str);
        updateParameter(str);
        if (f == 0.0f) {
            this.mPaddingVertical = this.mDefaultPaddingVertical;
        } else {
            this.mPaddingVertical = f;
        }
        ensureSize();
        invalidate();
    }

    public void setPhysicalEnabled(boolean z) {
        if (z != this.mIsPhysicsEnable) {
            StringBuilder a2 = ddo.a("setPhysicalEnabled * isEnable = ", z, ",hashCode = ");
            a2.append(hashCode());
            a2.append(",time = ");
            a2.append(System.currentTimeMillis());
            COUILog.i(TAG, a2.toString());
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

    public void setProgressWidth(float f) {
        this.mProgressWidth = f;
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

    public void setSupportDeformation(boolean z) {
        this.mIsSupportDeformation = z;
    }

    public void setText(String str) {
        this.mTextContent = str;
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.mTextColor != i) {
            this.mTextColor = i;
            refreshTextColor();
            invalidate();
        }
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

    public void startCustomDeformation(float f) {
        if (this.mIsSupportDeformation) {
            if (this.mInterpolator == null) {
                this.mInterpolator = new COUIMoveEaseInterpolator();
            }
            startCustomDeformation(f, this.mInterpolator, BUTTON_DEFORMATION_ANIM_DURATION);
        }
    }

    public void startDrag() {
        setPressed(true);
        onStartTrackingTouch(true);
        attemptClaimDrag();
    }

    public void startEnlargeAnim(int i, long j, Interpolator interpolator) {
        cancelAnim(this.mReleaseAnimator);
        cancelAnim(this.mEnlargeAnimator);
        if (i == 1) {
            executeEnlargeAnim(j, interpolator);
        } else if (i == 0) {
            executeReleaseAnim(j, interpolator);
        }
    }

    public void startTransitionAnim(int i, boolean z) {
        float f;
        int i2 = this.mProgress;
        ValueAnimator valueAnimator = this.mClickAnimator;
        if (valueAnimator == null) {
            this.mClickAnimator = createClickAnimator(z);
        } else {
            cancelAnim(valueAnimator);
        }
        if (!z) {
            float f2 = this.mCustomProgressAnimDuration;
            if (f2 != -1.0f) {
                this.mClickAnimator.setDuration((long) f2);
                float f3 = this.mPixPerProgress;
                this.mClickAnimator.setValues(PropertyValuesHolder.ofFloat("progressLength", ((float) i2) * f3, ((float) i) * f3));
                this.mClickAnimator.start();
            }
        }
        int i3 = this.mMax - this.mMin;
        if (i3 > 0) {
            f = ((float) Math.abs(i - i2)) / ((float) i3);
        } else {
            f = 0.0f;
        }
        long j = (long) (f * 483.0f);
        if (j < 150) {
            j = 150;
        }
        this.mClickAnimator.setDuration(j);
        float f3 = this.mPixPerProgress;
        this.mClickAnimator.setValues(PropertyValuesHolder.ofFloat("progressLength", ((float) i2) * f3, ((float) i) * f3));
        this.mClickAnimator.start();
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
        if (!this.mEnableCustomEnlarge) {
            cancelAnim(this.mTouchEnlargeAnimator);
            this.mTouchEnlargeAnimator.start();
        }
    }

    public boolean touchInSeekBar(MotionEvent motionEvent, View view) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (x < 0.0f || x > ((float) view.getWidth()) || y < ((float) view.getPaddingTop()) || y > ((float) (view.getHeight() - view.getPaddingBottom()))) {
            return false;
        }
        return true;
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiVerticalSeekBarStyle);
    }

    public void onStartTrackingTouch(boolean z) {
        if (z) {
            this.mIsDragging = true;
            this.mStartDragging = true;
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(this);
            }
        }
    }

    public void onStopTrackingTouch(boolean z) {
        if (z) {
            this.mIsDragging = false;
            this.mStartDragging = false;
            OnSeekBarChangeListener onSeekBarChangeListener = this.mOnSeekBarChangeListener;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(this);
            }
        }
    }

    public void setMaxHeightDeformed(float f, float f2) {
        this.mMaxTopHeightDeformedValue = f;
        this.mMaxBottomHeightDeformedValue = f2;
    }

    public void setMaxMovingDistance(int i, int i2) {
        this.mMaxTopMovingDistance = i;
        this.mMaxBottomMovingDistance = i2;
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i, boolean z) {
        setProgress(i, z, false);
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, COUIContextUtil.isCOUIDarkTheme(context) ? R$style.COUIVerticalSeekBar_Dark : R$style.COUIVerticalSeekBar);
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
                    onSeekBarChangeListener.onProgressChanged(this, this.mRealProgress, z2);
                }
                invalidate();
            }
            resetDeformationValue();
        }
    }

    public COUIVerticalSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSeekBarRoleDescription = getResources().getString(R$string.coui_seek_bar_role_description);
        this.mMax = 100;
        this.mMin = 0;
        this.mOldProgress = 0;
        this.mProgress = 0;
        this.mTouchSlop = 0;
        this.mCustomProgressAnimDuration = -1.0f;
        this.mScale = 0.0f;
        this.mShowProgress = false;
        this.mShowThumb = false;
        this.mEnableAdaptiveVibrator = true;
        this.mEnableVibrator = true;
        this.mHasMotorVibrator = true;
        this.mIsDragging = false;
        this.mIsSupportSmoothRoundCorner = false;
        this.mBackgroundColorStateList = null;
        this.mProgressColorStateList = null;
        this.mThumbColorStateList = null;
        this.mLinearMotorVibrator = null;
        this.mClipProgressPath = new Path();
        this.mClipProgressRect = new Rect();
        this.mProgressRect = new Rect();
        this.mTempRect = new Rect();
        this.mBackgroundRect = new Rect();
        this.mHasEnlarge = false;
        this.mIsProgressFull = false;
        this.mCustomProgressAnimInterpolator = null;
        this.mIncrement = 1;
        this.mStartDragging = false;
        this.mMoveType = 1;
        this.mFastMoveSpringConfig = h4l.b(500.0d, 30.0d);
        this.mDamping = 0.0f;
        this.mThumbPosition = 0.0f;
        this.mIsPhysicsEnable = false;
        this.mFlingVelocity = 0.0f;
        this.mFlingFrequency = 2.8f;
        this.mFlingDampingRatio = 1.0f;
        this.mFlingLinearDamping = 15.0f;
        this.mMaxTopMovingDistance = 30;
        this.mMaxBottomMovingDistance = 30;
        this.mMaxTopHeightDeformedValue = 28.5f;
        this.mMaxBottomHeightDeformedValue = 28.5f;
        this.mMaxWidthDeformedValue = 4.7f;
        this.mBackgroundPath = new Path();
        this.mHistoryLogQueue = new LinkedList();
        this.mHistoryLogEnable = true;
        if (attributeSet != null) {
            this.mRefreshStyle = attributeSet.getStyleAttribute();
        }
        if (this.mRefreshStyle == 0) {
            this.mRefreshStyle = i;
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIVerticalSeekBar, i, i2);
        this.mEnableVibrator = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarEnableVibrator, true);
        this.mEnableAdaptiveVibrator = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarAdaptiveVibrator, false);
        this.mIsPhysicsEnable = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarPhysicsEnable, true);
        this.mShowProgress = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowProgress, true);
        this.mShowThumb = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowThumb, true);
        this.mIsProgressFull = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressFull, false);
        this.mShowText = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarShowText, false);
        this.mIsSupportDeformation = obtainStyledAttributes.getBoolean(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarDeformation, false);
        this.mBackgroundColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundColor);
        this.mProgressColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressColor);
        this.mThumbColorStateList = obtainStyledAttributes.getColorStateList(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarThumbColor);
        this.mTextColor = obtainStyledAttributes.getColor(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarTextColor, getResources().getColor(R$color.coui_seekbar_text_color));
        this.mBackgroundRadius = obtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundRadius, getResources().getDimension(R$dimen.coui_seekbar_background_radius));
        this.mProgressRadius = obtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRadius, getResources().getDimension(R$dimen.coui_seekbar_progress_radius));
        this.mBackgroundRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundRoundCornerWeight, 0.0f);
        this.mProgressRoundCornerWeight = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRoundCornerWeight, 0.0f);
        float dimension = getResources().getDimension(R$dimen.coui_vertical_seekbar_progress_padding_vertical);
        this.mDefaultPaddingVertical = dimension;
        float dimension2 = obtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressPaddingVertical, dimension);
        this.mPaddingVertical = dimension2;
        if (dimension2 == 0.0f) {
            this.mPaddingVertical = this.mDefaultPaddingVertical;
        }
        this.mBackgroundWidth = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackgroundWidth, (int) (this.mBackgroundRadius * 2.0f));
        this.mProgressWidth = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressWidth, (int) (this.mProgressRadius * 2.0f));
        this.mSeekbarMinWidth = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarMinWidth, getResources().getDimensionPixelSize(R$dimen.coui_vertical_seekbar_view_min_width));
        this.mMaxHeight = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarMaxHeight, 0);
        this.mBackgroundEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackGroundEnlargeScale, BACKGROUND_RADIUS_SCALE);
        this.mProgressEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressEnlargeScale, 4.0f);
        this.mBackgroundRadiusEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarBackGroundRadiusEnlargeScale, this.mBackgroundEnlargeScale);
        this.mProgressRadiusEnlargeScale = obtainStyledAttributes.getFloat(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarProgressRadiusEnlargeScale, this.mProgressEnlargeScale);
        this.mTextContent = obtainStyledAttributes.getString(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarText);
        this.mTextMarginTop = obtainStyledAttributes.getDimension(R$styleable.COUIVerticalSeekBar_couiVerticalSeekBarTextMarginTop, getResources().getDimension(R$dimen.coui_vertical_seekbar_text_padding_top));
        obtainStyledAttributes.recycle();
        this.mTextDrawable = new TextDrawable(getContext());
        this.mHasMotorVibrator = VibrateUtils.isLinearMotorVersion(context);
        this.mIsSupportSmoothRoundCorner = RoundCornerUtil.isVersionSupport();
        initView();
        setThumbBitmap();
        ensureSize();
    }

    public void startCustomDeformation(float f, Interpolator interpolator, long j) {
        if (this.mIsSupportDeformation) {
            float f2 = this.mScale;
            if ((f2 >= 1.0f && f >= 1.0f) || (f2 <= 0.0f && f <= 0.0f)) {
                ValueAnimator valueAnimator = this.mButtonDeformationAnimator;
                if (valueAnimator == null) {
                    this.mButtonDeformationAnimator = getButtonDeformationAnimator();
                } else {
                    cancelAnim(valueAnimator);
                }
                this.mButtonDeformationAnimator.setValues(PropertyValuesHolder.ofFloat(HOLDER_SCALE, this.mScale, f));
                this.mButtonDeformationAnimator.setInterpolator(interpolator);
                this.mButtonDeformationAnimator.setDuration(j);
                this.mButtonDeformationAnimator.start();
            }
        }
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
