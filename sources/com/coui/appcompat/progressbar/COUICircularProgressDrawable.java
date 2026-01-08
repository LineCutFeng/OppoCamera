package com.coui.appcompat.progressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.coui.appcompat.animation.COUIInEaseInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.coui.appcompat.progressbar.COUICircularProgressDrawable;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.hk2;
import com.oplus.aiunit.vision.jc2;
import com.oplus.aiunit.vision.jk2;
import com.oplus.aiunit.vision.kc2;
import com.oplus.aiunit.vision.kk2;
import com.oplus.aiunit.vision.kw5;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;

/* loaded from: classes5.dex */
public class COUICircularProgressDrawable extends Drawable {
    private static final int ACCURACY;
    private static final boolean DEBUG;
    private static final float DEFAULT_ALPHA_START_FRACTION;
    private static final long DEFAULT_DELAY;
    private static final long DEFAULT_ERROR_DURATION;
    private static final long DEFAULT_ICON_PAUSE_DURATION;
    private static final long DEFAULT_ICON_RESUME_DURATION;
    private static final float DEFAULT_MIN_PROGRESS_VALUE;
    private static final long DEFAULT_PROGRESS_PAUSE_DURATION;
    private static final long DEFAULT_PROGRESS_RESUME_DURATION;
    private static final int FULL_ALPHA;
    private static final int FULL_DEGREE;
    private static final int ORIGINAL_ANGLE;
    private static final String TAG;
    private int mActualProgress;
    private float mCenterX;
    private float mCenterY;
    private AnimatorSet mErrorAnimatorSet;
    private float mErrorIconCircleBias;
    private float mErrorIconCircleRadius;
    private int mErrorIconColor;
    private float mErrorIconRectBias;
    private float mErrorIconRectHeight;
    private float mErrorIconRectWidth;
    private View mHostView;
    private ValueAnimator mIconErrorAnimator;
    private float mIconErrorScale;
    private Paint mIconPaint;
    private ValueAnimator mIconPauseAnimator;
    private float mIconPauseScale;
    private ValueAnimator mIconRecoverAnimator;
    private ValueAnimator mIconResumeAnimator;
    private OnProgressChangedListener mOnProgressChangedListener;
    private OnProgressStateAnimatorListener mOnProgressStateAnimatorListener;
    private AnimatorSet mPauseAnimatorSet;
    private int mPauseIconColor;
    private float mPauseIconRectGap;
    private float mPauseIconRectHeight;
    private float mPauseIconRectRadius;
    private float mPauseIconRectWidth;
    private float mProgressBarOuterDiameter;
    private float mProgressBarStrokeWidth;
    private ValueAnimator mProgressEnlargeAnimator;
    private Paint mProgressPaint;
    private ValueAnimator mProgressPauseAnimator;
    private ProgressBarStyleProperty mProgressProperty;
    private ValueAnimator mProgressResumeAnimator;
    private ValueAnimator mProgressShrinkAnimator;
    private AnimatorSet mRecoverAnimatorSet;
    private AnimatorSet mResumeAnimatorSet;
    private float mShadowRadius;
    private float mShadowXBias;
    private float mShadowYBias;
    private SpringAnimation mSpringAnimation;
    private Paint mTrackPaint;
    private ProgressBarStyleProperty mTrackProperty;
    private float mVisualProgress;
    private static final Interpolator DEFAULT_LINEAR_INTERPOLATOR = new COUILinearInterpolator();
    private static final Interpolator DEFAULT_IN_EASE_INTERPOLATOR = new COUIInEaseInterpolator();
    private static final Interpolator DEFAULT_OUT_EASE_INTERPOLATOR = new COUIOutEaseInterpolator();
    private static final Interpolator DEFAULT_MOVE_EASE_INTERPOLATOR = new COUIMoveEaseInterpolator();
    private static final ArgbEvaluator ColorEvaluator = new ArgbEvaluator();
    private static final FloatPropertyCompat<COUICircularProgressDrawable> VISUAL_PROGRESS = new FloatPropertyCompat<COUICircularProgressDrawable>("visualProgress") { // from class: com.coui.appcompat.progressbar.COUICircularProgressDrawable.1
        public float getValue(COUICircularProgressDrawable cOUICircularProgressDrawable) {
            return cOUICircularProgressDrawable.getVisualProgress();
        }

        public void setValue(COUICircularProgressDrawable cOUICircularProgressDrawable, float f) {
            cOUICircularProgressDrawable.setVisualProgress(f);
            cOUICircularProgressDrawable.notifyVisualProgressChanged();
        }
    };
    @IntRange(from = 0, to = 255)
    private int mGlobalAlpha = 255;
    private int mProgressBarAlpha = 255;
    private int mMax = 100;
    private int mCurrentPauseIconAlpha = 0;
    private int mCurrentErrorIconAlpha = 0;
    private int mShadowColor = 0;
    private boolean mAnimating = false;

    /* loaded from: classes5.dex */
    public static class ProgressBarStyleProperty {
        private int mCurrentBarColor;
        private float mProgressBarCurrentOuterDiameter;
        private float mProgressBarCurrentStrokeWidth;
        private int mProgressBarErrorColor;
        private float mProgressBarErrorOuterDiameter = Float.MIN_VALUE;
        private float mProgressBarErrorStrokeWidth = Float.MIN_VALUE;
        private float mProgressBarCenterX = 0.0f;
        private float mProgressBarCenterY = 0.0f;
        private float mProgressBarStrokeWidth = 0.0f;
        private float mProgressBarOuterDiameter = 0.0f;
        private int mProgressBarColor = 0;

        public int getCurrentBarColor() {
            return this.mCurrentBarColor;
        }

        public float getProgressBarCenterX() {
            return this.mProgressBarCenterX;
        }

        public float getProgressBarCenterY() {
            return this.mProgressBarCenterY;
        }

        public int getProgressBarColor() {
            return this.mProgressBarColor;
        }

        public float getProgressBarCurrentOuterDiameter() {
            return this.mProgressBarCurrentOuterDiameter;
        }

        public float getProgressBarCurrentStrokeWidth() {
            return this.mProgressBarCurrentStrokeWidth;
        }

        public int getProgressBarErrorColor() {
            return this.mProgressBarErrorColor;
        }

        public float getProgressBarErrorOuterDiameter() {
            if (this.mProgressBarErrorStrokeWidth == Float.MIN_VALUE) {
                return this.mProgressBarOuterDiameter;
            }
            return this.mProgressBarErrorOuterDiameter;
        }

        public float getProgressBarErrorStrokeWidth() {
            float f = this.mProgressBarErrorStrokeWidth;
            if (f == Float.MIN_VALUE) {
                return this.mProgressBarStrokeWidth;
            }
            return f;
        }

        public float getProgressBarOuterDiameter() {
            return this.mProgressBarOuterDiameter;
        }

        public float getProgressBarStrokeWidth() {
            return this.mProgressBarStrokeWidth;
        }

        public void setCurrentBarColor(int i) {
            this.mCurrentBarColor = i;
        }

        public void setProgressBarCenterX(float f) {
            this.mProgressBarCenterX = f;
        }

        public void setProgressBarCenterY(float f) {
            this.mProgressBarCenterY = f;
        }

        public void setProgressBarColor(int i) {
            this.mProgressBarColor = i;
            this.mCurrentBarColor = i;
        }

        public void setProgressBarCurrentOuterDiameter(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar outer diameter should be greater than 0 !");
            }
            this.mProgressBarCurrentOuterDiameter = Math.max(0.0f, f);
        }

        public void setProgressBarCurrentStrokeWidth(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar stroke width should be greater than 0 !");
            }
            this.mProgressBarCurrentStrokeWidth = Math.max(0.0f, f);
        }

        public void setProgressBarErrorColor(int i) {
            this.mProgressBarErrorColor = i;
        }

        public void setProgressBarErrorOuterDiameter(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar outer diameter should be greater than 0 !");
            }
            this.mProgressBarErrorOuterDiameter = Math.max(0.0f, f);
        }

        public void setProgressBarErrorStrokeWidth(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar stroke width should be greater than 0 !");
            }
            this.mProgressBarErrorStrokeWidth = Math.max(0.0f, f);
        }

        public void setProgressBarOuterDiameter(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar outer diameter should be greater than 0 !");
            }
            this.mProgressBarOuterDiameter = Math.max(0.0f, f);
        }

        public void setProgressBarStrokeWidth(float f) {
            if (f < 0.0f) {
                Log.w(COUICircularProgressDrawable.TAG, "Progress bar stroke width should be greater than 0 !");
            }
            this.mProgressBarStrokeWidth = Math.max(0.0f, f);
        }
    }

    public COUICircularProgressDrawable(Context context) {
        initAttr(context);
        initPaint();
        initAnimator();
    }

    private float actual2VisualProgress(float f) {
        int i = this.mMax;
        return (((float) ((int) ((f * 100.0f) / ((float) i)))) / 100.0f) * ((float) i);
    }

    private void drawErrorIcon(Canvas canvas) {
        int i = this.mCurrentErrorIconAlpha;
        if (i != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.mCenterX * 2.0f, this.mCenterY * 2.0f, i);
            float f = this.mIconErrorScale;
            canvas.scale(f, f, this.mCenterX, this.mCenterY);
            this.mIconPaint.setColor(this.mErrorIconColor);
            float f2 = this.mCenterX;
            float f3 = this.mErrorIconRectWidth;
            float f4 = this.mCenterY;
            float f5 = this.mErrorIconRectBias;
            canvas.drawRect(f2 - (f3 / 2.0f), f4 - f5, (f3 / 2.0f) + f2, (f4 - f5) + this.mErrorIconRectHeight, this.mIconPaint);
            canvas.drawCircle(this.mCenterX, this.mCenterY + this.mErrorIconCircleBias, this.mErrorIconCircleRadius, this.mIconPaint);
            canvas.restore();
        }
    }

    private void drawPauseIcon(Canvas canvas) {
        int i = this.mCurrentPauseIconAlpha;
        if (i != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.mCenterX * 2.0f, this.mCenterY * 2.0f, i);
            float f = this.mIconPauseScale;
            canvas.scale(f, f, this.mCenterX, this.mCenterY);
            this.mIconPaint.setColor(this.mPauseIconColor);
            float f2 = this.mCenterX;
            float f3 = this.mPauseIconRectGap;
            float f4 = (f2 - this.mPauseIconRectWidth) - (f3 / 2.0f);
            float f5 = this.mCenterY;
            float f6 = this.mPauseIconRectHeight;
            float f7 = this.mPauseIconRectRadius;
            canvas.drawRoundRect(f4, f5 - (f6 / 2.0f), f2 - (f3 / 2.0f), (f6 / 2.0f) + f5, f7, f7, this.mIconPaint);
            float f8 = this.mCenterX;
            float f9 = this.mPauseIconRectGap;
            float f10 = this.mCenterY;
            float f11 = this.mPauseIconRectHeight;
            float f12 = this.mPauseIconRectRadius;
            canvas.drawRoundRect((f9 / 2.0f) + f8, f10 - (f11 / 2.0f), (f9 / 2.0f) + f8 + this.mPauseIconRectWidth, (f11 / 2.0f) + f10, f12, f12, this.mIconPaint);
            canvas.restore();
        }
    }

    private void drawProgress(Canvas canvas) {
        float progressBarCurrentOuterDiameter = (this.mTrackProperty.getProgressBarCurrentOuterDiameter() - this.mTrackProperty.getProgressBarCurrentStrokeWidth()) / 2.0f;
        float progressBarCurrentOuterDiameter2 = (this.mProgressProperty.getProgressBarCurrentOuterDiameter() - this.mProgressProperty.getProgressBarCurrentStrokeWidth()) / 2.0f;
        int i = this.mProgressBarAlpha;
        if (i != 255) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.mCenterX * 2.0f, this.mCenterY * 2.0f, i);
        } else {
            canvas.save();
        }
        canvas.drawCircle(this.mCenterX, this.mCenterY, progressBarCurrentOuterDiameter, this.mTrackPaint);
        canvas.rotate(-90.0f, this.mCenterX, this.mCenterY);
        canvas.drawArc(this.mProgressProperty.getProgressBarCenterX() - progressBarCurrentOuterDiameter2, this.mProgressProperty.getProgressBarCenterY() - progressBarCurrentOuterDiameter2, this.mProgressProperty.getProgressBarCenterX() + progressBarCurrentOuterDiameter2, this.mProgressProperty.getProgressBarCenterY() + progressBarCurrentOuterDiameter2, 0.0f, Math.max(1.0E-4f, (this.mVisualProgress * 360.0f) / ((float) this.mMax)), false, this.mProgressPaint);
        canvas.restore();
    }

    private void initAnimator() {
        initSpring();
        initPauseAnimator();
        initResumeAnimator();
        initErrorAnimator();
        initRecoverAnimator();
    }

    private void initAttr(Context context) {
        this.mPauseIconRectWidth = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_width);
        this.mPauseIconRectHeight = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_height);
        this.mPauseIconRectRadius = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_radius);
        this.mPauseIconRectGap = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_gap);
        this.mErrorIconRectWidth = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_width);
        this.mErrorIconRectHeight = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_height);
        this.mErrorIconRectBias = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_bias);
        this.mErrorIconCircleRadius = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_radius);
        this.mErrorIconCircleBias = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_bias);
        this.mShadowRadius = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_radius);
        this.mShadowXBias = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_x_bias);
        this.mShadowYBias = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_y_bias);
        this.mShadowColor = ResourcesCompat.getColor(context.getResources(), R$color.coui_circular_progress_shadow_color, context.getTheme());
    }

    private void initErrorAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mProgressShrinkAnimator = ofFloat;
        ofFloat.setDuration(DEFAULT_ERROR_DURATION);
        ValueAnimator valueAnimator = this.mProgressShrinkAnimator;
        Interpolator interpolator = DEFAULT_MOVE_EASE_INTERPOLATOR;
        valueAnimator.setInterpolator(interpolator);
        this.mProgressShrinkAnimator.addUpdateListener(new hk2(this, 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mIconErrorAnimator = ofFloat2;
        ofFloat2.setDuration(DEFAULT_ERROR_DURATION);
        this.mIconErrorAnimator.setInterpolator(interpolator);
        this.mIconErrorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ik2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                COUICircularProgressDrawable.this.lambda$initErrorAnimator$6(valueAnimator2);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.mErrorAnimatorSet = animatorSet;
        animatorSet.playTogether(this.mIconErrorAnimator, this.mProgressShrinkAnimator);
        this.mErrorAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.progressbar.COUICircularProgressDrawable.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onErrorAnimationEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = true;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onErrorAnimationStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void initPaint() {
        Paint paint = new Paint(1);
        this.mTrackPaint = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mTrackProperty = new ProgressBarStyleProperty();
        Paint paint2 = new Paint(1);
        this.mProgressPaint = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.mProgressPaint.setStyle(Paint.Style.STROKE);
        this.mProgressPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.mProgressProperty = new ProgressBarStyleProperty();
        Paint paint3 = new Paint(1);
        this.mIconPaint = paint3;
        paint3.setStyle(Paint.Style.FILL);
    }

    private void initPauseAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mProgressPauseAnimator = ofFloat;
        ofFloat.setDuration(200L);
        this.mProgressPauseAnimator.setInterpolator(DEFAULT_LINEAR_INTERPOLATOR);
        this.mProgressPauseAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.fk2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUICircularProgressDrawable.this.lambda$initPauseAnimator$1(valueAnimator);
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mIconPauseAnimator = ofFloat2;
        ofFloat2.setStartDelay(200);
        this.mIconPauseAnimator.setDuration(DEFAULT_ICON_PAUSE_DURATION);
        this.mIconPauseAnimator.setInterpolator(DEFAULT_IN_EASE_INTERPOLATOR);
        this.mIconPauseAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.gk2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUICircularProgressDrawable.this.lambda$initPauseAnimator$2(valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.mPauseAnimatorSet = animatorSet;
        animatorSet.playTogether(this.mIconPauseAnimator, this.mProgressPauseAnimator);
        this.mPauseAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.progressbar.COUICircularProgressDrawable.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onPauseAnimationEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = true;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onPauseAnimationStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void initRecoverAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mProgressEnlargeAnimator = ofFloat;
        ofFloat.setDuration(DEFAULT_ERROR_DURATION);
        ValueAnimator valueAnimator = this.mProgressEnlargeAnimator;
        Interpolator interpolator = DEFAULT_MOVE_EASE_INTERPOLATOR;
        valueAnimator.setInterpolator(interpolator);
        this.mProgressEnlargeAnimator.addUpdateListener(new jk2(this, 0));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mIconRecoverAnimator = ofFloat2;
        ofFloat2.setDuration(DEFAULT_ERROR_DURATION);
        this.mIconRecoverAnimator.setInterpolator(interpolator);
        this.mIconRecoverAnimator.addUpdateListener(new kk2(this, 0));
        AnimatorSet animatorSet = new AnimatorSet();
        this.mRecoverAnimatorSet = animatorSet;
        animatorSet.playTogether(this.mIconRecoverAnimator, this.mProgressEnlargeAnimator);
        this.mRecoverAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.progressbar.COUICircularProgressDrawable.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onRecoverAnimationEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = true;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onRecoverAnimationStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void initResumeAnimator() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mProgressResumeAnimator = ofFloat;
        ofFloat.setStartDelay(200);
        this.mProgressResumeAnimator.setDuration(200L);
        this.mProgressResumeAnimator.setInterpolator(DEFAULT_OUT_EASE_INTERPOLATOR);
        this.mProgressResumeAnimator.addUpdateListener(new jc2(this, 1));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.mIconResumeAnimator = ofFloat2;
        ofFloat2.setDuration(200L);
        this.mIconResumeAnimator.setInterpolator(DEFAULT_LINEAR_INTERPOLATOR);
        this.mIconResumeAnimator.addUpdateListener(new kc2(this, 1));
        AnimatorSet animatorSet = new AnimatorSet();
        this.mResumeAnimatorSet = animatorSet;
        animatorSet.playTogether(this.mProgressResumeAnimator, this.mIconResumeAnimator);
        this.mResumeAnimatorSet.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.progressbar.COUICircularProgressDrawable.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = false;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onResumeAnimationEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUICircularProgressDrawable.this.mAnimating = true;
                if (COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener != null) {
                    COUICircularProgressDrawable.this.mOnProgressStateAnimatorListener.onResumeAnimationStart();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void initSpring() {
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this, VISUAL_PROGRESS);
        this.mSpringAnimation = springAnimation;
        springAnimation.setSpring(springForce);
        this.mSpringAnimation.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.ek2
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
                COUICircularProgressDrawable.this.lambda$initSpring$0(dynamicAnimation, f, f2);
            }
        });
    }

    public /* synthetic */ void lambda$initErrorAnimator$5(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = 1.0f - animatedFraction;
        float a2 = kw5.a(this.mProgressProperty.getProgressBarOuterDiameter(), this.mProgressProperty.getProgressBarErrorOuterDiameter(), f, this.mProgressProperty.getProgressBarErrorOuterDiameter());
        float a3 = kw5.a(this.mTrackProperty.getProgressBarOuterDiameter(), this.mTrackProperty.getProgressBarErrorOuterDiameter(), f, this.mTrackProperty.getProgressBarErrorOuterDiameter());
        float a4 = kw5.a(this.mProgressProperty.getProgressBarStrokeWidth(), this.mProgressProperty.getProgressBarErrorStrokeWidth(), f, this.mProgressProperty.getProgressBarErrorStrokeWidth());
        float a5 = kw5.a(this.mTrackProperty.getProgressBarStrokeWidth(), this.mTrackProperty.getProgressBarErrorStrokeWidth(), f, this.mTrackProperty.getProgressBarErrorStrokeWidth());
        ArgbEvaluator argbEvaluator = ColorEvaluator;
        int intValue = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.mTrackProperty.getProgressBarColor()), Integer.valueOf(this.mTrackProperty.getProgressBarErrorColor()))).intValue();
        int intValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.mProgressProperty.getProgressBarColor()), Integer.valueOf(this.mProgressProperty.getProgressBarErrorColor()))).intValue();
        this.mProgressProperty.setProgressBarCurrentOuterDiameter(a2);
        this.mProgressProperty.setProgressBarCurrentStrokeWidth(a4);
        this.mProgressProperty.setCurrentBarColor(intValue2);
        this.mTrackProperty.setProgressBarCurrentOuterDiameter(a3);
        this.mTrackProperty.setProgressBarCurrentStrokeWidth(a5);
        this.mTrackProperty.setCurrentBarColor(intValue);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initErrorAnimator$6(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.mIconErrorScale = (0.3f * animatedFraction) + 0.7f;
        this.mCurrentErrorIconAlpha = (int) (animatedFraction * 255.0f);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initPauseAnimator$1(ValueAnimator valueAnimator) {
        this.mProgressBarAlpha = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initPauseAnimator$2(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        this.mCurrentPauseIconAlpha = (int) (255.0f * animatedFraction);
        this.mIconPauseScale = (animatedFraction * 0.3f) + 0.7f;
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initRecoverAnimator$7(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float a2 = kw5.a(this.mProgressProperty.getProgressBarOuterDiameter(), this.mProgressProperty.getProgressBarErrorOuterDiameter(), animatedFraction, this.mProgressProperty.getProgressBarErrorOuterDiameter());
        float a3 = kw5.a(this.mTrackProperty.getProgressBarOuterDiameter(), this.mTrackProperty.getProgressBarErrorOuterDiameter(), animatedFraction, this.mTrackProperty.getProgressBarErrorOuterDiameter());
        float a4 = kw5.a(this.mProgressProperty.getProgressBarStrokeWidth(), this.mProgressProperty.getProgressBarErrorStrokeWidth(), animatedFraction, this.mProgressProperty.getProgressBarErrorStrokeWidth());
        float a5 = kw5.a(this.mTrackProperty.getProgressBarStrokeWidth(), this.mTrackProperty.getProgressBarErrorStrokeWidth(), animatedFraction, this.mTrackProperty.getProgressBarErrorStrokeWidth());
        ArgbEvaluator argbEvaluator = ColorEvaluator;
        int intValue = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.mTrackProperty.getProgressBarErrorColor()), Integer.valueOf(this.mTrackProperty.getProgressBarColor()))).intValue();
        int intValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.mProgressProperty.getProgressBarErrorColor()), Integer.valueOf(this.mProgressProperty.getProgressBarColor()))).intValue();
        this.mProgressProperty.setProgressBarCurrentOuterDiameter(a2);
        this.mProgressProperty.setProgressBarCurrentStrokeWidth(a4);
        this.mProgressProperty.setCurrentBarColor(intValue2);
        this.mTrackProperty.setProgressBarCurrentOuterDiameter(a3);
        this.mTrackProperty.setProgressBarCurrentStrokeWidth(a5);
        this.mTrackProperty.setCurrentBarColor(intValue);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initRecoverAnimator$8(ValueAnimator valueAnimator) {
        float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
        this.mIconErrorScale = (0.3f * animatedFraction) + 0.7f;
        this.mCurrentErrorIconAlpha = (int) (animatedFraction * 255.0f);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initResumeAnimator$3(ValueAnimator valueAnimator) {
        this.mProgressBarAlpha = (int) (valueAnimator.getAnimatedFraction() * 255.0f);
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initResumeAnimator$4(ValueAnimator valueAnimator) {
        this.mCurrentPauseIconAlpha = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f);
        this.mIconPauseScale = 1.0f;
        invalidateSelf();
    }

    public /* synthetic */ void lambda$initSpring$0(DynamicAnimation dynamicAnimation, float f, float f2) {
        invalidateSelf();
    }

    private void notifyActualProgressChanged() {
        OnProgressChangedListener onProgressChangedListener = this.mOnProgressChangedListener;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onProgressChanged(this.mActualProgress);
        }
    }

    public void notifyVisualProgressChanged() {
        OnProgressChangedListener onProgressChangedListener = this.mOnProgressChangedListener;
        if (onProgressChangedListener != null) {
            onProgressChangedListener.onVisualProgressChanged(this.mVisualProgress);
        }
    }

    public void setVisualProgress(float f) {
        this.mVisualProgress = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.mTrackPaint.setColor(this.mTrackProperty.getCurrentBarColor());
        this.mTrackPaint.setStrokeWidth(this.mTrackProperty.getProgressBarCurrentStrokeWidth());
        this.mProgressPaint.setColor(this.mProgressProperty.getCurrentBarColor());
        this.mProgressPaint.setStrokeWidth(this.mProgressProperty.getProgressBarCurrentStrokeWidth());
        canvas.saveLayerAlpha(0.0f, 0.0f, this.mCenterX * 2.0f, this.mCenterY * 2.0f, this.mGlobalAlpha);
        drawProgress(canvas);
        drawPauseIcon(canvas);
        drawErrorIcon(canvas);
        canvas.restore();
    }

    public void error() {
        this.mErrorAnimatorSet.start();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mGlobalAlpha;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getVisualProgress() {
        return this.mVisualProgress;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        View view = this.mHostView;
        if (view != null) {
            view.invalidate();
        }
    }

    public boolean isAnimating() {
        return this.mAnimating;
    }

    public void pause() {
        this.mPauseAnimatorSet.start();
    }

    public void recover() {
        this.mRecoverAnimatorSet.start();
    }

    public void recycle() {
        this.mHostView = null;
    }

    public void resume() {
        this.mResumeAnimatorSet.start();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        this.mGlobalAlpha = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        invalidateSelf();
    }

    public void setErrorIconColor(int i) {
        this.mErrorIconColor = i;
        this.mTrackProperty.setProgressBarErrorColor(i);
        this.mProgressProperty.setProgressBarErrorColor(i);
    }

    public void setHostView(View view) {
        this.mHostView = view;
    }

    public void setIsDrawShadow(boolean z) {
        if (z) {
            this.mTrackPaint.setShadowLayer(this.mShadowRadius, this.mShadowXBias, this.mShadowYBias, this.mShadowColor);
            this.mIconPaint.setShadowLayer(this.mShadowRadius, this.mShadowXBias, this.mShadowYBias, this.mShadowColor);
            return;
        }
        this.mTrackPaint.clearShadowLayer();
        this.mIconPaint.clearShadowLayer();
    }

    public void setMax(int i) {
        if (i < 0) {
            Log.w(TAG, "Max value should not lesser than 0!");
            i = 0;
        }
        if (i != this.mMax) {
            if (i < this.mActualProgress) {
                this.mActualProgress = i;
                this.mVisualProgress = (float) i;
            }
            this.mMax = i;
        }
        invalidateSelf();
    }

    public void setOnProgressChangedListener(OnProgressChangedListener onProgressChangedListener) {
        this.mOnProgressChangedListener = onProgressChangedListener;
    }

    public void setOnProgressStateAnimatorListener(OnProgressStateAnimatorListener onProgressStateAnimatorListener) {
        this.mOnProgressStateAnimatorListener = onProgressStateAnimatorListener;
    }

    public void setPauseIconColor(int i) {
        this.mPauseIconColor = i;
    }

    public void setProgress(int i, boolean z) {
        StringBuilder a2 = be8.a("setProgress: ", i, "\nmActualProgress = ");
        a2.append(this.mActualProgress);
        a2.append("\nmVisualProgress = ");
        a2.append(this.mVisualProgress);
        a2.append("\nanimate = ");
        a2.append(z);
        Log.d(TAG, a2.toString());
        this.mActualProgress = i;
        float actual2VisualProgress = actual2VisualProgress((float) i);
        if (z) {
            float f = this.mVisualProgress;
            if (f != actual2VisualProgress) {
                this.mSpringAnimation.setStartValue(f);
                this.mSpringAnimation.animateToFinalPosition(actual2VisualProgress);
                notifyActualProgressChanged();
            }
        }
        this.mVisualProgress = actual2VisualProgress;
        notifyVisualProgressChanged();
        invalidateSelf();
        notifyActualProgressChanged();
    }

    public void setProgressBarErrorColor(int i) {
        this.mTrackProperty.setProgressBarErrorColor(i);
        this.mProgressProperty.setProgressBarErrorColor(i);
    }

    public void setProgressBarErrorSize(float f, float f2) {
        this.mProgressProperty.setProgressBarErrorOuterDiameter(f);
        this.mProgressProperty.setProgressBarErrorStrokeWidth(f2);
        this.mTrackProperty.setProgressBarErrorOuterDiameter(f);
        this.mTrackProperty.setProgressBarErrorStrokeWidth(f2);
    }

    public void setProgressColor(int i) {
        this.mProgressProperty.setProgressBarColor(i);
        invalidateSelf();
    }

    public void setProperties(float f, float f2, float f3, float f4) {
        this.mCenterX = f;
        this.mCenterY = f2;
        this.mProgressBarOuterDiameter = f3;
        this.mProgressBarStrokeWidth = f4;
        this.mTrackProperty.setProgressBarCenterX(f);
        this.mTrackProperty.setProgressBarCenterY(this.mCenterY);
        this.mTrackProperty.setProgressBarOuterDiameter(this.mProgressBarOuterDiameter);
        this.mTrackProperty.setProgressBarStrokeWidth(this.mProgressBarStrokeWidth);
        this.mTrackProperty.setProgressBarCurrentOuterDiameter(this.mProgressBarOuterDiameter);
        this.mTrackProperty.setProgressBarCurrentStrokeWidth(this.mProgressBarStrokeWidth);
        this.mProgressProperty.setProgressBarCenterX(this.mCenterX);
        this.mProgressProperty.setProgressBarCenterY(this.mCenterY);
        this.mProgressProperty.setProgressBarOuterDiameter(this.mProgressBarOuterDiameter);
        this.mProgressProperty.setProgressBarStrokeWidth(this.mProgressBarStrokeWidth);
        this.mProgressProperty.setProgressBarCurrentOuterDiameter(this.mProgressBarOuterDiameter);
        this.mProgressProperty.setProgressBarCurrentStrokeWidth(this.mProgressBarStrokeWidth);
        this.mTrackPaint.setStrokeWidth(this.mTrackProperty.getProgressBarStrokeWidth());
        this.mProgressPaint.setStrokeWidth(this.mProgressProperty.getProgressBarStrokeWidth());
    }

    public void setTrackColor(int i) {
        this.mTrackProperty.setProgressBarColor(i);
        invalidateSelf();
    }

    /* loaded from: classes5.dex */
    public interface OnProgressStateAnimatorListener {
        default void onErrorAnimationEnd() {
        }

        default void onErrorAnimationStart() {
        }

        default void onPauseAnimationEnd() {
        }

        default void onPauseAnimationStart() {
        }

        default void onRecoverAnimationEnd() {
        }

        default void onRecoverAnimationStart() {
        }

        default void onResumeAnimationEnd() {
        }

        default void onResumeAnimationStart() {
        }
    }

    /* loaded from: classes5.dex */
    public interface OnProgressChangedListener {
        default void onProgressChanged(int i) {
        }

        default void onVisualProgressChanged(float f) {
        }
    }
}
