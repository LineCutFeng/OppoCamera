package com.coui.appcompat.seekbar;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.RequiresApi;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.statelistutil.COUIStateListUtil;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.vision.jn1;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.xj2;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.os.LinearmotorVibrator;
import com.support.seekbar.R$attr;
import com.support.seekbar.R$color;
import com.support.seekbar.R$dimen;
import com.support.seekbar.R$style;
import java.math.BigDecimal;
import java.math.RoundingMode;

@RequiresApi(api = 22)
/* loaded from: classes5.dex */
public class COUISectionSeekBar extends COUISeekBar {
    private static final float DEFORMATION_RELEASE_SPRING_RESPONSE = 0.35f;
    private static final int DEFORMATION_SCALE_FACTOR = 1000;
    private static final float INTERPOLATOR_CONTROL_X1 = 0.0f;
    private static final float INTERPOLATOR_CONTROL_X2 = 0.25f;
    private static final float INTERPOLATOR_CONTROL_Y1 = 0.0f;
    private static final float INTERPOLATOR_CONTROL_Y2 = 1.0f;
    private static final long MOVE_ANIMATOR_DURATION = 100;
    private static final float MOVE_RATIO = 0.4f;
    private int mActionMoveDirection;
    private int mActiveMarkColor;
    private ColorStateList mActiveMarkColorStateList;
    private float mCurrentOffset;
    private COUISpringAnimation mDeformedReleaseAnim;
    private FloatPropertyCompat<COUISectionSeekBar> mDeformedReleaseTransition;
    private int mInactiveMarkColor;
    private ColorStateList mInactiveMarkColorStateList;
    private boolean mIsFastMoving;
    private float mMarkRadius;
    private float mMoveAnimationEndThumbX;
    private float mMoveAnimationStartThumbX;
    private float mMoveAnimationValue;
    private ValueAnimator mMoveAnimator;
    private boolean mOnStopTrackingMask;
    private final PorterDuffXfermode mPorterDuffXfermode;
    private float mThumbX;
    private int mTouchDownPos;
    private float mTouchDownThumbX;

    public COUISectionSeekBar(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void calculateCurIndex() {
        float f;
        float f2;
        int i = this.mProgress;
        float f3 = this.mMoveAnimationEndThumbX;
        float f4 = this.mMoveAnimationStartThumbX;
        boolean z = true;
        if (f3 - f4 > 0.0f) {
            float f5 = this.mThumbX;
            if (this.mIsDragging) {
                f2 = getMoveSectionWidth();
            } else {
                f2 = getSectionWidth();
            }
            i = Math.round(f5 / f2);
        } else if (f3 - f4 < 0.0f) {
            float f6 = (float) ((int) this.mThumbX);
            if (this.mIsDragging) {
                f = getMoveSectionWidth();
            } else {
                f = getSectionWidth();
            }
            i = (int) Math.ceil((double) (f6 / f));
        } else {
            z = false;
        }
        if (isLayoutRtl() && z) {
            i = this.mMax - i;
        }
        checkThumbPosChange(i);
    }

    private void calculateThumbPositionByIndex() {
        int seekBarWidth = getSeekBarWidth();
        this.mThumbX = (((float) (this.mProgress * seekBarWidth)) * 1.0f) / ((float) this.mMax);
        if (isLayoutRtl()) {
            this.mThumbX = ((float) seekBarWidth) - this.mThumbX;
        }
    }

    private void clearDeformationValue(MotionEvent motionEvent) {
        float x = (motionEvent.getX() - ((float) getStart())) - this.mPaddingHorizontal;
        if (x > 0.0f && x < ((float) getSeekBarWidth())) {
            resetDeformationValue();
        }
    }

    private void drawMark(Canvas canvas, int i, float f) {
        int i2;
        float f2;
        int i3;
        float width = ((float) (getWidth() - getEnd())) - this.mPaddingHorizontal;
        float f3 = this.mThumbPosition;
        float f4 = this.mCurThumbRadius;
        float f5 = f3 - f4;
        float f6 = f3 + f4;
        int saveLayer = canvas.saveLayer(null, null, 31);
        this.mPaint.setXfermode(this.mPorterDuffXfermode);
        if (!this.mShowProgress) {
            i2 = this.mInactiveMarkColor;
        } else if (isLayoutRtl()) {
            i2 = this.mInactiveMarkColor;
        } else {
            i2 = this.mActiveMarkColor;
        }
        this.mPaint.setColor(i2);
        float start = ((float) getStart()) + this.mPaddingHorizontal;
        float f7 = width - start;
        int i4 = 0;
        boolean z = false;
        while (true) {
            int i5 = this.mMax;
            if (i4 <= i5) {
                if (this.mShowProgress && !z && ((((float) i4) * f7) / ((float) i5)) + start > ((float) getStart()) + this.mPaddingHorizontal + this.mThumbX) {
                    Paint paint = this.mPaint;
                    if (isLayoutRtl()) {
                        i3 = this.mActiveMarkColor;
                    } else {
                        i3 = this.mInactiveMarkColor;
                    }
                    paint.setColor(i3);
                    z = true;
                }
                float f8 = ((((float) i4) * f7) / ((float) this.mMax)) + start;
                if (isLayoutRtl()) {
                    f2 = -f;
                } else {
                    f2 = f;
                }
                float f9 = f8 + f2;
                float f10 = this.mMarkRadius;
                float f11 = f9 + f10;
                if (f5 > f9 - f10 || f6 < f11) {
                    canvas.drawCircle(f9, (float) i, f10, this.mPaint);
                }
                i4++;
            } else {
                this.mPaint.setXfermode(null);
                canvas.restoreToCount(saveLayer);
                return;
            }
        }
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

    private void drawThumb(Canvas canvas, int i) {
        if (this.mShowThumb) {
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.setStyle(Paint.Style.FILL);
                this.mPaint.setShadowLayer((float) this.mThumbShadowRadiusSize, 0.0f, this.mThumbShadowOffsetY, this.mThumbShadowColor);
            }
            this.mPaint.setColor(this.mThumbColor);
            canvas.drawCircle(this.mThumbPosition, (float) i, this.mCurThumbRadius, this.mPaint);
            if (this.mThumbShadowRadiusSize > 0 && isEnabled()) {
                this.mPaint.clearShadowLayer();
            }
        }
    }

    private float getMoveSectionWidth() {
        return ((float) getSeekBarMoveWidth()) / ((float) this.mMax);
    }

    private float getMoveThumbXByIndex(int i) {
        int seekBarMoveWidth = getSeekBarMoveWidth();
        float f = (float) seekBarMoveWidth;
        float max = Math.max(0.0f, Math.min(((float) (i * seekBarMoveWidth)) / ((float) this.mMax), f));
        if (isLayoutRtl()) {
            return f - max;
        }
        return max;
    }

    /* access modifiers changed from: private */
    public float getScale() {
        return this.mScale * 1000.0f;
    }

    private float getSectionWidth() {
        return ((float) getSeekBarNormalWidth()) / ((float) this.mMax);
    }

    private int getSeekBarMoveWidth() {
        return (int) (((float) ((getWidth() - getStart()) - getEnd())) - (this.mPaddingHorizontal * 2.0f));
    }

    private int getSeekBarNormalWidth() {
        return (int) (((float) ((getWidth() - getStart()) - getEnd())) - (this.mPaddingHorizontal * 2.0f));
    }

    private int getThumbPosByX(float f) {
        int seekBarWidth = getSeekBarWidth();
        if (isLayoutRtl()) {
            f = ((float) seekBarWidth) - f;
        }
        return Math.max(0, Math.min(Math.round((f * ((float) this.mMax)) / ((float) seekBarWidth)), this.mMax));
    }

    private float getThumbXByIndex(int i) {
        int seekBarNormalWidth = getSeekBarNormalWidth();
        float f = (float) seekBarNormalWidth;
        float max = Math.max(0.0f, Math.min(((float) (i * seekBarNormalWidth)) / ((float) this.mMax), f));
        if (isLayoutRtl()) {
            return f - max;
        }
        return max;
    }

    private float getTouchXOfDrawArea(MotionEvent motionEvent) {
        return Math.min(Math.max(0.0f, (motionEvent.getX() - ((float) getStart())) - this.mPaddingHorizontal), (float) getSeekBarWidth());
    }

    private void initDeformedReleaseAnim() {
        if (this.mDeformedReleaseAnim == null) {
            this.mDeformedReleaseAnim = new COUISpringAnimation(this, this.mDeformedReleaseTransition);
            this.mDeformedReleaseAnim.setSpring(xj2.a(0.0f, 0.35f));
        }
    }

    /* access modifiers changed from: private */
    public void invalidateProgress(float f, boolean z) {
        int i;
        float thumbXByIndex = getThumbXByIndex(this.mProgress);
        float subtract = subtract(f, thumbXByIndex);
        float sectionWidth = getSectionWidth();
        if (this.mIsDragging) {
            i = (int) (subtract / sectionWidth);
        } else {
            i = Math.round(subtract / sectionWidth);
        }
        ValueAnimator valueAnimator = this.mMoveAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning() || Float.compare(this.mMoveAnimationEndThumbX, (((float) i) * sectionWidth) + thumbXByIndex) != 0) {
            float f2 = ((float) i) * sectionWidth;
            this.mCurrentOffset = f2;
            this.mOnStopTrackingMask = true;
            startMoveAnimation(thumbXByIndex, f2 + thumbXByIndex, this.mThumbX - thumbXByIndex, z);
        }
    }

    /* access modifiers changed from: private */
    public void setScale(float f) {
        this.mScale = f / 1000.0f;
        calculateTouchDeformationValue();
    }

    private void startMoveAnimation(float f, float f2, float f3, boolean z) {
        ValueAnimator valueAnimator;
        if (Float.compare(this.mThumbX, f2) != 0 && ((valueAnimator = this.mMoveAnimator) == null || !valueAnimator.isRunning() || Float.compare(this.mMoveAnimationEndThumbX, f2) != 0)) {
            this.mMoveAnimationEndThumbX = f2;
            this.mMoveAnimationStartThumbX = f;
            if (z) {
                if (this.mMoveAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.mMoveAnimator = valueAnimator2;
                    valueAnimator2.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.25f, 1.0f));
                    this.mMoveAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.seekbar.COUISectionSeekBar.3
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                            COUISectionSeekBar.this.mMoveAnimationValue = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                            COUISectionSeekBar cOUISectionSeekBar = COUISectionSeekBar.this;
                            cOUISectionSeekBar.mThumbX = (COUISectionSeekBar.this.mCurrentOffset * 0.6f) + (COUISectionSeekBar.this.mMoveAnimationValue * COUISectionSeekBar.MOVE_RATIO) + cOUISectionSeekBar.mMoveAnimationStartThumbX;
                            COUISectionSeekBar.this.invalidate();
                            COUISectionSeekBar.this.calculateCurIndex();
                        }
                    });
                    this.mMoveAnimator.addListener(new Animator.AnimatorListener() { // from class: com.coui.appcompat.seekbar.COUISectionSeekBar.4
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                            if (COUISectionSeekBar.this.mOnStopTrackingMask) {
                                COUISectionSeekBar.this.onStopTrackingTouch(true);
                                COUISectionSeekBar.this.mOnStopTrackingMask = false;
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (COUISectionSeekBar.this.mOnStopTrackingMask) {
                                COUISectionSeekBar.this.onStopTrackingTouch(true);
                                COUISectionSeekBar.this.mOnStopTrackingMask = false;
                            }
                            if (COUISectionSeekBar.this.mIsFastMoving) {
                                COUISectionSeekBar.this.mIsFastMoving = false;
                                COUISectionSeekBar cOUISectionSeekBar = COUISectionSeekBar.this;
                                cOUISectionSeekBar.invalidateProgress(cOUISectionSeekBar.mLastX, true);
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                        }
                    });
                }
                this.mMoveAnimator.cancel();
                this.mMoveAnimator.setDuration(100L);
                this.mMoveAnimator.setFloatValues(f3, f2 - f);
                this.mMoveAnimator.start();
                return;
            }
            this.mThumbX = (f2 + f) - f;
            calculateCurIndex();
            this.mOnStopTrackingMask = false;
        } else if (this.mOnStopTrackingMask) {
            onStopTrackingTouch(true);
            this.mOnStopTrackingMask = false;
        }
    }

    private void trackTouchEvent(MotionEvent motionEvent, float f) {
        float f2;
        float f3;
        if (isLayoutRtl()) {
            f2 = (((((float) getWidth()) - motionEvent.getX()) - ((float) getEnd())) - this.mPaddingHorizontal) / ((float) getSeekBarWidth());
        } else {
            f2 = ((motionEvent.getX() - ((float) getStart())) - this.mPaddingHorizontal) / ((float) getSeekBarWidth());
        }
        setTouchScale(f2, false);
        executeTouchGlitterEffectAnim();
        float subtract = subtract(f, this.mTouchDownThumbX);
        if (subtract < 0.0f) {
            f3 = subtract - 0.1f;
        } else {
            f3 = subtract + 0.1f;
        }
        float moveSectionWidth = getMoveSectionWidth();
        int floatValue = (int) new BigDecimal(Float.toString(f3)).divide(new BigDecimal(Float.toString(moveSectionWidth)), RoundingMode.FLOOR).floatValue();
        float f4 = ((float) floatValue) * moveSectionWidth;
        if (isLayoutRtl()) {
            floatValue = -floatValue;
        }
        this.mCurrentOffset = f3;
        if (Math.abs((this.mTouchDownPos + floatValue) - this.mProgress) > 0) {
            float f5 = this.mTouchDownThumbX;
            startMoveAnimation(f5, f4 + f5, this.mMoveAnimationValue, true);
        } else {
            this.mThumbX = kw5.a(this.mCurrentOffset, f4, 0.6f, this.mTouchDownThumbX + f4);
            invalidate();
        }
        this.mLastX = f;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.view.View
    public void draw(Canvas canvas) {
        if (this.mThumbX == -1.0f) {
            calculateThumbPositionByIndex();
        }
        super.draw(canvas);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void drawActiveTrack(Canvas canvas, float f) {
        float f2;
        int seekBarCenterY = getSeekBarCenterY();
        float f3 = this.mHeightTopDeformedUpValue - this.mHeightBottomDeformedDownValue;
        float min = Math.min(this.mThumbX, (float) getSeekBarWidth()) + ((float) getStart()) + this.mPaddingHorizontal;
        if (isLayoutRtl()) {
            f2 = -f3;
        } else {
            f2 = f3;
        }
        this.mThumbPosition = min + f2;
        this.mLabelX = this.mThumbX;
        drawProgress(canvas);
        drawGlitterEffect(canvas);
        drawMark(canvas, seekBarCenterY, f3);
        drawThumb(canvas, seekBarCenterY);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void handleMotionEventDown(MotionEvent motionEvent) {
        float touchXOfDrawArea = getTouchXOfDrawArea(motionEvent);
        this.mTouchDownX = touchXOfDrawArea;
        this.mLastX = touchXOfDrawArea;
        this.mIsBumpingEdges = false;
        executeThumbScaleAnim(motionEvent);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void handleMotionEventMove(MotionEvent motionEvent) {
        resetBumpingEdges();
        clearDeformationValue(motionEvent);
        float touchXOfDrawArea = getTouchXOfDrawArea(motionEvent);
        int i = -1;
        if (this.mIsDragging) {
            float f = this.mLastX;
            if (touchXOfDrawArea - f > 0.0f) {
                i = 1;
            } else if (touchXOfDrawArea - f >= 0.0f) {
                i = 0;
            }
            if (i == (-this.mActionMoveDirection)) {
                this.mActionMoveDirection = i;
                int i2 = this.mTouchDownPos;
                int i3 = this.mProgress;
                if (i2 != i3) {
                    this.mTouchDownPos = i3;
                    this.mTouchDownThumbX = getMoveThumbXByIndex(i3);
                    this.mMoveAnimationValue = 0.0f;
                }
                ValueAnimator valueAnimator = this.mMoveAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            trackTouchEvent(motionEvent, touchXOfDrawArea);
        } else if (isToucheInSeekBar(motionEvent)) {
            if (Math.abs(motionEvent.getX() - ((this.mTouchDownX + ((float) getStart())) + this.mPaddingHorizontal)) > ((float) this.mTouchSlop)) {
                this.mClickAnim.cancel();
                this.mDeformedReleaseAnim.cancel();
                startDrag();
                touchAnim();
                int thumbPosByX = getThumbPosByX(this.mTouchDownX);
                this.mTouchDownPos = thumbPosByX;
                checkThumbPosChange(thumbPosByX);
                float moveThumbXByIndex = getMoveThumbXByIndex(this.mTouchDownPos);
                this.mTouchDownThumbX = moveThumbXByIndex;
                this.mMoveAnimationValue = 0.0f;
                this.mThumbX = moveThumbXByIndex;
                invalidate();
                trackTouchEvent(motionEvent, touchXOfDrawArea);
                if (touchXOfDrawArea - this.mTouchDownX > 0.0f) {
                    i = 1;
                }
                this.mActionMoveDirection = i;
            }
        } else {
            return;
        }
        this.mLastX = touchXOfDrawArea;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void handleMotionEventUp(MotionEvent motionEvent) {
        releaseThumbScaleAnim();
        float touchXOfDrawArea = getTouchXOfDrawArea(motionEvent);
        if (this.mIsDragging) {
            ValueAnimator valueAnimator = this.mMoveAnimator;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.mIsFastMoving = true;
            }
            float f = this.mScale;
            if (f < 0.0f) {
                this.mDeformedReleaseAnim.setStartValue(f * 1000.0f);
                this.mDeformedReleaseAnim.animateToFinalPosition(0.0f);
                onStopTrackingTouch(true);
            } else if (f > 1.0f) {
                this.mDeformedReleaseAnim.setStartValue(f * 1000.0f);
                this.mDeformedReleaseAnim.animateToFinalPosition(1000.0f);
                onStopTrackingTouch(true);
            } else if (!this.mIsFastMoving) {
                invalidateProgress(touchXOfDrawArea, true);
            }
            onStopTrackingTouch(false);
            setPressed(false);
            releaseAnim();
        } else if (motionEvent.getAction() != 3 && isEnabled() && touchInSeekBar(motionEvent, this)) {
            invalidateProgress(touchXOfDrawArea, false);
            animForClick(touchXOfDrawArea);
            releaseAnim();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void onClickAnimationUpdate(float f) {
        this.mThumbX = (float) ((int) f);
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mThumbX = -1.0f;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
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
        Object obj = this.mLinearMotorVibrator;
        if (obj == null) {
            return false;
        }
        VibrateUtils.setLinearMotorVibratorStrength((LinearmotorVibrator) obj, 0, this.mProgress, this.mMax, 200, 2000);
        return true;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void performFeedback() {
        if (this.mEnableVibrator) {
            if ((!this.mHasMotorVibrator || !this.mEnableAdaptiveVibrator || !performAdaptiveFeedback()) && !performHapticFeedback(308)) {
                performHapticFeedback(302);
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mInactiveMarkColor = getColor(this, this.mInactiveMarkColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_inactive_mark_selector));
        this.mActiveMarkColor = getColor(this, this.mActiveMarkColorStateList, COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_active_mark_selector));
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar
    public void setMax(int i) {
        if (i < getMin()) {
            i = getMin();
        }
        if (i != this.mMax) {
            setLocalMax(i);
            if (this.mProgress > i) {
                setProgress(i);
            }
            calculateThumbPositionByIndex();
        }
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void setProgress(int i, boolean z, boolean z2) {
        if (this.mProgress == Math.max(0, Math.min(i, this.mMax))) {
            return;
        }
        if (z) {
            checkThumbPosChange(i, false, z2);
            calculateThumbPositionByIndex();
            startTransitionAnim(i, z2);
            return;
        }
        checkThumbPosChange(i, false, z2);
        if (getWidth() != 0) {
            calculateThumbPositionByIndex();
            this.mMoveAnimationEndThumbX = this.mThumbX;
            invalidate();
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void setProgressRect() {
        float seekBarWidth = (float) getSeekBarWidth();
        int seekBarCenterY = getSeekBarCenterY();
        if (isLayoutRtl()) {
            float start = ((float) getStart()) + this.mPaddingHorizontal + seekBarWidth;
            float start2 = ((float) getStart()) + this.mPaddingHorizontal + this.mThumbX;
            RectF rectF = this.mProgressRect;
            float f = start2 - this.mHeightTopDeformedUpValue;
            float f2 = this.mHeightBottomDeformedDownValue;
            float f3 = (float) seekBarCenterY;
            float f4 = this.mProgressHeight;
            float f5 = this.mWidthDeformedValue;
            rectF.set(f + f2, (f3 - (f4 / 2.0f)) + f5, (start - this.mHeightBottomDeformedUpValue) + f2, ((f4 / 2.0f) + f3) - f5);
        } else {
            float start3 = ((float) getStart()) + this.mPaddingHorizontal;
            float f6 = this.mThumbX + start3;
            RectF rectF2 = this.mProgressRect;
            float f7 = this.mHeightBottomDeformedDownValue;
            float f8 = (start3 - f7) + this.mHeightBottomDeformedUpValue;
            float f9 = (float) seekBarCenterY;
            float f10 = this.mProgressHeight;
            float f11 = this.mWidthDeformedValue;
            rectF2.set(f8, (f9 - (f10 / 2.0f)) + f11, (f6 + this.mHeightTopDeformedUpValue) - f7, ((f10 / 2.0f) + f9) - f11);
        }
        RectF rectF3 = this.mProgressRect;
        float f12 = rectF3.left;
        float f13 = this.mProgressHeight;
        rectF3.left = f12 - (f13 / 2.0f);
        rectF3.right = (f13 / 2.0f) + rectF3.right;
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar
    public void startTransitionAnim(int i, boolean z) {
        AnonymousClass2 r4 = new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.seekbar.COUISectionSeekBar.2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
            public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z2, float f, float f2) {
                COUISectionSeekBar.this.onStopTrackingTouch(true);
            }
        };
        int i2 = (int) this.mLabelX;
        int i3 = (int) this.mThumbX;
        this.mClickAnim.cancel();
        COUIDynamicAnimation.OnAnimationEndListener onAnimationEndListener = this.mLastEndClickListener;
        if (onAnimationEndListener != null) {
            this.mClickAnim.removeEndListener(onAnimationEndListener);
        }
        this.mClickAnim.addEndListener(r4);
        this.mClickAnim.setStartValue((float) i2);
        onStartTrackingTouch(true);
        this.mClickAnim.animateToFinalPosition((float) i3);
        this.mLastEndClickListener = r4;
    }

    public COUISectionSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSectionSeekBarStyle);
    }

    public COUISectionSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.COUISectionSeekBar);
    }

    public COUISectionSeekBar(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mPorterDuffXfermode = new PorterDuffXfermode(PorterDuff.Mode.SRC);
        this.mOnStopTrackingMask = false;
        this.mThumbX = -1.0f;
        this.mIsFastMoving = false;
        this.mTouchDownPos = -1;
        this.mTouchDownThumbX = 0.0f;
        this.mDeformedReleaseTransition = new FloatPropertyCompat<COUISectionSeekBar>("deformedReleaseTransition") { // from class: com.coui.appcompat.seekbar.COUISectionSeekBar.1
            public float getValue(COUISectionSeekBar cOUISectionSeekBar) {
                return cOUISectionSeekBar.getScale();
            }

            public void setValue(COUISectionSeekBar cOUISectionSeekBar, float f) {
                cOUISectionSeekBar.setScale(f);
            }
        };
        this.mMarkRadius = (float) getResources().getDimensionPixelSize(R$dimen.coui_section_seekbar_tick_mark_radius);
        Context context2 = getContext();
        int i3 = R$color.coui_seekbar_inactive_mark_selector;
        this.mInactiveMarkColorStateList = COUIStateListUtil.createColorStateList(COUIContextUtil.getColor(context2, i3), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_inactive_mark_disable_color));
        Context context3 = getContext();
        int i4 = R$color.coui_seekbar_active_mark_selector;
        this.mActiveMarkColorStateList = COUIStateListUtil.createColorStateList(COUIContextUtil.getColor(context3, i4), COUIContextUtil.getColor(getContext(), R$color.coui_seekbar_active_mark_disable_color));
        this.mInactiveMarkColor = getColor(this, this.mInactiveMarkColorStateList, COUIContextUtil.getColor(getContext(), i3));
        this.mActiveMarkColor = getColor(this, this.mActiveMarkColorStateList, COUIContextUtil.getColor(getContext(), i4));
        initDeformedReleaseAnim();
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar, com.oplus.aiunit.vision.yx0
    public /* bridge */ /* synthetic */ void onAnimationStart(jn1 jn1) {
    }
}
