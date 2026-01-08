package com.coui.appcompat.segmentbutton;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.accessibilityutil.COUIAccessibilityUtil;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.coui.appcompat.uiutil.UIUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.pl2;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.segmentbutton.R$color;
import com.support.segmentbutton.R$dimen;
import com.support.segmentbutton.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes5.dex */
public class COUISegmentButtonLayout extends LinearLayout implements ISegmentButtonLayout {
    private static final int COLOR_ANIMATOR_TIME = 300;
    private static final float DEFAULT_OVER_STIFFNESS = 0.12f;
    private static final int DEFAULT_SELECT_POSITION = 0;
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.3f;
    private static final int GRID_NUMBER_LARGE = 8;
    private static final int GRID_NUMBER_MEDIUM = 6;
    private static final int GRID_NUMBER_SMALL = 4;
    private static final float SHADOW_DX = 0.0f;
    private static final String TAG = "COUISegmentButtonLayout";
    private AttributeSet mAttrs;
    private int mBackgroundColor;
    private final Path mBackgroundPath;
    private final ArrayList<TextView> mButtons;
    private final ArrayList<Integer> mChildWidths;
    private final Paint mContainerPaint;
    private float mCustomTextSizePx;
    private SegmentButtonDrawDelegate mDrawDelegate;
    private boolean mEnableRubberEffect;
    private boolean mEnableTextScale;
    private float mIndicatorCenterLastX;
    private float mIndicatorCenterX;
    private float mIndicatorCenterY;
    private int mIndicatorColor;
    private float mIndicatorHeight;
    private final Paint mIndicatorPaint;
    private final RectF mIndicatorRectF;
    private float mIndicatorScale;
    private COUIPressFeedbackHelper mIndicatorScaleHelper;
    private final int mIndicatorShadowOffset;
    private float mIndicatorWidth;
    private boolean mIsDragging;
    private boolean mIsNeedVibration;
    private boolean mIsResponsiveWidthEnabled;
    private boolean mIsSizeChanged;
    private int mLastSelectedPosition;
    private int mLastTouchPosition;
    private float mLastX;
    private OnSelectedSegmentChangeListener mOnSelectedSegmentChangeListener;
    private int mOverDistance;
    private float mOverStiffness;
    private final ArrayList<COUIPressFeedbackHelper> mPressScaleHelper;
    private float mResponse;
    private final ResponsiveUIModel mResponsiveUIModel;
    private final int mSegmentMinWidth;
    private final int mSegmentPaddingHorizontal;
    private String[] mSegmentStrings;
    private int mSelectedPosition;
    private int mSelectedTextColor;
    private int mShadowColor;
    private final int mShadowRadius;
    private SmoothRoundCornerHelper mSmoothRoundCornerHelper;
    private COUISpringAnimation mSpringAnimationPos;
    private COUISpringAnimation mSpringAnimationRubber;
    private COUISpringAnimation mSpringAnimationWidth;
    private int mStyleAttr;
    private int mStyleRes;
    private int mSwitchDistance;
    private final ArrayList<SegmentButtonTextColorChangeHelper> mTextColorChangeHelper;
    private TextPaint mTextPaint;
    private final TextView mTextView;
    private final Rect mTmpRect;
    private final RectF mTmpRectF;
    private int mTouchPosition;
    private int mTouchSlop;
    private int mUnselectedTextColor;

    /* loaded from: classes5.dex */
    public static class IndexLengthPair {
        int mIndex;
        int mLength;

        public IndexLengthPair(int i, int i2) {
            this.mIndex = i;
            this.mLength = i2;
        }
    }

    /* loaded from: classes5.dex */
    public interface OnSelectedSegmentChangeListener {
        void onSelectedSegmentChange(int i, int i2, float f);
    }

    /* loaded from: classes5.dex */
    public interface SegmentButtonDrawDelegate {
        default Paint[] getCustomBackgroundPaint() {
            Paint customBackrgoundPaint = setCustomBackrgoundPaint();
            if (customBackrgoundPaint != null) {
                return new Paint[]{customBackrgoundPaint};
            }
            return null;
        }

        default Paint[] getCustomIndicatorPaint() {
            Paint customIndicatorPaint = setCustomIndicatorPaint();
            if (customIndicatorPaint != null) {
                return new Paint[]{customIndicatorPaint};
            }
            return null;
        }

        @Deprecated
        default Boolean needProxy() {
            return Boolean.TRUE;
        }

        @Deprecated
        default Paint setCustomBackrgoundPaint() {
            return null;
        }

        @Deprecated
        default Paint setCustomIndicatorPaint() {
            return null;
        }
    }

    /* loaded from: classes5.dex */
    public class SegmentButtonTextColorChangeHelper {
        private final ArgbEvaluator mColorEvaluator = new ArgbEvaluator();
        private float mCurrentFraction = 0.0f;
        private TextView mSegment;
        private final ValueAnimator mTextColorSelectAnimator;
        private final ValueAnimator mTextColorUnSelectAnimator;

        public SegmentButtonTextColorChangeHelper(TextView textView) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mTextColorSelectAnimator = ofFloat;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mTextColorUnSelectAnimator = ofFloat2;
            this.mSegment = textView;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(COUISegmentButtonLayout.this) { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonTextColorChangeHelper.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SegmentButtonTextColorChangeHelper.this.mCurrentFraction = valueAnimator.getAnimatedFraction();
                    SegmentButtonTextColorChangeHelper.this.mSegment.setTextColor(((Integer) SegmentButtonTextColorChangeHelper.this.mColorEvaluator.evaluate(SegmentButtonTextColorChangeHelper.this.mCurrentFraction, Integer.valueOf(COUISegmentButtonLayout.this.mUnselectedTextColor), Integer.valueOf(COUISegmentButtonLayout.this.mSelectedTextColor))).intValue());
                }
            });
            ofFloat.setDuration(300L);
            ofFloat.setInterpolator(new COUIMoveEaseInterpolator());
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(COUISegmentButtonLayout.this) { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.SegmentButtonTextColorChangeHelper.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SegmentButtonTextColorChangeHelper.this.mCurrentFraction = 1.0f - valueAnimator.getAnimatedFraction();
                    SegmentButtonTextColorChangeHelper.this.mSegment.setTextColor(((Integer) SegmentButtonTextColorChangeHelper.this.mColorEvaluator.evaluate(SegmentButtonTextColorChangeHelper.this.mCurrentFraction, Integer.valueOf(COUISegmentButtonLayout.this.mUnselectedTextColor), Integer.valueOf(COUISegmentButtonLayout.this.mSelectedTextColor))).intValue());
                }
            });
            ofFloat2.setDuration(300L);
            ofFloat2.setInterpolator(new COUIMoveEaseInterpolator());
        }

        public void startAnimation(boolean z) {
            if (z) {
                this.mTextColorUnSelectAnimator.cancel();
                this.mTextColorSelectAnimator.setCurrentFraction(this.mCurrentFraction);
                this.mTextColorSelectAnimator.start();
                return;
            }
            this.mTextColorSelectAnimator.cancel();
            this.mTextColorUnSelectAnimator.setCurrentFraction(1.0f - this.mCurrentFraction);
            this.mTextColorUnSelectAnimator.start();
        }
    }

    /* loaded from: classes5.dex */
    public final class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothType;

        public SmoothRoundCornerHelper() {
            this.mPathAdapter = null;
            int smoothStyleType = RoundCornerUtil.getSmoothStyleType();
            this.mSmoothType = smoothStyleType;
            if (smoothStyleType == 1) {
                this.mPathAdapter = new OplusPathAdapter(COUISegmentButtonLayout.this.mBackgroundPath, smoothStyleType);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothType() {
            return this.mSmoothType;
        }

        public void updatePath(RectF rectF, float f) {
            COUIShapePath.getRoundRectPath(COUISegmentButtonLayout.this.mBackgroundPath, rectF, f);
        }
    }

    public COUISegmentButtonLayout(Context context) {
        this(context, null);
    }

    private void animateIndicatorToPosition(int i) {
        COUISpringAnimation cOUISpringAnimation = this.mSpringAnimationRubber;
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            this.mSpringAnimationRubber.cancel();
        }
        TextView segmentAt = getSegmentAt(i);
        if (segmentAt == null) {
            COUILog.w(TAG, i + "out of range of segment button layout");
            return;
        }
        float left = (float) segmentAt.getLeft();
        float right = (float) segmentAt.getRight();
        float f = (left + right) / 2.0f;
        ensureSpringAnimation();
        this.mSpringAnimationPos.setStartValue(this.mIndicatorCenterX);
        this.mSpringAnimationPos.animateToFinalPosition(f);
        this.mIndicatorCenterLastX = f;
        this.mSpringAnimationWidth.setStartValue(this.mIndicatorWidth);
        this.mSpringAnimationWidth.animateToFinalPosition(right - left);
    }

    private void attemptClaimDrag() {
        if (getParent() instanceof ViewGroup) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005a, code lost:
        if (r6 >= r0) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005c, code lost:
        r4[((com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.IndexLengthPair) r1.get(r6)).mIndex] = r7;
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0069, code lost:
        r13 = 0.0f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void calculateChildrenWidths(float r13) {
        /*
            r12 = this;
            java.util.ArrayList<android.widget.TextView> r0 = r12.mButtons
            int r0 = r0.size()
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = r2
        L_0x0010:
            if (r3 >= r0) goto L_0x0029
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair r4 = new com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair
            java.util.ArrayList<android.widget.TextView> r5 = r12.mButtons
            java.lang.Object r5 = r5.get(r3)
            android.widget.TextView r5 = (android.widget.TextView) r5
            int r5 = r12.getSegmentTextWidth(r5)
            r4.<init>(r3, r5)
            r1.add(r4)
            int r3 = r3 + 1
            goto L_0x0010
        L_0x0029:
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$2 r3 = new com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$2
            r3.<init>()
            java.util.Collections.sort(r1, r3)
            float r3 = (float) r0
            float r3 = r13 / r3
            float[] r4 = new float[r0]
            r5 = -1
            r6 = r2
            r7 = r3
            r8 = r5
        L_0x003a:
            r9 = 0
            if (r6 >= r0) goto L_0x0072
            java.lang.Object r10 = r1.get(r6)
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair r10 = (com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.IndexLengthPair) r10
            int r10 = r10.mLength
            float r10 = (float) r10
            int r11 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r11 >= 0) goto L_0x0058
            java.lang.Object r9 = r1.get(r6)
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair r9 = (com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.IndexLengthPair) r9
            int r9 = r9.mIndex
            r4[r9] = r10
            float r13 = r13 - r10
            int r6 = r6 + 1
            goto L_0x003a
        L_0x0058:
            if (r8 != r6) goto L_0x006b
        L_0x005a:
            if (r6 >= r0) goto L_0x0069
            java.lang.Object r13 = r1.get(r6)
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair r13 = (com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.IndexLengthPair) r13
            int r13 = r13.mIndex
            r4[r13] = r7
            int r6 = r6 + 1
            goto L_0x005a
        L_0x0069:
            r13 = r9
            goto L_0x0072
        L_0x006b:
            int r7 = r0 - r6
            float r7 = (float) r7
            float r7 = r13 / r7
            r8 = r6
            goto L_0x003a
        L_0x0072:
            if (r8 != r5) goto L_0x008c
            java.util.ArrayList<java.lang.Integer> r13 = r12.mChildWidths
            r13.clear()
        L_0x0079:
            if (r2 >= r0) goto L_0x008b
            java.util.ArrayList<java.lang.Integer> r13 = r12.mChildWidths
            int r1 = java.lang.Math.round(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.add(r1)
            int r2 = r2 + 1
            goto L_0x0079
        L_0x008b:
            return
        L_0x008c:
            int r3 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r3 <= 0) goto L_0x00a8
            r3 = r2
        L_0x0091:
            int r5 = r0 + -1
            if (r3 >= r5) goto L_0x00a8
            java.lang.Object r6 = r1.get(r3)
            com.coui.appcompat.segmentbutton.COUISegmentButtonLayout$IndexLengthPair r6 = (com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.IndexLengthPair) r6
            int r6 = r6.mIndex
            r7 = r4[r6]
            float r5 = (float) r5
            float r5 = r13 / r5
            float r5 = r5 + r7
            r4[r6] = r5
            int r3 = r3 + 1
            goto L_0x0091
        L_0x00a8:
            java.util.ArrayList<java.lang.Integer> r13 = r12.mChildWidths
            r13.clear()
        L_0x00ad:
            if (r2 >= r0) goto L_0x00c1
            java.util.ArrayList<java.lang.Integer> r13 = r12.mChildWidths
            r1 = r4[r2]
            int r1 = java.lang.Math.round(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.add(r1)
            int r2 = r2 + 1
            goto L_0x00ad
        L_0x00c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.calculateChildrenWidths(float):void");
    }

    private static double[] calculateRubberBand(double d, double d2, double[] dArr) {
        double[] dArr2 = new double[dArr.length];
        for (int i = 0; i < dArr.length; i++) {
            if (d2 == 0.0d || d == 0.0d) {
                dArr2[i] = 0.0d;
            } else {
                dArr2[i] = Math.signum(dArr[i]) * (1.0d - (1.0d / (((Math.abs(dArr[i]) * d) / d2) + 1.0d))) * d2;
            }
        }
        return dArr2;
    }

    private void drawButtonBackground(Canvas canvas, Paint paint) {
        drawSmoothRoundRect(canvas, this.mTmpRectF, paint);
    }

    private void drawIndicator(Canvas canvas, Boolean bool, Paint paint) {
        if (bool.booleanValue()) {
            int save = canvas.save();
            canvas.translate((float) getScrollX(), (float) getScrollY());
            float drawableRadius = getDrawableRadius(this.mIndicatorRectF);
            Path path = new Path();
            path.reset();
            path.addRoundRect(this.mIndicatorRectF, drawableRadius, drawableRadius, Path.Direction.CCW);
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawRoundRect(this.mIndicatorRectF, drawableRadius, drawableRadius, paint);
            canvas.restoreToCount(save);
            return;
        }
        canvas.save();
        drawSmoothRoundRect(canvas, this.mIndicatorRectF, paint);
        canvas.restore();
    }

    private void drawSmoothRoundRect(Canvas canvas, RectF rectF, Paint paint) {
        float drawableRadius = getDrawableRadius(rectF);
        int smoothType = this.mSmoothRoundCornerHelper.getSmoothType();
        if (smoothType == 0) {
            this.mBackgroundPath.reset();
            this.mSmoothRoundCornerHelper.updatePath(rectF, drawableRadius);
            canvas.clipPath(this.mBackgroundPath);
            canvas.drawRect(rectF, paint);
        } else if (smoothType != 1) {
            canvas.drawRoundRect(rectF, drawableRadius, drawableRadius, paint);
        } else {
            OplusPathAdapter pathAdapter = this.mSmoothRoundCornerHelper.getPathAdapter();
            this.mBackgroundPath.reset();
            pathAdapter.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, drawableRadius, drawableRadius, Path.Direction.CCW);
            canvas.clipPath(this.mBackgroundPath);
            canvas.drawRect(rectF, paint);
        }
    }

    private void ensureIndicatorScaleAnimation() {
        if (this.mIndicatorScaleHelper == null) {
            COUIPressFeedbackHelper cOUIPressFeedbackHelper = new COUIPressFeedbackHelper(getContext());
            this.mIndicatorScaleHelper = cOUIPressFeedbackHelper;
            cOUIPressFeedbackHelper.setCallback(new COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback() { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.4
                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public int getTargetHeight() {
                    return (int) COUISegmentButtonLayout.this.mIndicatorHeight;
                }

                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public int getTargetWidth() {
                    return (int) COUISegmentButtonLayout.this.mIndicatorWidth;
                }

                @Override // com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper.COUIPressFeedbackHelperCallback
                public void onScaleUpdate(float f) {
                    COUISegmentButtonLayout.this.mIndicatorScale = f;
                    COUISegmentButtonLayout.this.updateIndicatorRect();
                }
            });
        }
    }

    private void ensureSpringAnimation() {
        if (this.mSpringAnimationPos == null) {
            COUISpringForce cOUISpringForce = new COUISpringForce();
            cOUISpringForce.setBounce(0.0f);
            cOUISpringForce.setResponse(this.mResponse);
            COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorCenterX));
            this.mSpringAnimationPos = cOUISpringAnimation;
            cOUISpringAnimation.setSpring(cOUISpringForce);
            this.mSpringAnimationPos.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.nl2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUISegmentButtonLayout.this.lambda$ensureSpringAnimation$0(cOUIDynamicAnimation, f, f2);
                }
            });
            this.mSpringAnimationPos.addEndListener(new COUIDynamicAnimation.OnAnimationEndListener() { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.3
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
                public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
                    COUISegmentButtonLayout.this.mEnableRubberEffect = true;
                }
            });
        }
        if (this.mSpringAnimationWidth == null) {
            COUISpringForce cOUISpringForce2 = new COUISpringForce();
            cOUISpringForce2.setBounce(0.0f);
            cOUISpringForce2.setResponse(this.mResponse);
            COUISpringAnimation cOUISpringAnimation2 = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorWidth));
            this.mSpringAnimationWidth = cOUISpringAnimation2;
            cOUISpringAnimation2.setSpring(cOUISpringForce2);
            this.mSpringAnimationWidth.addUpdateListener(new COUIDynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.ol2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                    COUISegmentButtonLayout.this.lambda$ensureSpringAnimation$1(cOUIDynamicAnimation, f, f2);
                }
            });
        }
        if (this.mSpringAnimationRubber == null) {
            COUISpringForce cOUISpringForce3 = new COUISpringForce();
            cOUISpringForce3.setBounce(0.0f);
            cOUISpringForce3.setResponse(this.mResponse);
            COUISpringAnimation cOUISpringAnimation3 = new COUISpringAnimation(new FloatValueHolder(this.mIndicatorCenterX));
            this.mSpringAnimationRubber = cOUISpringAnimation3;
            cOUISpringAnimation3.setSpring(cOUISpringForce3);
            this.mSpringAnimationRubber.addUpdateListener(new pl2(this, 0));
        }
        ensureIndicatorScaleAnimation();
    }

    private void executeScaleAnimatorAt(boolean z, int i) {
        if (i >= 0 && i < this.mPressScaleHelper.size()) {
            this.mPressScaleHelper.get(i).executeFeedbackAnimator(z);
        }
    }

    private void executeTextColorChangeAnimatorAt(boolean z, int i) {
        if (i >= 0 && i < this.mTextColorChangeHelper.size()) {
            this.mTextColorChangeHelper.get(i).startAnimation(z);
        }
    }

    private float getDrawableRadius(@NonNull RectF rectF) {
        return (rectF.bottom - rectF.top) / 2.0f;
    }

    private float getPositionChangeProgress() {
        int i = 0;
        int i2 = -1;
        while (true) {
            if (i >= this.mButtons.size()) {
                i = -1;
                break;
            }
            if (((float) (this.mButtons.get(i).getRight() + this.mButtons.get(i).getLeft())) / 2.0f >= this.mIndicatorCenterX) {
                break;
            }
            i2 = i;
            i++;
        }
        if (i2 == -1 || i == -1) {
            return 0.0f;
        }
        float right = ((float) (this.mButtons.get(i2).getRight() + this.mButtons.get(i2).getLeft())) / 2.0f;
        return ((this.mIndicatorCenterX - right) / ((((float) (this.mButtons.get(i).getRight() + this.mButtons.get(i).getLeft())) / 2.0f) - right)) + ((float) i2);
    }

    private int getResponsiveWidth() {
        int screenWidthMetrics = UIUtil.getScreenWidthMetrics(getContext());
        int screenHeightMetrics = UIUtil.getScreenHeightMetrics(getContext());
        this.mResponsiveUIModel.rebuild(screenWidthMetrics, screenHeightMetrics).chooseMargin(MarginType.MARGIN_SMALL);
        if (COUIResponsiveUtils.isLargeScreen(getContext(), screenWidthMetrics, screenHeightMetrics)) {
            return this.mResponsiveUIModel.calculateGridWidth(8);
        }
        if (COUIResponsiveUtils.isMediumScreen(getContext(), screenWidthMetrics, screenHeightMetrics)) {
            return this.mResponsiveUIModel.calculateGridWidth(6);
        }
        return this.mResponsiveUIModel.calculateGridWidth(4);
    }

    private int getSegmentTextWidth(TextView textView) {
        TextPaint textPaint = this.mTextPaint;
        if (textPaint == null) {
            textPaint = textView.getPaint();
        }
        return Math.max((this.mSegmentPaddingHorizontal * 2) + ((int) textPaint.measureText(textView.getText().toString())), this.mSegmentMinWidth);
    }

    private int getSelectedIndexFromX(MotionEvent motionEvent) {
        for (int i = 0; i < this.mButtons.size(); i++) {
            if (isInsideView(this.mButtons.get(i), motionEvent.getX())) {
                return i;
            }
        }
        return -1;
    }

    private void handleActionCancel() {
        resetTouchEffect();
        this.mIsDragging = false;
    }

    private void handleRubberBandEffect(float f) {
        if (this.mEnableRubberEffect) {
            this.mLastX = f;
            this.mEnableRubberEffect = false;
        }
        float f2 = f - this.mLastX;
        if (f2 != 0.0f) {
            double[] calculateRubberBand = calculateRubberBand((double) this.mOverStiffness, (double) this.mOverDistance, new double[]{(double) f2});
            ensureSpringAnimation();
            this.mSpringAnimationRubber.setStartValue(this.mIndicatorCenterX);
            this.mSpringAnimationRubber.animateToFinalPosition(this.mIndicatorCenterLastX + ((float) calculateRubberBand[0]));
        }
    }

    private void initPaint() {
        this.mContainerPaint.setStyle(Paint.Style.FILL);
        this.mContainerPaint.setAntiAlias(true);
        this.mIndicatorPaint.setStyle(Paint.Style.FILL);
        this.mIndicatorPaint.setAntiAlias(true);
        TextViewCompat.setTextAppearance(this.mTextView, R$style.couiTextButtonM);
        refreshTextPaint();
    }

    private void initStateEffectBackground(View view) {
        Drawable background = view.getBackground();
        if (view instanceof TextView) {
            COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
            cOUIStrokeDrawable.setStrokeType(1);
            view.setDefaultFocusHighlightEnabled(false);
            cOUIStrokeDrawable.setCallback(view);
            COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 0);
            Drawable[] drawableArr = new Drawable[3];
            if (background == null) {
                background = new ColorDrawable(0);
            }
            drawableArr[0] = background;
            drawableArr[1] = cOUIMaskEffectDrawable;
            drawableArr[2] = cOUIStrokeDrawable;
            view.setBackground(new COUIStateEffectDrawable(drawableArr));
        }
    }

    private void initializeSegmentButton(final TextView textView, final int i, String str) {
        textView.setGravity(17);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = this.mSegmentPaddingHorizontal;
        ViewCompat.setPaddingRelative(textView, i2, 0, i2, 0);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setMinWidth(this.mSegmentMinWidth);
        if (i == this.mSelectedPosition) {
            textView.setSelected(true);
        }
        ViewCompat.setAccessibilityDelegate(textView, new AccessibilityDelegateCompat() { // from class: com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.setClassName(COUIAccessibilityUtil.BUTTON_CLASS_NAME);
                accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, i, 1, false, textView.isSelected()));
                if (textView.isSelected()) {
                    accessibilityNodeInfoCompat.setClickable(false);
                    accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                    return;
                }
                accessibilityNodeInfoCompat.setStateDescription(COUISegmentButtonLayout.this.getContext().getResources().getString(R$string.coui_accessibility_unselected));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public boolean performAccessibilityAction(@NonNull View view, int i3, @Nullable Bundle bundle) {
                if (i3 != AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                    return super.performAccessibilityAction(view, i3, bundle);
                }
                COUISegmentButtonLayout.this.selectSegmentAt(textView);
                return true;
            }
        });
        initStateEffectBackground(textView);
        this.mPressScaleHelper.add(new COUIPressFeedbackHelper(textView));
        this.mTextColorChangeHelper.add(new SegmentButtonTextColorChangeHelper(textView));
        textView.setText(str);
        refreshSegmentTextConfig(textView, i);
    }

    private boolean isInsideView(View view, float f) {
        float f2;
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        if (this.mIsDragging) {
            f2 = (float) this.mSwitchDistance;
        } else {
            f2 = 0.0f;
        }
        if (f < ((float) view.getLeft()) + f2 || f > ((float) view.getRight()) - f2) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$0(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mIndicatorCenterX = f;
        updateIndicatorRect();
        if (this.mOnSelectedSegmentChangeListener != null) {
            this.mOnSelectedSegmentChangeListener.onSelectedSegmentChange(this.mLastSelectedPosition, this.mSelectedPosition, getPositionChangeProgress());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$1(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mIndicatorWidth = f;
        updateIndicatorRect();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$2(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.mIndicatorCenterX = f;
        updateIndicatorRect();
    }

    private void loadAttr(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISegmentButtonLayout, i, i2);
        int i3 = R$styleable.COUISegmentButtonLayout_UnSelectedTextColor;
        int i4 = R$attr.couiColorLabelPrimary;
        this.mUnselectedTextColor = obtainStyledAttributes.getColor(i3, COUIContextUtil.getAttrColor(context, i4));
        this.mSelectedTextColor = obtainStyledAttributes.getColor(R$styleable.COUISegmentButtonLayout_selectedTextColor, COUIContextUtil.getAttrColor(context, i4));
        this.mCustomTextSizePx = (float) obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISegmentButtonLayout_segmentButtonTextSize, 0);
        this.mEnableTextScale = obtainStyledAttributes.getBoolean(R$styleable.COUISegmentButtonLayout_enableTextScale, true);
        this.mIsResponsiveWidthEnabled = obtainStyledAttributes.getBoolean(R$styleable.COUISegmentButtonLayout_enableResponsiveWidth, true);
        obtainStyledAttributes.recycle();
        this.mIndicatorColor = COUIContextUtil.getColor(context, R$color.coui_color_segment_button_indicator);
        this.mBackgroundColor = COUIContextUtil.getAttrColor(context, com.support.segmentbutton.R$attr.couiColorSegmentButtonBackground, COUIContextUtil.getColor(context, R$color.coui_color_segment_button_background));
        this.mShadowColor = COUIContextUtil.getColor(context, R$color.coui_segment_button_shadow_color);
    }

    private void performHapticFeedback() {
        if (this.mIsNeedVibration) {
            performHapticFeedback(302);
        }
    }

    private void refreshSegmentTextConfig(TextView textView, int i) {
        if (textView != null && i >= 0 && i <= this.mButtons.size()) {
            if (i == this.mSelectedPosition) {
                TextViewCompat.setTextAppearance(textView, R$style.couiTextButtonM);
                if (this.mCustomTextSizePx > 0.0f) {
                    textView.getPaint().setTextSize(this.mCustomTextSizePx);
                }
                if (this.mEnableTextScale) {
                    COUIChangeTextUtil.adaptFontSize(textView, 4);
                }
                textView.setTextColor(this.mSelectedTextColor);
                return;
            }
            TextViewCompat.setTextAppearance(textView, R$style.couiTextBodyM);
            if (this.mCustomTextSizePx > 0.0f) {
                textView.getPaint().setTextSize(this.mCustomTextSizePx);
            }
            if (this.mEnableTextScale) {
                COUIChangeTextUtil.adaptFontSize(textView, 4);
            }
            textView.setTextColor(this.mUnselectedTextColor);
        }
    }

    private void refreshTextPaint() {
        if (this.mCustomTextSizePx > 0.0f) {
            this.mTextView.getPaint().setTextSize(this.mCustomTextSizePx);
        }
        if (this.mEnableTextScale) {
            COUIChangeTextUtil.adaptFontSize(this.mTextView, 4);
        }
        this.mTextPaint = this.mTextView.getPaint();
    }

    private void resetAnimation(COUISpringAnimation cOUISpringAnimation) {
        if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
            cOUISpringAnimation.skipToEnd();
        }
    }

    private void resetIndicatorRect() {
        if (!this.mButtons.isEmpty()) {
            COUISpringAnimation cOUISpringAnimation = this.mSpringAnimationPos;
            if (cOUISpringAnimation != null && cOUISpringAnimation.isRunning()) {
                this.mSpringAnimationPos.cancel();
            }
            COUISpringAnimation cOUISpringAnimation2 = this.mSpringAnimationRubber;
            if (cOUISpringAnimation2 != null && cOUISpringAnimation2.isRunning()) {
                this.mSpringAnimationRubber.cancel();
            }
            COUISpringAnimation cOUISpringAnimation3 = this.mSpringAnimationWidth;
            if (cOUISpringAnimation3 != null && cOUISpringAnimation3.isRunning()) {
                this.mSpringAnimationWidth.cancel();
            }
            this.mIndicatorRectF.right = (float) this.mButtons.get(this.mSelectedPosition).getRight();
            this.mIndicatorRectF.left = (float) this.mButtons.get(this.mSelectedPosition).getLeft();
            this.mIndicatorRectF.top = (float) getPaddingTop();
            this.mIndicatorRectF.bottom = (float) (getHeight() - getPaddingBottom());
            this.mIndicatorHeight = this.mIndicatorRectF.height();
            this.mIndicatorCenterY = this.mIndicatorRectF.centerY();
            this.mIndicatorCenterX = this.mIndicatorRectF.centerX();
            this.mIndicatorWidth = this.mIndicatorRectF.width();
        }
    }

    private void resetRubberBandEffect(int i) {
        TextView segmentAt = getSegmentAt(i);
        if (segmentAt == null) {
            COUILog.w(TAG, i + " out of range of segment button layout");
            return;
        }
        int left = segmentAt.getLeft();
        this.mSpringAnimationRubber.setStartValue(this.mIndicatorCenterX);
        this.mSpringAnimationRubber.animateToFinalPosition(((float) (segmentAt.getRight() + left)) / 2.0f);
    }

    private void resetTouchEffect() {
        ensureSpringAnimation();
        int i = this.mLastTouchPosition;
        if (i < 0) {
            i = this.mSelectedPosition;
        }
        executeScaleAnimatorAt(false, i);
        if (this.mIsDragging) {
            this.mIndicatorScaleHelper.executeFeedbackAnimator(false);
            resetRubberBandEffect(this.mSelectedPosition);
        }
    }

    private void setSelectedAt(int i, boolean z) {
        int i2;
        if (i >= 0 && i < this.mButtons.size()) {
            this.mButtons.get(i).setSelected(z);
            if (z) {
                TextViewCompat.setTextAppearance(this.mButtons.get(i), R$style.couiTextButtonM);
            } else {
                TextViewCompat.setTextAppearance(this.mButtons.get(i), R$style.couiTextBodyM);
            }
            if (this.mCustomTextSizePx > 0.0f) {
                this.mButtons.get(i).getPaint().setTextSize(this.mCustomTextSizePx);
            }
            if (this.mEnableTextScale) {
                COUIChangeTextUtil.adaptFontSize(this.mButtons.get(i), 4);
            }
            TextView textView = this.mButtons.get(i);
            if (z) {
                i2 = this.mSelectedTextColor;
            } else {
                i2 = this.mUnselectedTextColor;
            }
            textView.setTextColor(i2);
        }
    }

    /* access modifiers changed from: private */
    public void updateIndicatorRect() {
        RectF rectF = this.mIndicatorRectF;
        float f = this.mIndicatorCenterX;
        float f2 = this.mIndicatorScale;
        float f3 = this.mIndicatorWidth;
        rectF.left = f - ((f2 * f3) / 2.0f);
        rectF.right = ((f2 * f3) / 2.0f) + f;
        float f4 = this.mIndicatorCenterY;
        float f5 = this.mIndicatorHeight;
        rectF.top = f4 - ((f2 * f5) / 2.0f);
        rectF.bottom = ((f5 * f2) / 2.0f) + f4;
        this.mOverDistance = (int) (((1.0f - f2) * f3) / 2.0f);
        int i = this.mSelectedPosition;
        if (i == 0 || i == this.mButtons.size() - 1) {
            this.mOverDistance = getPaddingStart() + this.mOverDistance;
        } else {
            this.mOverDistance += this.mSwitchDistance;
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof TextView)) {
            COUILog.e(TAG, "Child views must be of type TextView.");
            return;
        }
        TextView textView = (TextView) view;
        initializeSegmentButton(textView, this.mButtons.size(), textView.getText().toString());
        this.mButtons.add(textView);
        super.addView(textView, -1, new ViewGroup.LayoutParams(-2, -1));
        this.mIsSizeChanged = true;
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int segmentIndex;
        if (!isEnabled()) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 23 || keyCode == 66) && keyEvent.getAction() == 1 && (getFocusedChild() instanceof TextView) && (segmentIndex = getSegmentIndex((TextView) getFocusedChild())) != this.mSelectedPosition) {
            selectSegmentAt(segmentIndex);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View, android.view.ViewGroup
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        if (!isEnabled()) {
            return false;
        }
        this.mLastTouchPosition = this.mTouchPosition;
        this.mTouchPosition = getSelectedIndexFromX(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ensureSpringAnimation();
            executeScaleAnimatorAt(true, this.mTouchPosition);
            if (!this.mIsDragging) {
                if (this.mSelectedPosition == this.mTouchPosition) {
                    z = true;
                }
                this.mIsDragging = z;
                if (z) {
                    this.mLastX = motionEvent.getX();
                    this.mIndicatorCenterLastX = this.mIndicatorCenterX;
                    this.mIndicatorScaleHelper.executeFeedbackAnimator(true);
                }
            }
        } else if (actionMasked == 1) {
            resetTouchEffect();
            this.mIsDragging = false;
            int i = this.mTouchPosition;
            if (i != this.mSelectedPosition && i >= 0) {
                selectSegmentAt(i);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                handleActionCancel();
            }
        } else if (this.mIsDragging) {
            if (Math.abs(motionEvent.getX() - this.mLastX) > ((float) this.mTouchSlop)) {
                attemptClaimDrag();
            }
            int i2 = this.mTouchPosition;
            if (i2 != this.mSelectedPosition && i2 >= 0) {
                selectSegmentAt(i2);
                performHapticFeedback();
                executeScaleAnimatorAt(false, this.mLastSelectedPosition);
                executeScaleAnimatorAt(true, this.mSelectedPosition);
            } else if (!this.mSpringAnimationPos.isRunning()) {
                handleRubberBandEffect(motionEvent.getX());
            }
        } else {
            int i3 = this.mTouchPosition;
            int i4 = this.mLastTouchPosition;
            if (i3 != i4) {
                if (i4 < 0) {
                    i4 = this.mLastSelectedPosition;
                }
                executeScaleAnimatorAt(false, i4);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public TextView getSegmentAt(int i) {
        if (i < 0 || i >= getSegmentCount()) {
            return null;
        }
        return this.mButtons.get(i);
    }

    public int getSegmentCount() {
        return this.mButtons.size();
    }

    public int getSegmentIndex(View view) {
        return this.mButtons.indexOf(view);
    }

    public int getSelectedSegmentPosition() {
        return this.mSelectedPosition;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        Paint[] paintArr;
        Paint[] paintArr2;
        int save = canvas.save();
        canvas.translate((float) getScrollX(), (float) getScrollY());
        SegmentButtonDrawDelegate segmentButtonDrawDelegate = this.mDrawDelegate;
        if (segmentButtonDrawDelegate != null) {
            paintArr2 = segmentButtonDrawDelegate.getCustomBackgroundPaint();
            paintArr = this.mDrawDelegate.getCustomIndicatorPaint();
        } else {
            paintArr2 = null;
            paintArr = null;
        }
        if (paintArr2 == null || paintArr2.length == 0) {
            this.mContainerPaint.setColor(this.mBackgroundColor);
            drawButtonBackground(canvas, this.mContainerPaint);
        } else {
            for (Paint paint : paintArr2) {
                if (paint != null) {
                    drawButtonBackground(canvas, paint);
                }
            }
        }
        if (paintArr == null || paintArr.length == 0) {
            this.mIndicatorPaint.setShadowLayer((float) this.mShadowRadius, 0.0f, (float) this.mIndicatorShadowOffset, this.mShadowColor);
            this.mIndicatorPaint.setColor(0);
            drawIndicator(canvas, Boolean.TRUE, this.mIndicatorPaint);
            this.mIndicatorPaint.setColor(this.mIndicatorColor);
            this.mIndicatorPaint.clearShadowLayer();
            drawIndicator(canvas, Boolean.FALSE, this.mIndicatorPaint);
        } else {
            for (Paint paint2 : paintArr) {
                if (paint2 != null) {
                    drawIndicator(canvas, Boolean.FALSE, paint2);
                }
            }
        }
        canvas.restoreToCount(save);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getSegmentCount(), false, 0));
    }

    @Override // android.widget.LinearLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mTmpRect.right = getWidth();
        this.mTmpRect.bottom = getHeight();
        this.mTmpRectF.set(this.mTmpRect);
        if (this.mIsSizeChanged) {
            resetIndicatorRect();
            this.mIsSizeChanged = false;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        this.mChildWidths.clear();
        int i3 = 0;
        if (size > 0) {
            int i4 = 0;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                View childAt = getChildAt(i5);
                if (childAt instanceof TextView) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    int segmentTextWidth = getSegmentTextWidth((TextView) childAt);
                    layoutParams.width = segmentTextWidth;
                    this.mChildWidths.add(Integer.valueOf(segmentTextWidth));
                    i4 += layoutParams.width;
                }
            }
            int paddingEnd = getPaddingEnd() + getPaddingStart() + i4;
            if (mode == 1073741824) {
                if (this.mIsResponsiveWidthEnabled) {
                    size = Math.min(getResponsiveWidth(), size);
                }
                calculateChildrenWidths((float) ((size - getPaddingStart()) - getPaddingEnd()));
                while (i3 < getChildCount()) {
                    getChildAt(i3).getLayoutParams().width = this.mChildWidths.get(i3).intValue();
                    i3++;
                }
            } else if (paddingEnd > size) {
                calculateChildrenWidths((float) ((size - getPaddingStart()) - getPaddingEnd()));
                while (i3 < getChildCount()) {
                    getChildAt(i3).getLayoutParams().width = this.mChildWidths.get(i3).intValue();
                    i3++;
                }
            } else {
                size = paddingEnd;
            }
        } else {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                getChildAt(i6).getLayoutParams().width = 0;
            }
        }
        super.onMeasure(i, i2);
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
    }

    @Override // com.coui.appcompat.segmentbutton.ISegmentButtonLayout
    public void onPageScrolled(int i, float f, int i2) {
        if (i >= 0 && i < this.mButtons.size() && f == 0.0f && i != this.mSelectedPosition) {
            selectSegmentAt(i);
        }
    }

    @Override // com.coui.appcompat.segmentbutton.ISegmentButtonLayout
    public void onPageSelected(int i) {
        if (i >= 0 && i < this.mButtons.size() && i != this.mSelectedPosition) {
            selectSegmentAt(i);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mIsSizeChanged = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (!(view instanceof TextView)) {
            COUILog.e(TAG, "Child views must be of type TextView.");
            return;
        }
        this.mSelectedPosition = 0;
        this.mLastSelectedPosition = -1;
        int segmentIndex = getSegmentIndex((TextView) view);
        if (segmentIndex == -1) {
            COUILog.e(TAG, "Child view is not a direct child of this ViewGroup: " + view + "\nParent: " + this + "\nMake sure the view was properly added with addView()");
            return;
        }
        this.mButtons.remove(segmentIndex);
        this.mPressScaleHelper.remove(segmentIndex);
        this.mTextColorChangeHelper.remove(segmentIndex);
        resetAnimation(this.mSpringAnimationPos);
        resetAnimation(this.mSpringAnimationWidth);
        resetAnimation(this.mSpringAnimationRubber);
        this.mSpringAnimationPos = null;
        this.mSpringAnimationWidth = null;
        this.mSpringAnimationRubber = null;
        this.mIndicatorScaleHelper = null;
    }

    public void refresh() {
        int i;
        int i2;
        String resourceTypeName = getContext().getResources().getResourceTypeName(this.mStyleAttr);
        if (TextUtils.equals(resourceTypeName, "attr")) {
            i2 = this.mStyleAttr;
            i = 0;
        } else if (TextUtils.equals(resourceTypeName, TtmlNode.TAG_STYLE)) {
            i = this.mStyleAttr;
            i2 = 0;
        } else {
            i2 = 0;
            i = 0;
        }
        loadAttr(getContext(), null, i2, i);
        for (int i3 = 0; i3 < this.mButtons.size(); i3++) {
            refreshSegmentTextConfig(this.mButtons.get(i3), i3);
        }
    }

    public void selectSegmentAt(int i) {
        int i2;
        if (i >= 0 && i < this.mButtons.size() && i != (i2 = this.mSelectedPosition)) {
            this.mLastSelectedPosition = i2;
            this.mSelectedPosition = i;
            setSelectedAt(i, true);
            setSelectedAt(this.mLastSelectedPosition, false);
            if (this.mSelectedTextColor != this.mUnselectedTextColor) {
                executeTextColorChangeAnimatorAt(true, this.mSelectedPosition);
                executeTextColorChangeAnimatorAt(false, this.mLastSelectedPosition);
            }
            animateIndicatorToPosition(this.mSelectedPosition);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (isEnabled() != z && !z) {
            handleActionCancel();
        }
        super.setEnabled(z);
    }

    public void setIndicatorResponse(float f) {
        this.mResponse = f;
        this.mSpringAnimationRubber = null;
        this.mSpringAnimationPos = null;
        this.mIndicatorScaleHelper = null;
        this.mSpringAnimationWidth = null;
    }

    public void setOnSelectedSegmentChangeListener(OnSelectedSegmentChangeListener onSelectedSegmentChangeListener) {
        this.mOnSelectedSegmentChangeListener = onSelectedSegmentChangeListener;
    }

    public void setResponsiveWidthEnabled(boolean z) {
        this.mIsResponsiveWidthEnabled = z;
        requestLayout();
    }

    public void setSegmentButtonDrawDelegate(SegmentButtonDrawDelegate segmentButtonDrawDelegate) {
        this.mDrawDelegate = segmentButtonDrawDelegate;
    }

    public void setSegmentButtons(String[] strArr) {
        if (!Arrays.equals(this.mSegmentStrings, strArr)) {
            this.mSegmentStrings = strArr;
            removeAllViews();
            for (int i = 0; i < this.mSegmentStrings.length; i++) {
                TextView textView = new TextView(getContext());
                textView.setText(strArr[i]);
                addView(textView, new ViewGroup.LayoutParams(-2, -1));
            }
        }
    }

    public void setSegmentSelectedTextColor(int i) {
        if (this.mButtons.isEmpty()) {
            COUILog.e(TAG, "Cannot set text color: COUISegmentButtonLayout has no children.");
            return;
        }
        this.mSelectedTextColor = i;
        this.mButtons.get(this.mSelectedPosition).setTextColor(this.mSelectedTextColor);
    }

    public void setSegmentTextAt(String str, int i) {
        TextView segmentAt = getSegmentAt(i);
        if (segmentAt == null) {
            COUILog.w(TAG, "Segment at index " + i + "does not exist");
            return;
        }
        segmentAt.setText(str);
        this.mIsSizeChanged = true;
        requestLayout();
    }

    public void setSegmentTextSize(float f) {
        setSegmentTextSize(2, f);
    }

    public void setSegmentUnselectedTextColor(int i) {
        this.mUnselectedTextColor = i;
        for (int i2 = 0; i2 < this.mButtons.size(); i2++) {
            if (i2 != this.mSelectedPosition) {
                this.mButtons.get(i2).setTextColor(this.mUnselectedTextColor);
            }
        }
    }

    public void setTextScaleEnabled(boolean z) {
        this.mEnableTextScale = z;
        requestLayout();
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.segmentbutton.R$attr.couiSegmentButtonStyle);
    }

    public void setSegmentTextSize(int i, float f) {
        if (f != this.mTextPaint.getTextSize()) {
            this.mCustomTextSizePx = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            for (int i2 = 0; i2 < this.mButtons.size(); i2++) {
                this.mButtons.get(i2).setTextSize(i, f);
                if (this.mEnableTextScale) {
                    COUIChangeTextUtil.adaptFontSize(this.mButtons.get(i2), 4);
                }
            }
            refreshTextPaint();
            this.mIsSizeChanged = true;
        }
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, com.support.segmentbutton.R$style.SegmentButton);
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mContainerPaint = new Paint(1);
        this.mIndicatorPaint = new Paint(1);
        this.mTmpRect = new Rect();
        this.mTmpRectF = new RectF();
        this.mIndicatorRectF = new RectF();
        this.mBackgroundPath = new Path();
        this.mResponsiveUIModel = new ResponsiveUIModel(getContext(), 0, 0);
        this.mPressScaleHelper = new ArrayList<>();
        this.mTextColorChangeHelper = new ArrayList<>();
        this.mButtons = new ArrayList<>();
        this.mChildWidths = new ArrayList<>();
        this.mTextView = new TextView(getContext());
        this.mTextPaint = null;
        this.mOnSelectedSegmentChangeListener = null;
        this.mDrawDelegate = null;
        this.mSmoothRoundCornerHelper = null;
        this.mIndicatorScale = 1.0f;
        this.mResponse = 0.3f;
        this.mIsDragging = false;
        this.mEnableRubberEffect = false;
        this.mIsNeedVibration = true;
        this.mIsSizeChanged = false;
        this.mIsResponsiveWidthEnabled = true;
        this.mTouchPosition = -1;
        this.mLastTouchPosition = -1;
        this.mSelectedPosition = 0;
        this.mLastSelectedPosition = -1;
        this.mAttrs = null;
        this.mStyleAttr = 0;
        this.mStyleRes = 0;
        this.mTouchSlop = 0;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        this.mAttrs = attributeSet;
        if (attributeSet != null) {
            this.mStyleAttr = attributeSet.getStyleAttribute();
        }
        if (this.mStyleAttr == 0) {
            this.mStyleAttr = i;
        }
        this.mStyleRes = i2;
        loadAttr(context, attributeSet, i, i2);
        this.mSegmentMinWidth = getResources().getDimensionPixelOffset(R$dimen.coui_segment_min_width);
        this.mOverStiffness = 0.12f;
        this.mOverDistance = getResources().getDimensionPixelOffset(R$dimen.coui_segment_over_distance);
        this.mSwitchDistance = getResources().getDimensionPixelOffset(R$dimen.coui_segment_switch_distance);
        this.mSegmentPaddingHorizontal = getResources().getDimensionPixelOffset(R$dimen.coui_segment_btn_padding_horizontal);
        this.mIndicatorShadowOffset = getResources().getDimensionPixelOffset(R$dimen.coui_segment_shadow_offset);
        this.mShadowRadius = getResources().getDimensionPixelOffset(R$dimen.coui_segment_shadow_radius);
        initPaint();
        setWillNotDraw(false);
        setGravity(16);
        setOrientation(0);
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.mSmoothRoundCornerHelper = new SmoothRoundCornerHelper();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public void selectSegmentAt(View view) {
        selectSegmentAt(getSegmentIndex(view));
    }

    @Override // com.coui.appcompat.segmentbutton.ISegmentButtonLayout
    public void onPageScrollStateChanged(int i) {
    }
}
