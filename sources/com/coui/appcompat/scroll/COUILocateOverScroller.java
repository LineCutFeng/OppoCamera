package com.coui.appcompat.scroll;

import android.content.Context;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.vp1;

/* loaded from: classes5.dex */
public class COUILocateOverScroller extends OverScroller implements COUIIOverScroller {
    private static final int FLING_MODE = 1;
    private static final int INVALID_POSITION = -1;
    private static final float ONE = 1.0f;
    private static final Interpolator SCROLL = new Interpolator() { // from class: com.coui.appcompat.scroll.COUILocateOverScroller.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final int SCROLL_DEFAULT_DURATION = 250;
    private static final int SCROLL_MODE = 0;
    private static final String TAG = "COUILocateOverScroller";
    private static final float THOUSAND = 1000.0f;
    private COUlFrameRateScrollSceneHelper mFrameRateHelper;
    private Interpolator mInterpolator;
    private int mMode;
    private COUISplineOverScroller mScrollerX;
    private COUISplineOverScroller mScrollerY;

    /* loaded from: classes5.dex */
    public static class COUISplineOverScroller {
        private static final int BALLISTIC = 2;
        private static final int CUBIC = 1;
        private static final float END_TENSION = 1.0f;
        private static final float GRAVITY = 2000.0f;
        private static final float INFLEXION = 0.35f;
        private static final float LENGTH = 39.37f;
        private static final double MIN_ALPHA = 1.0E-5d;
        private static final int NB_SAMPLES = 100;
        private static final float ONE = 1.0f;
        private static final float P1 = 0.175f;
        private static final float P2 = 0.35000002f;
        private static final float SIX = 6.0f;
        private static final int SPLINE = 0;
        private static final float START_TENSION = 0.5f;
        private static final float THREE = 3.0f;
        private static final float TUNING = 0.84f;
        private static final float TWO = 2.0f;
        private static final float ZERO = 0.0f;
        private float mCurrVelocity;
        private int mCurrentPosition;
        private float mDeceleration;
        private int mDuration;
        private int mFinal;
        private int mOver;
        private float mPhysicalCoeff;
        private int mSplineDistance;
        private int mSplineDuration;
        private int mStart;
        private long mStartTime;
        private int mVelocity;
        private static final float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        private static final float[] SPLINE_POSITION = new float[101];
        private static final float[] SPLINE_TIME = new float[101];
        private float mDurationRatio = 1.0f;
        private float mVelocityRatio = 1.0f;
        private float mFlingFriction = ViewConfiguration.getScrollFriction() * 2.5f;
        private int mState = 0;
        private boolean mFinished = true;

        static {
            float f;
            float a2;
            float f2;
            float f3;
            float f4;
            float f5;
            float a3;
            float f6;
            float f7;
            float f8;
            float f9 = 0.0f;
            float f10 = 0.0f;
            for (int i = 0; i < 100; i++) {
                float f11 = ((float) i) / 100.0f;
                float f12 = 1.0f;
                while (true) {
                    f = 2.0f;
                    a2 = vp1.a(f12, f9, 2.0f, f9);
                    f2 = 3.0f;
                    f3 = 1.0f - a2;
                    f4 = a2 * 3.0f * f3;
                    f5 = a2 * a2 * a2;
                    float f13 = (((P2 * a2) + (f3 * P1)) * f4) + f5;
                    if (((double) Math.abs(f13 - f11)) < 1.0E-5d) {
                        break;
                    } else if (f13 > f11) {
                        f12 = a2;
                    } else {
                        f9 = a2;
                    }
                }
                SPLINE_POSITION[i] = (((f3 * 0.5f) + a2) * f4) + f5;
                float f14 = 1.0f;
                while (true) {
                    a3 = vp1.a(f14, f10, f, f10);
                    f6 = 1.0f - a3;
                    f7 = f2 * a3 * f6;
                    f8 = a3 * a3 * a3;
                    float f15 = (((f6 * 0.5f) + a3) * f7) + f8;
                    if (((double) Math.abs(f15 - f11)) < 1.0E-5d) {
                        break;
                    }
                    if (f15 > f11) {
                        f14 = a3;
                    } else {
                        f10 = a3;
                    }
                    f = 2.0f;
                    f2 = 3.0f;
                }
                SPLINE_TIME[i] = (((a3 * P2) + (f6 * P1)) * f7) + f8;
            }
            SPLINE_POSITION[100] = 1.0f;
            SPLINE_TIME[100] = 1.0f;
        }

        public COUISplineOverScroller(Context context) {
            this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * TUNING;
        }

        private void adjustDuration(int i, int i2, int i3) {
            float abs = Math.abs(((float) (i3 - i)) / ((float) (i2 - i)));
            int i4 = (int) (abs * 100.0f);
            if (i4 < 100 && i4 >= 0) {
                float f = ((float) i4) / 100.0f;
                int i5 = i4 + 1;
                float[] fArr = SPLINE_TIME;
                float f2 = fArr[i4];
                this.mDuration = (int) (((float) this.mDuration) * kw5.a(fArr[i5], f2, (abs - f) / ((((float) i5) / 100.0f) - f), f2));
            }
        }

        private void fitOnBounceCurve(int i, int i2, int i3) {
            float f = this.mDeceleration;
            float f2 = ((float) (-i3)) / f;
            float f3 = (float) i3;
            float sqrt = (float) Math.sqrt((((double) ((((f3 * f3) / 2.0f) / Math.abs(f)) + ((float) Math.abs(i2 - i)))) * 2.0d) / ((double) Math.abs(this.mDeceleration)));
            this.mStartTime -= (long) ((int) ((sqrt - f2) * 1000.0f));
            this.mCurrentPosition = i2;
            this.mStart = i2;
            this.mVelocity = (int) ((-this.mDeceleration) * sqrt);
        }

        private static float getDeceleration(int i) {
            if (i > 0) {
                return -2000.0f;
            }
            return GRAVITY;
        }

        private double getSplineDeceleration(int i) {
            return Math.log((double) ((((float) Math.abs(i)) * 0.35f) / (this.mFlingFriction * this.mPhysicalCoeff)));
        }

        private double getSplineFlingDistance(int i) {
            double splineDeceleration = getSplineDeceleration(i);
            float f = DECELERATION_RATE;
            return Math.exp((((double) f) / (((double) f) - 1.0d)) * splineDeceleration) * ((double) (this.mFlingFriction * this.mPhysicalCoeff));
        }

        private int getSplineFlingDuration(int i) {
            return (int) (Math.exp(getSplineDeceleration(i) / ((double) (DECELERATION_RATE - 1.0f))) * 1000.0d);
        }

        private void onEdgeReached() {
            int i = this.mVelocity;
            float f = ((float) i) * ((float) i);
            float abs = f / (Math.abs(this.mDeceleration) * 2.0f);
            float signum = Math.signum((float) this.mVelocity);
            int i2 = this.mOver;
            if (abs > ((float) i2)) {
                this.mDeceleration = ((-signum) * f) / (((float) i2) * 2.0f);
                abs = (float) i2;
            }
            this.mOver = (int) abs;
            this.mState = 2;
            int i3 = this.mStart;
            int i4 = this.mVelocity;
            if (i4 <= 0) {
                abs = -abs;
            }
            this.mFinal = i3 + ((int) abs);
            this.mDuration = -((int) ((((float) i4) * 1000.0f) / this.mDeceleration));
        }

        private void startAfterEdge(int i, int i2, int i3, int i4) {
            boolean z;
            int i5;
            int i6;
            int i7;
            boolean z2 = true;
            if (i <= i2 || i >= i3) {
                if (i > i3) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i5 = i3;
                } else {
                    i5 = i2;
                }
                int i8 = i - i5;
                if (i8 * i4 < 0) {
                    z2 = false;
                }
                if (z2) {
                    startBounceAfterEdge(i, i5, i4);
                } else if (getSplineFlingDistance(i4) > ((double) Math.abs(i8))) {
                    if (z) {
                        i6 = i2;
                    } else {
                        i6 = i;
                    }
                    if (z) {
                        i7 = i;
                    } else {
                        i7 = i3;
                    }
                    fling(i, i4, i6, i7, this.mOver);
                } else {
                    startSpringback(i, i5, i4);
                }
            } else {
                Log.e(COUILocateOverScroller.TAG, "startAfterEdge called from a valid position");
                this.mFinished = true;
            }
        }

        private void startBounceAfterEdge(int i, int i2, int i3) {
            int i4;
            if (i3 == 0) {
                i4 = i - i2;
            } else {
                i4 = i3;
            }
            this.mDeceleration = getDeceleration(i4);
            fitOnBounceCurve(i, i2, i3);
            onEdgeReached();
        }

        private void startSpringback(int i, int i2, int i3) {
            this.mFinished = false;
            this.mState = 1;
            this.mCurrentPosition = i;
            this.mStart = i;
            this.mFinal = i2;
            int i4 = i - i2;
            this.mDeceleration = getDeceleration(i4);
            this.mVelocity = -i4;
            this.mOver = Math.abs(i4);
            this.mDuration = (int) (Math.sqrt((double) ((((float) i4) * -2.0f) / this.mDeceleration)) * 1000.0d);
        }

        public boolean continueWhenFinished() {
            int i = this.mState;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                if (i == 2) {
                    this.mStartTime += (long) this.mDuration;
                    startSpringback(this.mFinal, this.mStart, 0);
                }
            } else if (this.mDuration >= this.mSplineDuration) {
                return false;
            } else {
                int i2 = this.mFinal;
                this.mCurrentPosition = i2;
                this.mStart = i2;
                int i3 = (int) this.mCurrVelocity;
                this.mVelocity = i3;
                this.mDeceleration = getDeceleration(i3);
                this.mStartTime += (long) this.mDuration;
                onEdgeReached();
            }
            update();
            return true;
        }

        public void finish() {
            this.mCurrentPosition = this.mFinal;
            this.mFinished = true;
        }

        public void fling(int i, int i2, int i3, int i4, int i5) {
            double d;
            this.mOver = i5;
            this.mFinished = false;
            float f = (float) i2;
            this.mCurrVelocity = f;
            this.mVelocity = i2;
            this.mDuration = 0;
            this.mSplineDuration = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mCurrentPosition = i;
            this.mStart = i;
            if (i > i4 || i < i3) {
                startAfterEdge(i, i3, i4, i2);
                return;
            }
            float f2 = this.mVelocityRatio;
            if (f2 != 1.0f) {
                i2 = (int) (f * f2);
                float f3 = (float) i2;
                this.mCurrVelocity = f3;
                this.mVelocity = Math.round(f3 * f2);
            }
            this.mState = 0;
            if (i2 != 0) {
                int round = Math.round(((float) getSplineFlingDuration(i2)) * this.mDurationRatio);
                this.mDuration = round;
                this.mSplineDuration = round;
                d = getSplineFlingDistance(i2);
            } else {
                d = 0.0d;
            }
            int signum = (int) (d * ((double) Math.signum((float) i2)));
            this.mSplineDistance = signum;
            int i6 = i + signum;
            this.mFinal = i6;
            if (i6 < i3) {
                adjustDuration(this.mStart, i6, i3);
                this.mFinal = i3;
            }
            int i7 = this.mFinal;
            if (i7 > i4) {
                adjustDuration(this.mStart, i7, i4);
                this.mFinal = i4;
            }
        }

        public void notifyEdgeReached(int i, int i2, int i3) {
            if (this.mState == 0) {
                this.mOver = i3;
                this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                startAfterEdge(i, i2, i2, (int) this.mCurrVelocity);
            }
        }

        public void setFinalPosition(int i) {
            this.mFinal = i;
            this.mSplineDistance = i - this.mStart;
            this.mFinished = false;
        }

        public void setFriction(float f) {
            this.mFlingFriction = f;
        }

        public boolean springback(int i, int i2, int i3) {
            this.mFinished = true;
            this.mCurrentPosition = i;
            this.mStart = i;
            this.mFinal = i;
            this.mVelocity = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = 0;
            if (i < i2) {
                startSpringback(i, i2, 0);
            } else if (i > i3) {
                startSpringback(i, i3, 0);
            }
            return !this.mFinished;
        }

        public void startScroll(int i, int i2, int i3) {
            this.mFinished = false;
            this.mCurrentPosition = i;
            this.mStart = i;
            this.mFinal = i + i2;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = i3;
            this.mDeceleration = 0.0f;
            this.mVelocity = 0;
        }

        public boolean update() {
            double d;
            float f;
            float f2;
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mStartTime;
            if (currentAnimationTimeMillis != 0) {
                int i = this.mDuration;
                if (currentAnimationTimeMillis > ((long) i)) {
                    return false;
                }
                int i2 = this.mState;
                if (i2 == 0) {
                    int i3 = this.mSplineDuration;
                    float f3 = ((float) currentAnimationTimeMillis) / ((float) i3);
                    int i4 = (int) (f3 * 100.0f);
                    if (i4 >= 100 || i4 < 0) {
                        f2 = 1.0f;
                        f = 0.0f;
                    } else {
                        float f4 = ((float) i4) / 100.0f;
                        int i5 = i4 + 1;
                        float[] fArr = SPLINE_POSITION;
                        float f5 = fArr[i4];
                        f = (fArr[i5] - f5) / ((((float) i5) / 100.0f) - f4);
                        f2 = kw5.a(f3, f4, f, f5);
                    }
                    int i6 = this.mSplineDistance;
                    this.mCurrVelocity = ((f * ((float) i6)) / ((float) i3)) * 1000.0f;
                    d = (double) (f2 * ((float) i6));
                } else if (i2 == 1) {
                    float f6 = ((float) currentAnimationTimeMillis) / ((float) i);
                    float f7 = f6 * f6;
                    float signum = Math.signum((float) this.mVelocity);
                    int i7 = this.mOver;
                    float f8 = (3.0f * f7) - ((2.0f * f6) * f7);
                    this.mCurrVelocity = ((-f6) + f7) * signum * ((float) i7) * SIX;
                    d = (double) (f8 * ((float) i7) * signum);
                } else if (i2 != 2) {
                    d = 0.0d;
                } else {
                    float f9 = ((float) currentAnimationTimeMillis) / 1000.0f;
                    int i8 = this.mVelocity;
                    float f10 = this.mDeceleration;
                    this.mCurrVelocity = (f10 * f9) + ((float) i8);
                    d = (double) ((((f10 * f9) * f9) / 2.0f) + (((float) i8) * f9));
                }
                this.mCurrentPosition = this.mStart + ((int) Math.round(d));
                return true;
            } else if (this.mDuration > 0) {
                return true;
            } else {
                return false;
            }
        }

        public void updateScroll(float f) {
            int i = this.mStart;
            this.mCurrentPosition = Math.round(f * ((float) (this.mFinal - i))) + i;
        }
    }

    public COUILocateOverScroller(Context context) {
        this(context, null);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void abortAnimation() {
        this.mScrollerX.finish();
        this.mScrollerY.finish();
        this.mFrameRateHelper.setFrameRate(false);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public boolean computeScrollOffset() {
        if (isCOUIFinished()) {
            return false;
        }
        int i = this.mMode;
        if (i == 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mScrollerX.mStartTime;
            int i2 = this.mScrollerX.mDuration;
            if (currentAnimationTimeMillis < ((long) i2)) {
                float interpolation = this.mInterpolator.getInterpolation(((float) currentAnimationTimeMillis) / ((float) i2));
                this.mScrollerX.updateScroll(interpolation);
                this.mScrollerY.updateScroll(interpolation);
            } else {
                abortAnimation();
            }
        } else if (i == 1) {
            if (!this.mScrollerX.mFinished && !this.mScrollerX.update() && !this.mScrollerX.continueWhenFinished()) {
                this.mScrollerX.finish();
            }
            if (!this.mScrollerY.mFinished && !this.mScrollerY.update() && !this.mScrollerY.continueWhenFinished()) {
                this.mScrollerY.finish();
            }
        }
        return true;
    }

    public void enableFrameRate(boolean z) {
        this.mFrameRateHelper.enableFrameRate(z);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUICurrX() {
        return this.mScrollerX.mCurrentPosition;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUICurrY() {
        return this.mScrollerY.mCurrentPosition;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUIFinalX() {
        return this.mScrollerX.mFinal;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public int getCOUIFinalY() {
        return this.mScrollerY.mFinal;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocity() {
        return (float) Math.hypot((double) this.mScrollerX.mCurrVelocity, (double) this.mScrollerY.mCurrVelocity);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityX() {
        return this.mScrollerX.mCurrVelocity;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityY() {
        return this.mScrollerY.mCurrVelocity;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public boolean isCOUIFinished() {
        if (!this.mScrollerX.mFinished || !this.mScrollerY.mFinished) {
            return false;
        }
        return true;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public boolean isScrollingInDirection(float f, float f2) {
        int i = this.mScrollerX.mFinal - this.mScrollerX.mStart;
        int i2 = this.mScrollerY.mFinal - this.mScrollerY.mStart;
        if (!isFinished() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) i2)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        this.mScrollerX.notifyEdgeReached(i, i2, i3);
        springBack(i, 0, 0, 0, 0, 0);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void notifyVerticalEdgeReached(int i, int i2, int i3) {
        this.mScrollerY.notifyEdgeReached(i, i2, i3);
        springBack(0, i, 0, 0, 0, 0);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityX(float f) {
        this.mScrollerX.mCurrVelocity = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityY(float f) {
        this.mScrollerY.mCurrVelocity = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setDurationRatio(float f) {
        this.mScrollerX.mDurationRatio = f;
        this.mScrollerY.mDurationRatio = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalX(int i) {
        if (i != -1) {
            this.mScrollerX.setFinalPosition(i);
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalY(int i) {
        if (i != -1) {
            this.mScrollerY.setFinalPosition(i);
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFlingFriction(float f) {
        this.mScrollerX.setFriction(f);
        this.mScrollerY.setFriction(f);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = SCROLL;
        } else {
            this.mInterpolator = interpolator;
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityXRatio(float f) {
        this.mScrollerX.mVelocityRatio = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityYRatio(float f) {
        this.mScrollerY.mVelocityRatio = f;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        boolean springback = this.mScrollerX.springback(i, i3, i4);
        boolean springback2 = this.mScrollerY.springback(i2, i5, i6);
        if (springback || springback2) {
            this.mMode = 1;
        }
        if (springback || springback2) {
            return true;
        }
        return false;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    public COUILocateOverScroller(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.mScrollerX = new COUISplineOverScroller(context);
        this.mScrollerY = new COUISplineOverScroller(context);
        if (interpolator == null) {
            this.mInterpolator = SCROLL;
        } else {
            this.mInterpolator = interpolator;
        }
        this.mFrameRateHelper = new COUlFrameRateScrollSceneHelper(false);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i2 > i8 || i2 < i7) {
            springBack(i, i2, i5, i6, i7, i8);
        } else {
            fling(i, i2, i3, i4);
        }
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.mMode = 0;
        this.mScrollerX.startScroll(i, i3, i5);
        this.mScrollerY.startScroll(i2, i4, i5);
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4) {
        this.mMode = 1;
        this.mScrollerX.fling(i, i3, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.mScrollerY.fling(i2, i4, Integer.MIN_VALUE, Integer.MAX_VALUE, 0);
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCOUIFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setIsScrollView(boolean z) {
    }
}
