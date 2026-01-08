package com.coui.appcompat.indicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zd8;
import com.oplus.aiunit.vision.zl2;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.support.indicator.R$attr;
import com.support.indicator.R$plurals;
import com.support.indicator.R$string;
import com.support.indicator.R$styleable;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes5.dex */
public class COUIPageIndicator extends View implements COUIIPagerIndicator {
    private static final ArgbEvaluator COLOR_EVALUATOR;
    private static final float COMPACT_MOVE_FACTOR_THRESHOLD = 0.095f;
    private static final boolean DEBUG;
    private static final float DEFAULT_COLOR_FACTOR_THRESHOLD = 0.05f;
    private static final float DEFAULT_GONE_DOT_SIZE = 0.0f;
    private static final float DEFAULT_HALF_OF_PROGRESS = 0.5f;
    private static final PathInterpolator DEFAULT_INTERPOLATOR;
    private static final int DEFAULT_MAXIMUM_LARGE_DOT_NUMBER = 4;
    private static final int DEFAULT_MAXIMUM_MEDIUM_DOT_NUMBER = 2;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE = 0.005f;
    private static final float DEFAULT_MOVE_FACTOR_THRESHOLD = 0.005f;
    private static final float HALF_OF_PI_IN_DEGREE = 90.0f;
    private static final float INDICATOR_DOT_GONE_LEVEL_SIZE = 9.0f;
    private static final float INDICATOR_DOT_LARGE_LEVEL_SIZE = 3.0f;
    private static final float INDICATOR_DOT_LARGE_LEVEL_SIZE_WHILE_ALL_DOTS_VISIBLE = 5.0f;
    private static final int INDICATOR_DOT_LEVEL = 4;
    private static final float INDICATOR_DOT_MEDIUM_LEVEL_SIZE = 5.0f;
    private static final float INDICATOR_DOT_SMALL_LEVEL_SIZE = 7.0f;
    private static final int INVALID_INDEX = -1;
    private static final int MAX_VISIBLE_DOT_NUMBER = 6;
    private static final float ONE_AND_A_HALF_OF_PI_IN_DEGREE = 270.0f;
    private static final float PI_IN_DEGREE = 180.0f;
    private static final String TAG = "COUIPageIndicator";
    private Paint mCompatTracePaint;
    private int mDotColor;
    private Paint mDotPaint;
    private float mDotsInterval;
    private long mDownTime;
    private int mIndicatorDescriptionID;
    private boolean mIsClickable;
    private float mMediumDotSize;
    private PageIndicatorModel mModel;
    private float mMoveFactorThreshold;
    private float mNormalDotSize;
    private OnIndicatorDotClickListener mOnDotClickListener;
    private float mSmallDotSize;
    private String mStartContentDescription;
    private final int mStyle;
    private final float[] mTouchPoint;
    private int mTraceColor;
    private Paint mTracePaint;

    /* loaded from: classes5.dex */
    public interface OnIndicatorDotClickListener {
        void onClick(int i);
    }

    /* loaded from: classes5.dex */
    public static class PageIndicatorDotModel {
        protected int mFillColor;
        protected int mId;
        protected float mRadius = 0.0f;
        protected float mCenterX = 0.0f;
        protected float mCenterY = 0.0f;
        protected float mOffsetX = 0.0f;
        protected RectF mBounds = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

        public PageIndicatorDotModel(int i) {
            this.mId = i;
        }

        private void updateBounds() {
            RectF rectF = this.mBounds;
            float f = this.mOffsetX;
            float f2 = this.mCenterX;
            float f3 = this.mRadius;
            float f4 = this.mCenterY;
            rectF.set((f + f2) - f3, f4 - f3, f + f2 + f3, f4 + f3);
        }

        public void dump() {
            boolean z = COUIPageIndicator.DEBUG;
            COUILog.d(z, COUIPageIndicator.TAG, "id = " + this.mId + " dot = (" + this.mCenterX + ", " + this.mCenterY + ", " + this.mRadius + ") bounds = " + this.mBounds + " offsetX = " + this.mOffsetX);
        }

        public RectF getBounds() {
            return this.mBounds;
        }

        public float getCenterX() {
            return this.mCenterX;
        }

        public float getCenterY() {
            return this.mCenterY;
        }

        public int getFillColor() {
            return this.mFillColor;
        }

        public int getId() {
            return this.mId;
        }

        public float getRadius() {
            return this.mRadius;
        }

        public void onDraw(Canvas canvas, Paint paint) {
            paint.setColor(this.mFillColor);
            float f = this.mCenterX;
            float f2 = this.mRadius;
            float f3 = this.mCenterY;
            canvas.drawOval(f - f2, f3 - f2, f + f2, f3 + f2, paint);
        }

        public void setCenterX(float f) {
            this.mCenterX = f;
            updateBounds();
        }

        public void setCenterY(float f) {
            this.mCenterY = f;
            updateBounds();
        }

        public void setFillColor(int i) {
            this.mFillColor = i;
        }

        public void setId(int i) {
            this.mId = i;
        }

        public void setOffsetX(float f) {
            this.mOffsetX = f;
            updateBounds();
        }

        public void setRadius(float f) {
            this.mRadius = f;
            updateBounds();
        }
    }

    /* loaded from: classes5.dex */
    public class PageIndicatorModel {
        private int mAccessCurrentIndex;
        private int mCurrentIndex;
        private float mCurrentOffset;
        private float mInterval;
        private final float[] mScaleMaskIndex;
        private final float[] mScaleMaskSize;
        private final float[] mScaleSize;
        private SpringAnimation mSpringAnimation;
        private View mViewHost;
        private final LinkedList<PageIndicatorDotModel> mDots = new LinkedList<>();
        private final int mMaxVisibleCount = 6;
        private final Path mTraceRectPath = new Path();
        private final RectF mVisibleRect = new RectF();
        private final float[] mVisibleBounds = new float[2];
        private final Path mPath = new Path();
        private final Path mPathLeft = new Path();
        private final Path mPathRight = new Path();
        private final Path mPathUp = new Path();
        private final Path mPathDown = new Path();
        private final Matrix mMatrix = new Matrix();
        private final Matrix mInvertMatrix = new Matrix();
        private final FloatPropertyCompat<PageIndicatorModel> mCurrentPosition = new FloatPropertyCompat<PageIndicatorModel>("currentPosition") { // from class: com.coui.appcompat.indicator.COUIPageIndicator.PageIndicatorModel.1
            public float getValue(PageIndicatorModel pageIndicatorModel) {
                return pageIndicatorModel.getCurrentPosition();
            }

            public void setValue(PageIndicatorModel pageIndicatorModel, float f) {
                int floor = (int) Math.floor((double) f);
                pageIndicatorModel.setCurrentPositionInternal(floor, f - ((float) floor));
            }
        };
        private int mIndicatorCount = 0;
        private float mDrawHorizontalOffset = 0.0f;
        private float mVisibleOffset = 0.0f;
        private boolean mMovingToEnd = false;
        private float mMaskOffset = 0.0f;

        public PageIndicatorModel(View view) {
            this.mViewHost = view;
            this.mScaleMaskIndex = r3;
            this.mScaleMaskSize = r4;
            this.mScaleSize = r14;
            float[] fArr = {3.0f, 5.0f, COUIPageIndicator.INDICATOR_DOT_SMALL_LEVEL_SIZE, COUIPageIndicator.INDICATOR_DOT_GONE_LEVEL_SIZE};
            float f = 0.0f - ((5.0f - fArr[0]) / 2.0f);
            float f2 = f - ((COUIPageIndicator.INDICATOR_DOT_SMALL_LEVEL_SIZE - fArr[1]) / 2.0f);
            float[] fArr2 = {0.0f, f, f2, f2 - ((COUIPageIndicator.INDICATOR_DOT_GONE_LEVEL_SIZE - fArr[2]) / 2.0f)};
            float[] fArr3 = {COUIPageIndicator.this.mNormalDotSize / 2.0f, COUIPageIndicator.this.mMediumDotSize / 2.0f, COUIPageIndicator.this.mSmallDotSize / 2.0f, 0.0f};
            this.mInterval = COUIPageIndicator.this.mDotsInterval * 2.0f;
            initSpring();
        }

        private void configCanvas(Canvas canvas) {
            this.mMatrix.reset();
            if (COUIPageIndicator.this.isLayoutRtl()) {
                this.mMatrix.setTranslate(this.mVisibleBounds[0] - this.mDrawHorizontalOffset, 0.0f);
                Matrix matrix = this.mMatrix;
                float[] fArr = this.mVisibleBounds;
                float f = fArr[0];
                matrix.postRotate(180.0f, vp1.a(fArr[1], f, 2.0f, f), COUIPageIndicator.this.mNormalDotSize / 2.0f);
            } else {
                this.mMatrix.setTranslate((-this.mVisibleBounds[0]) + this.mDrawHorizontalOffset, 0.0f);
            }
            canvas.setMatrix(this.mMatrix);
            this.mMatrix.invert(this.mInvertMatrix);
            boolean z = COUIPageIndicator.DEBUG;
            StringBuilder sb = new StringBuilder("draw rect bounds = ");
            zd8.a(this.mVisibleBounds, sb, " horizontalOffset = ");
            sb.append(this.mDrawHorizontalOffset);
            COUILog.d(z, COUIPageIndicator.TAG, sb.toString());
        }

        private void drawDots(Canvas canvas) {
            int i;
            Iterator<PageIndicatorDotModel> it = this.mDots.iterator();
            while (it.hasNext()) {
                PageIndicatorDotModel next = it.next();
                int indexOf = this.mDots.indexOf(next);
                if (this.mCurrentOffset == 0.0f || !(indexOf == (i = this.mCurrentIndex) || indexOf - 1 == i)) {
                    float f = next.mCenterX;
                    float f2 = next.mRadius;
                    float[] fArr = this.mVisibleBounds;
                    if (f + f2 >= fArr[0] && f - f2 <= fArr[1]) {
                        boolean z = COUIPageIndicator.DEBUG;
                        StringBuilder a2 = be8.a("drawDots: dot index = ", indexOf, " dot radius = ");
                        a2.append(next.mRadius);
                        a2.append(" dot location = (");
                        a2.append(next.mCenterX);
                        a2.append(", ");
                        a2.append(next.mCenterY);
                        a2.append(") left = ");
                        a2.append(this.mVisibleBounds[0]);
                        a2.append(" right = ");
                        a2.append(this.mVisibleBounds[1]);
                        COUILog.d(z, COUIPageIndicator.TAG, a2.toString());
                        if (indexOf == this.mCurrentIndex) {
                            next.setFillColor(COUIPageIndicator.this.mTraceColor);
                        } else {
                            next.setFillColor(COUIPageIndicator.this.mDotColor);
                        }
                        next.onDraw(canvas, COUIPageIndicator.this.mDotPaint);
                    }
                }
            }
        }

        private void drawTrace(Canvas canvas) {
            float colorFactor = getColorFactor();
            if (colorFactor == 1.0f) {
                COUIPageIndicator.this.mTracePaint.setColor(COUIPageIndicator.this.mTraceColor);
                canvas.drawPath(this.mPath, COUIPageIndicator.this.mTracePaint);
                return;
            }
            if (this.mCurrentOffset <= 0.5f) {
                COUIPageIndicator.this.mTracePaint.setColor(COUIPageIndicator.this.mTraceColor);
                canvas.drawPath(this.mPathLeft, COUIPageIndicator.this.mTracePaint);
                COUIPageIndicator.this.mTracePaint.setColor(((Integer) COUIPageIndicator.COLOR_EVALUATOR.evaluate(colorFactor, Integer.valueOf(COUIPageIndicator.this.mDotColor), Integer.valueOf(COUIPageIndicator.this.mTraceColor))).intValue());
            } else {
                COUIPageIndicator.this.mTracePaint.setColor(((Integer) COUIPageIndicator.COLOR_EVALUATOR.evaluate(colorFactor, Integer.valueOf(COUIPageIndicator.this.mDotColor), Integer.valueOf(COUIPageIndicator.this.mTraceColor))).intValue());
                canvas.drawPath(this.mPathLeft, COUIPageIndicator.this.mTracePaint);
                COUIPageIndicator.this.mTracePaint.setColor(COUIPageIndicator.this.mTraceColor);
            }
            canvas.drawPath(this.mPathRight, COUIPageIndicator.this.mTracePaint);
        }

        private float getColorFactor() {
            float f = this.mCurrentOffset;
            if (f <= 0.05f) {
                return f / 0.05f;
            }
            if (f >= 0.95f) {
                return (1.0f - f) / 0.05f;
            }
            return 1.0f;
        }

        private float getMaskedSize(int i, float f) {
            if (i == 0) {
                return this.mScaleSize[i];
            }
            float f2 = this.mScaleMaskIndex[0];
            if (f < f2) {
                if (this.mMovingToEnd) {
                    float[] fArr = this.mScaleSize;
                    float f3 = fArr[i];
                    int i2 = i - 1;
                    float f4 = fArr[i2];
                    float interpolation = COUIPageIndicator.DEFAULT_INTERPOLATOR.getInterpolation(f - this.mScaleMaskIndex[i]);
                    float[] fArr2 = this.mScaleMaskIndex;
                    return Math.max(f3, f4 - ((1.0f - (interpolation / (fArr2[i2] - fArr2[i]))) * ((f4 - f3) * 2.0f)));
                }
                float[] fArr3 = this.mScaleSize;
                int i3 = i - 1;
                float f5 = fArr3[i3];
                float f6 = fArr3[i];
                float interpolation2 = COUIPageIndicator.DEFAULT_INTERPOLATOR.getInterpolation(f - this.mScaleMaskIndex[i]);
                float[] fArr4 = this.mScaleMaskIndex;
                return Math.min(f5, ((interpolation2 * ((f5 - f6) * 2.0f)) / (fArr4[i3] - fArr4[i])) + f6);
            } else if (f <= f2 + this.mScaleMaskSize[0]) {
                return 0.0f;
            } else {
                if (this.mMovingToEnd) {
                    float[] fArr5 = this.mScaleSize;
                    int i4 = i - 1;
                    float f7 = fArr5[i4];
                    float f8 = fArr5[i];
                    float interpolation3 = COUIPageIndicator.DEFAULT_INTERPOLATOR.getInterpolation((this.mScaleMaskIndex[i] + this.mScaleMaskSize[i]) - f) * (f7 - f8) * 2.0f;
                    float[] fArr6 = this.mScaleMaskIndex;
                    float f9 = fArr6[i];
                    float[] fArr7 = this.mScaleMaskSize;
                    return Math.min(f7, (interpolation3 / (((f9 + fArr7[i]) - fArr6[i4]) - fArr7[i4])) + f8);
                }
                float[] fArr8 = this.mScaleSize;
                float f10 = fArr8[i];
                int i5 = i - 1;
                float f11 = fArr8[i5];
                float interpolation4 = COUIPageIndicator.DEFAULT_INTERPOLATOR.getInterpolation((this.mScaleMaskIndex[i] + this.mScaleMaskSize[i]) - f);
                float[] fArr9 = this.mScaleMaskIndex;
                float f12 = fArr9[i];
                float[] fArr10 = this.mScaleMaskSize;
                return Math.max(f10, f11 - ((1.0f - (interpolation4 / (((f12 + fArr10[i]) - fArr9[i5]) - fArr10[i5]))) * ((f11 - f10) * 2.0f)));
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x004f  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private float getMoveFactor() {
            /*
                r7 = this;
                float r0 = r7.mCurrentOffset
                r1 = 1028443341(0x3d4ccccd, float:0.05)
                int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                r3 = 1073741824(0x40000000, float:2.0)
                r4 = 1055286886(0x3ee66666, float:0.45)
                r5 = 1056964608(0x3f000000, float:0.5)
                if (r2 <= 0) goto L_0x0022
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 > 0) goto L_0x0022
                android.view.animation.PathInterpolator r0 = com.coui.appcompat.indicator.COUIPageIndicator.access$1000()
                float r2 = r7.mCurrentOffset
                float r2 = r2 - r1
                float r2 = r2 / r4
                float r0 = r0.getInterpolation(r2)
            L_0x0020:
                float r0 = r0 / r3
                goto L_0x003e
            L_0x0022:
                int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r2 <= 0) goto L_0x003d
                r2 = 1064514355(0x3f733333, float:0.95)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 >= 0) goto L_0x003d
                android.view.animation.PathInterpolator r0 = com.coui.appcompat.indicator.COUIPageIndicator.access$1000()
                r2 = 1065353216(0x3f800000, float:1.0)
                float r6 = r7.mCurrentOffset
                float r2 = r2 - r6
                float r2 = r2 - r1
                float r2 = r2 / r4
                float r0 = r0.getInterpolation(r2)
                goto L_0x0020
            L_0x003d:
                r0 = 0
            L_0x003e:
                com.coui.appcompat.indicator.COUIPageIndicator r1 = com.coui.appcompat.indicator.COUIPageIndicator.this
                float r1 = com.coui.appcompat.indicator.COUIPageIndicator.access$1100(r1)
                int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r1 >= 0) goto L_0x004f
                com.coui.appcompat.indicator.COUIPageIndicator r7 = com.coui.appcompat.indicator.COUIPageIndicator.this
                float r0 = com.coui.appcompat.indicator.COUIPageIndicator.access$1100(r7)
                goto L_0x0063
            L_0x004f:
                com.coui.appcompat.indicator.COUIPageIndicator r1 = com.coui.appcompat.indicator.COUIPageIndicator.this
                float r1 = com.coui.appcompat.indicator.COUIPageIndicator.access$1100(r1)
                float r1 = r5 - r1
                int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r1 <= 0) goto L_0x0063
                com.coui.appcompat.indicator.COUIPageIndicator r7 = com.coui.appcompat.indicator.COUIPageIndicator.this
                float r7 = com.coui.appcompat.indicator.COUIPageIndicator.access$1100(r7)
                float r0 = r5 - r7
            L_0x0063:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.indicator.COUIPageIndicator.PageIndicatorModel.getMoveFactor():float");
        }

        private float getRadius(int i) {
            float f = ((float) i) - this.mMaskOffset;
            int i2 = 0;
            while (true) {
                float[] fArr = this.mScaleMaskIndex;
                if (i2 >= fArr.length) {
                    return 0.0f;
                }
                float f2 = fArr[i2];
                if (f < f2 || f > f2 + this.mScaleMaskSize[i2]) {
                    i2++;
                } else {
                    float maskedSize = getMaskedSize(i2, f);
                    boolean z = COUIPageIndicator.DEBUG;
                    StringBuilder a2 = be8.a("index, mMaskOffset = ", i, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                    a2.append(this.mMaskOffset);
                    a2.append(" level = ");
                    a2.append(i2);
                    a2.append(" dot position = ");
                    zl2.a(a2, f, " size = ", maskedSize, " moving to end = ");
                    a2.append(this.mMovingToEnd);
                    COUILog.d(z, COUIPageIndicator.TAG, a2.toString());
                    return maskedSize;
                }
            }
        }

        private void initSpring() {
            SpringForce springForce = new SpringForce();
            springForce.setDampingRatio(1.0f);
            springForce.setStiffness(1500.0f);
            SpringAnimation springAnimation = new SpringAnimation(this, this.mCurrentPosition);
            this.mSpringAnimation = springAnimation;
            springAnimation.setSpring(springForce);
            this.mSpringAnimation.setMinimumVisibleChange(0.005f);
        }

        private void mapPoints(float[] fArr) {
            this.mInvertMatrix.mapPoints(fArr);
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0080, code lost:
            if (r10 < (java.lang.Math.ceil((double) r7) + ((double) r2))) goto L_0x0082;
         */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a4  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00e1  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x0128  */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0138  */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0148  */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x0206 A[LOOP:0: B:58:0x0200->B:60:0x0206, LOOP_END] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void setCurrentPositionInternal(int r18, float r19) {
            /*
            // Method dump skipped, instructions count: 579
            */
            throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.indicator.COUIPageIndicator.PageIndicatorModel.setCurrentPositionInternal(int, float):void");
        }

        private void updatePath() {
            float f;
            float f2;
            if (this.mCurrentIndex < this.mDots.size() - 1) {
                boolean z = COUIPageIndicator.DEBUG;
                COUILog.d(z, COUIPageIndicator.TAG, "updatePath: mCurrentOffset = " + this.mCurrentOffset + " dots size = " + this.mDots.size());
                PageIndicatorDotModel pageIndicatorDotModel = this.mDots.get(this.mCurrentIndex);
                PageIndicatorDotModel pageIndicatorDotModel2 = this.mDots.get(this.mCurrentIndex + 1);
                float centerX = pageIndicatorDotModel.getCenterX();
                float centerY = pageIndicatorDotModel.getCenterY();
                float radius = pageIndicatorDotModel.getRadius();
                float centerX2 = pageIndicatorDotModel2.getCenterX();
                float centerY2 = pageIndicatorDotModel2.getCenterY();
                float radius2 = pageIndicatorDotModel2.getRadius();
                float colorFactor = getColorFactor();
                float moveFactor = getMoveFactor();
                float f3 = this.mCurrentOffset;
                if (f3 <= 0.5f) {
                    f = (this.mInterval + radius2 + radius) * moveFactor * 2.0f;
                } else {
                    f = 0.0f;
                }
                if (f3 > 0.5f) {
                    f2 = (this.mInterval + radius2 + radius) * moveFactor * 2.0f;
                } else {
                    f2 = 0.0f;
                }
                float f4 = centerX + f;
                float f5 = 0.5f - moveFactor;
                float a2 = hx2.a(radius, f5, 2.0f, f4);
                float f6 = radius * radius;
                float sqrt = (float) (((double) centerY) - Math.sqrt((double) (f6 - (((((radius * 2.0f) * f5) * 2.0f) * radius) * f5))));
                float f7 = centerX2 - f2;
                float f8 = f7 - ((radius2 * f5) * 2.0f);
                float sqrt2 = (float) (((double) centerY2) - Math.sqrt((double) ((radius2 * radius2) - (((((radius2 * 2.0f) * f5) * 2.0f) * radius2) * f5))));
                float f9 = (a2 + f8) / 2.0f;
                float f10 = ((f6 - (((a2 - centerX) - f) * ((f9 - centerX) - f))) / (sqrt - centerY)) + centerY;
                float asin = (float) ((Math.asin((double) (f5 * 2.0f)) * 180.0d) / 3.141592653589793d);
                boolean z2 = COUIPageIndicator.DEBUG;
                StringBuilder sb = new StringBuilder("updatePath: mCurrentOffset = ");
                sb.append(this.mCurrentOffset);
                sb.append(" dots size = ");
                sb.append(this.mDots.size());
                sb.append(" startDot = (");
                sb.append(centerX);
                sb.append(", ");
                zl2.a(sb, centerY, ", ", radius, ") endDot = (");
                zl2.a(sb, centerX2, ", ", centerY2, ", ");
                zl2.a(sb, radius2, ") colorFactor = ", colorFactor, " moveFactor = ");
                zl2.a(sb, moveFactor, " mDepartOffset = ", f, " mPortOffset = ");
                zl2.a(sb, f2, ") control1 = (", a2, ", ");
                zl2.a(sb, sqrt, ") control2 = (", f9, ", ");
                zl2.a(sb, f10, ") control3 = (", f8, ", ");
                sb.append(sqrt2);
                sb.append(") snapAngle = ");
                sb.append(asin);
                COUILog.d(z2, COUIPageIndicator.TAG, sb.toString());
                this.mPath.reset();
                float f11 = centerX - radius;
                float f12 = centerX2 + radius2;
                this.mPath.addRect(f11, 0.0f, f12, COUIPageIndicator.this.mNormalDotSize, Path.Direction.CW);
                this.mTraceRectPath.reset();
                this.mTraceRectPath.moveTo(f11, 0.0f);
                this.mTraceRectPath.lineTo(f12, 0.0f);
                this.mTraceRectPath.lineTo(f12, COUIPageIndicator.this.mNormalDotSize);
                this.mTraceRectPath.lineTo(f11, COUIPageIndicator.this.mNormalDotSize);
                this.mTraceRectPath.close();
                this.mPathUp.reset();
                this.mPathUp.moveTo(f11, centerY);
                float f13 = centerY - radius;
                float f14 = centerX + radius;
                float f15 = radius + centerY;
                this.mPathUp.arcTo(f11, f13, f14, f15, 180.0f, 90.0f, false);
                this.mPathUp.lineTo(f4, f13);
                float f16 = f11 + f;
                float f17 = f14 + f;
                this.mPathUp.arcTo(f16, f13, f17, f15, 270.0f, asin, false);
                this.mPathUp.quadTo(f9, f10, f8, sqrt2);
                float f18 = centerX2 - radius2;
                float f19 = f18 - f2;
                float f20 = centerY2 - radius2;
                float f21 = f12 - f2;
                float f22 = centerY2 + radius2;
                this.mPathUp.arcTo(f19, f20, f21, f22, 270.0f - asin, asin, false);
                this.mPathUp.lineTo(centerX2, f20);
                this.mPathUp.arcTo(f18, f20, f12, f22, 270.0f, 90.0f, false);
                this.mPathUp.lineTo(f12, 0.0f);
                this.mPathUp.lineTo(f11, 0.0f);
                this.mPathUp.close();
                this.mPathDown.reset();
                this.mPathDown.moveTo(f12, centerY2);
                this.mPathDown.arcTo(f18, f20, f12, f22, 0.0f, 90.0f, false);
                this.mPathDown.lineTo(f7, f22);
                this.mPathDown.arcTo(f19, f20, f21, f22, 90.0f, asin, false);
                this.mPathDown.quadTo(f9, (centerY2 * 2.0f) - f10, a2, (2.0f * centerY) - sqrt);
                this.mPathDown.arcTo(f16, f13, f17, f15, 90.0f - asin, asin, false);
                this.mPathDown.lineTo(centerX, f15);
                this.mPathDown.arcTo(f11, f13, f14, f15, 90.0f, 90.0f, false);
                this.mPathDown.lineTo(f11, COUIPageIndicator.this.mNormalDotSize);
                this.mPathDown.lineTo(f12, COUIPageIndicator.this.mNormalDotSize);
                this.mPathDown.close();
                this.mPath.op(this.mPathUp, Path.Op.DIFFERENCE);
                this.mPath.op(this.mPathDown, Path.Op.DIFFERENCE);
                this.mPathLeft.reset();
                this.mPathRight.reset();
                this.mPathLeft.addRect(f11, 0.0f, f9 + 0.5f, COUIPageIndicator.this.mNormalDotSize, Path.Direction.CW);
                this.mPathRight.addRect(f9, 0.0f, f12, COUIPageIndicator.this.mNormalDotSize, Path.Direction.CW);
                this.mPathLeft.op(this.mPath, Path.Op.INTERSECT);
                this.mPathRight.op(this.mPath, Path.Op.INTERSECT);
            }
        }

        private void verifyMask(boolean z) {
            if (z) {
                if (this.mIndicatorCount >= 6) {
                    this.mMaskOffset = Math.max(0.0f, this.mMaskOffset - 1.0f);
                } else {
                    this.mMaskOffset = 0.0f;
                }
            }
            if (this.mIndicatorCount < 6) {
                this.mScaleMaskSize[0] = 5.0f;
            } else {
                this.mScaleMaskSize[0] = 3.0f;
            }
        }

        public void addDot(int i) {
            PageIndicatorDotModel pageIndicatorDotModel = new PageIndicatorDotModel(i);
            pageIndicatorDotModel.setFillColor(COUIPageIndicator.this.mDotColor);
            pageIndicatorDotModel.setCenterX(COUIPageIndicator.this.mNormalDotSize / 2.0f);
            pageIndicatorDotModel.setCenterY(COUIPageIndicator.this.mNormalDotSize / 2.0f);
            this.mDots.add(pageIndicatorDotModel);
            this.mIndicatorCount = this.mDots.size();
            verifyMask(false);
            setCurrentPositionInternal(this.mCurrentIndex, this.mCurrentOffset);
            this.mViewHost.requestLayout();
            boolean z = COUIPageIndicator.DEBUG;
            COUILog.d(z, COUIPageIndicator.TAG, "addDot: current index = " + this.mCurrentIndex + " mCurrentOffset = " + this.mCurrentOffset);
            pageIndicatorDotModel.dump();
        }

        public void dump() {
            boolean z = COUIPageIndicator.DEBUG;
            COUILog.d(z, COUIPageIndicator.TAG, "current index = " + this.mCurrentIndex + " offset = " + this.mCurrentOffset + " dots count = " + this.mIndicatorCount + " maskOffset = " + this.mMaskOffset + " visible rect = " + this.mVisibleRect);
            Iterator<PageIndicatorDotModel> it = this.mDots.iterator();
            while (it.hasNext()) {
                it.next().dump();
            }
        }

        public int getClickedDotIndex(float f, float f2) {
            float f3;
            float[] fArr = {f, f2};
            mapPoints(fArr);
            Iterator<PageIndicatorDotModel> it = this.mDots.iterator();
            float f4 = -1.0f;
            int i = -1;
            while (it.hasNext()) {
                PageIndicatorDotModel next = it.next();
                if (next.getBounds().contains(fArr[0], fArr[1])) {
                    return this.mDots.indexOf(next);
                }
                if (COUIPageIndicator.this.isLayoutRtl()) {
                    f3 = Math.abs(fArr[0] - (next.getBounds().centerX() - (next.getBounds().width() / 2.0f)));
                } else {
                    f3 = Math.abs(fArr[0] - next.getBounds().centerX());
                }
                if (i == -1 || f3 < f4) {
                    i = this.mDots.indexOf(next);
                    f4 = f3;
                }
            }
            return i;
        }

        public float getCurrentPosition() {
            return ((float) this.mCurrentIndex) + this.mCurrentOffset;
        }

        public PageIndicatorDotModel getDot(int i) {
            if (i < 0 || i >= this.mDots.size()) {
                return null;
            }
            return this.mDots.get(i);
        }

        public int getDotsCount() {
            return this.mIndicatorCount;
        }

        public RectF getVisibleRect() {
            this.mVisibleRect.set(0.0f, 0.0f, (COUIPageIndicator.this.mNormalDotSize + this.mInterval) * ((float) Math.min(6, this.mIndicatorCount)), COUIPageIndicator.this.mNormalDotSize);
            return this.mVisibleRect;
        }

        public void onDraw(Canvas canvas) {
            canvas.save();
            configCanvas(canvas);
            drawDots(canvas);
            if (this.mCurrentOffset != 0.0f) {
                drawTrace(canvas);
            }
            canvas.restore();
        }

        public void removeDot() {
            if (this.mDots.size() == 0) {
                COUILog.e(COUIPageIndicator.TAG, "The mDots has no data");
                return;
            }
            this.mDots.removeLast();
            int size = this.mDots.size();
            this.mIndicatorCount = size;
            if (((float) this.mCurrentIndex) + this.mCurrentOffset > ((float) (size - 1))) {
                this.mCurrentIndex = size - 1;
                this.mCurrentOffset = 0.0f;
            }
            verifyMask(true);
            setCurrentPositionInternal(this.mCurrentIndex, this.mCurrentOffset);
            this.mViewHost.requestLayout();
            boolean z = COUIPageIndicator.DEBUG;
            COUILog.d(z, COUIPageIndicator.TAG, "removeDot: current index = " + this.mCurrentIndex + " currentOffset = " + this.mCurrentOffset + " count = " + this.mIndicatorCount);
        }

        public void setCurrentPosition(int i, float f, boolean z) {
            boolean z2 = COUIPageIndicator.DEBUG;
            COUILog.d(z2, COUIPageIndicator.TAG, "setCurrentPosition: position: " + i + " offset: " + f + " animate: " + z);
            if (z) {
                this.mSpringAnimation.setStartValue(getCurrentPosition());
                this.mSpringAnimation.animateToFinalPosition(((float) i) + f);
                return;
            }
            setCurrentPositionInternal(i, f);
        }
    }

    static {
        boolean z;
        if (COUILog.LOG_DEBUG || COUILog.isLoggable(TAG, 3)) {
            z = true;
        } else {
            z = false;
        }
        DEBUG = z;
        DEFAULT_INTERPOLATOR = new COUIEaseInterpolator();
        COLOR_EVALUATOR = new ArgbEvaluator();
    }

    public COUIPageIndicator(Context context) {
        this(context, null);
    }

    private void buildModel() {
        this.mModel = new PageIndicatorModel(this);
    }

    private void initPaints() {
        Paint paint = new Paint(1);
        this.mDotPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mTracePaint = paint2;
        paint2.setColor(this.mTraceColor);
    }

    public void addDot() {
        PageIndicatorModel pageIndicatorModel = this.mModel;
        pageIndicatorModel.addDot(pageIndicatorModel.getDotsCount());
    }

    @Override // android.view.View
    public boolean callOnClick() {
        OnIndicatorDotClickListener onIndicatorDotClickListener;
        if (this.mIsClickable && (onIndicatorDotClickListener = this.mOnDotClickListener) != null) {
            PageIndicatorModel pageIndicatorModel = this.mModel;
            float[] fArr = this.mTouchPoint;
            onIndicatorDotClickListener.onClick(pageIndicatorModel.getClickedDotIndex(fArr[0], fArr[1]));
        }
        invalidate();
        return super.callOnClick();
    }

    @Override // android.view.View
    public CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        String string = getResources().getString(R$string.indicator_content_description);
        if (!TextUtils.isEmpty(this.mStartContentDescription)) {
            string = this.mStartContentDescription;
        }
        sb.append(string);
        sb.append(", ");
        int i = this.mModel.mAccessCurrentIndex + 1;
        sb.append(getResources().getQuantityString(this.mIndicatorDescriptionID, i, Integer.valueOf(i), Integer.valueOf(this.mModel.mDots.size()), Integer.valueOf(this.mModel.mDots.size())));
        sb.append(", ");
        sb.append(getResources().getString(R$string.indicator_content_end));
        return sb.toString();
    }

    public int getDotsCount() {
        return this.mModel.getDotsCount();
    }

    public boolean isLayoutRtl() {
        if (getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mModel.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        RectF visibleRect = this.mModel.getVisibleRect();
        setMeasuredDimension((int) Math.ceil((double) visibleRect.width()), (int) Math.ceil((double) visibleRect.height()));
    }

    @Override // com.coui.appcompat.indicator.COUIIPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        setCurrentPosition(i, f);
    }

    @Override // com.coui.appcompat.indicator.COUIIPagerIndicator
    public void onPageSelected(int i) {
        this.mModel.mAccessCurrentIndex = i;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        IndicatorSavedState indicatorSavedState = (IndicatorSavedState) parcelable;
        super.onRestoreInstanceState(indicatorSavedState.getSuperState());
        setDotsCount(indicatorSavedState.mDotsCount);
        float f = indicatorSavedState.mCurrentPosition;
        int i = (int) f;
        setCurrentPosition(i, f - ((float) i));
        if (DEBUG) {
            Log.d(TAG, "onRestoreInstanceState dotsCount = " + indicatorSavedState.mDotsCount + " currentPosition = " + indicatorSavedState.mCurrentPosition);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        IndicatorSavedState indicatorSavedState = new IndicatorSavedState(super.onSaveInstanceState());
        indicatorSavedState.mDotsCount = this.mModel.getDotsCount();
        indicatorSavedState.mCurrentPosition = this.mModel.getCurrentPosition();
        if (DEBUG) {
            Log.d(TAG, "onSaveInstanceState dotsCount = " + indicatorSavedState.mDotsCount + " currentPosition = " + indicatorSavedState.mCurrentPosition);
        }
        return indicatorSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mDownTime = System.currentTimeMillis();
        } else if (actionMasked == 1 && System.currentTimeMillis() - this.mDownTime <= ((long) ViewConfiguration.getTapTimeout())) {
            this.mTouchPoint[0] = motionEvent.getX();
            this.mTouchPoint[1] = motionEvent.getY();
            callOnClick();
        }
        return true;
    }

    public void refresh() {
        String resourceTypeName = getResources().getResourceTypeName(this.mStyle);
        TypedArray typedArray = null;
        if ("attr".equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUIPageIndicator, this.mStyle, 0);
        } else if (TtmlNode.TAG_STYLE.equals(resourceTypeName)) {
            typedArray = getContext().obtainStyledAttributes(null, R$styleable.COUIPageIndicator, 0, this.mStyle);
        }
        if (typedArray != null) {
            this.mTraceColor = typedArray.getColor(R$styleable.COUIPageIndicator_traceDotColor, 0);
            this.mDotColor = typedArray.getColor(R$styleable.COUIPageIndicator_dotColor, 0);
            typedArray.recycle();
        }
        setTraceDotColor(this.mTraceColor);
        setPageIndicatorDotsColor(this.mDotColor);
    }

    public void removeDot() {
        this.mModel.removeDot();
    }

    public void setCurrentPosition(int i) {
        setCurrentPosition(i, 0.0f);
    }

    public void setDotsCount(int i) {
        int dotsCount = i - getDotsCount();
        for (int i2 = 0; i2 < Math.abs(dotsCount); i2++) {
            if (dotsCount > 0) {
                addDot();
            } else {
                removeDot();
            }
        }
    }

    public void setIndicatorDescriptionID(int i) {
        try {
            getResources().getQuantityString(this.mIndicatorDescriptionID, 1, 1, 1, 1);
            this.mIndicatorDescriptionID = i;
        } catch (Exception e) {
            COUILog.e(TAG, "setIndicatorDescriptionID indicatorDescriptionID error :" + e.getMessage());
        }
    }

    public void setIsClickable(boolean z) {
        this.mIsClickable = z;
    }

    public void setOnDotClickListener(OnIndicatorDotClickListener onIndicatorDotClickListener) {
        this.mOnDotClickListener = onIndicatorDotClickListener;
    }

    public void setPageIndicatorDotsColor(int i) {
        this.mDotColor = i;
        this.mDotPaint.setColor(i);
        invalidate();
    }

    public void setStartContentDescription(String str) {
        this.mStartContentDescription = str;
    }

    public void setTraceDotColor(int i) {
        this.mTraceColor = i;
        this.mTracePaint.setColor(i);
        invalidate();
    }

    public COUIPageIndicator(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiPageIndicatorStyle);
    }

    public void setCurrentPosition(int i, float f) {
        setCurrentPosition(i, f, false);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public COUIPageIndicator(android.content.Context r2, @androidx.annotation.Nullable android.util.AttributeSet r3, int r4) {
        /*
            r1 = this;
            boolean r0 = com.coui.appcompat.contextutil.COUIContextUtil.isCOUIDarkTheme(r2)
            if (r0 == 0) goto L_0x0009
            int r0 = com.support.indicator.R$style.Widget_COUI_COUIPageIndicator_Dark
            goto L_0x000b
        L_0x0009:
            int r0 = com.support.indicator.R$style.Widget_COUI_COUIPageIndicator
        L_0x000b:
            r1.<init>(r2, r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.indicator.COUIPageIndicator.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setCurrentPosition(int i, float f, boolean z) {
        this.mModel.setCurrentPosition(i, f, z);
        invalidate();
    }

    /* loaded from: classes5.dex */
    public static class IndicatorSavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<IndicatorSavedState> CREATOR = new Parcelable.Creator<IndicatorSavedState>() { // from class: com.coui.appcompat.indicator.COUIPageIndicator.IndicatorSavedState.1
            @Override // android.os.Parcelable.Creator
            public IndicatorSavedState createFromParcel(Parcel parcel) {
                return new IndicatorSavedState(parcel, IndicatorSavedState.class.getClassLoader());
            }

            @Override // android.os.Parcelable.Creator
            public IndicatorSavedState[] newArray(int i) {
                return new IndicatorSavedState[i];
            }
        };
        int mDotsCount = 0;
        float mCurrentPosition = 0.0f;

        public IndicatorSavedState(Parcel parcel) {
            super(parcel);
            readFromParcel(parcel);
        }

        private void readFromParcel(Parcel parcel) {
            this.mDotsCount = parcel.readInt();
            this.mCurrentPosition = parcel.readFloat();
        }

        @Override // java.lang.Object
        public String toString() {
            StringBuilder sb = new StringBuilder("IndicatorSavedState{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("mDotsCount = ");
            sb.append(this.mDotsCount);
            sb.append(" mCurrentPosition = ");
            return j61.a(sb, this.mCurrentPosition, "}");
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mDotsCount);
            parcel.writeFloat(this.mCurrentPosition);
        }

        @RequiresApi(api = 24)
        public IndicatorSavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readFromParcel(parcel);
        }

        public IndicatorSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public COUIPageIndicator(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTouchPoint = new float[2];
        this.mMoveFactorThreshold = 0.005f;
        this.mDownTime = 0;
        this.mIndicatorDescriptionID = R$plurals.coui_page_indicator_description;
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPageIndicator, i, i2);
        this.mTraceColor = obtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_traceDotColor, 0);
        this.mDotColor = obtainStyledAttributes.getColor(R$styleable.COUIPageIndicator_dotColor, 0);
        this.mNormalDotSize = obtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSize, 0.0f);
        this.mMediumDotSize = obtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSizeMedium, 0.0f);
        this.mSmallDotSize = obtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSizeSmall, 0.0f);
        this.mDotsInterval = obtainStyledAttributes.getDimension(R$styleable.COUIPageIndicator_dotSpacing, 0.0f);
        this.mIsClickable = obtainStyledAttributes.getBoolean(R$styleable.COUIPageIndicator_dotClickable, true);
        obtainStyledAttributes.recycle();
        buildModel();
        initPaints();
        setFocusable(false);
    }

    @Deprecated
    public void snapToPosition() {
    }

    @Deprecated
    public void stopTraceAnimator() {
    }

    @Override // com.coui.appcompat.indicator.COUIIPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Deprecated
    public void setDotCornerRadius(int i) {
    }

    @Deprecated
    public void setDotSpacing(int i) {
    }

    @Deprecated
    public void setDotStrokeWidth(int i) {
    }
}
