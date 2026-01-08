package com.coui.appcompat.scroll;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import com.coui.appcompat.animation.COUISpringInterpolator;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.ci5;
import com.oplus.aiunit.vision.d0f;
import com.oplus.aiunit.vision.kw5;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.yge;
import com.oplus.aiunit.vision.zl2;
import java.lang.reflect.Method;

/* loaded from: classes5.dex */
public class SpringOverScroller extends OverScroller implements COUIIOverScroller {
    public static final float COUI_FLING_FRICTION_FAST = 0.76f;
    public static final int COUI_FLING_MODE_FAST = 0;
    public static final int COUI_FLING_MODE_NORMAL = 1;
    public static boolean DEBUG = false;
    private static final float ERROR_THRESHOLD = 0.025f;
    private static final int FLING_MODE = 1;
    private static final int FLING_SPEED_INCREASE_COUNT_THRESHOLD = 4;
    private static final int FLING_SPEED_INCREASE_EDGE_REACHED_VELOCITY = 1000;
    private static final int FLING_SPEED_INCREASE_EDGE_REACHED_VELOCITY_THRESHOLD = 20000;
    private static final int FLING_SPEED_INCREASE_MAX_VELOCITY = 70000;
    private static final float FLING_SPEED_INCREASE_RATE = 1.4f;
    private static final int FLING_SPEED_INCREASE_TIME_INTERVAL_THRESHOLD = 500;
    private static final int FLING_SPEED_INCREASE_VELOCITY_THRESHOLD = 8000;
    private static final float MIN_FRAME_INTERVAL = 0.008f;
    private static final double MIN_UPDATE_ONE_STEP = 0.20000000298023224d;
    private static final float NANO_ONE_SECOND = 1.0E9f;
    private static final float NANO_TO_MILLIS = 1000000.0f;
    private static final float ONE_SECOND = 1000.0f;
    private static final int REST_MODE = 2;
    private static final int SCROLL_DEFAULT_DURATION = 250;
    private static final int SCROLL_MODE = 0;
    private static final float SOLVER_TIMESTEP_SEC = 0.016f;
    public static final String TAG = "SpringOverScroller";
    private static final int VSYNC_DURATION = 5000;
    private static float mRefreshTime;
    private static float mSpringBackFriction;
    private final Choreographer.FrameCallback mCallback;
    private boolean mCancelCallback;
    private Context mContext;
    private int mContinuousFlingCount;
    private long mCurrentComputeTimeFromCallback;
    private boolean mEnableFlingSpeedIncrease;
    private COUlFrameRateScrollSceneHelper mFrameRateHelper;
    private Interpolator mInterpolator;
    private boolean mIsUpdateTimeFromCallback;
    private long mLastComputeTimeFromCallback;
    private float mLastFlingSpeedIncreaseRate;
    private long mLastFlingTime;
    private int mMode;
    private ReboundOverScroller mScrollerX;
    private ReboundOverScroller mScrollerY;

    /* loaded from: classes5.dex */
    public static class COUIViscousFluidInterpolator implements Interpolator {
        private static final float VISCOUS_FLUID_NORMALIZE;
        private static final float VISCOUS_FLUID_OFFSET;
        private static final float VISCOUS_FLUID_SCALE = 8.0f;

        static {
            float viscousFluid = 1.0f / viscousFluid(1.0f);
            VISCOUS_FLUID_NORMALIZE = viscousFluid;
            VISCOUS_FLUID_OFFSET = 1.0f - (viscousFluid * viscousFluid(1.0f));
        }

        private static float viscousFluid(float f) {
            float f2 = f * 8.0f;
            if (f2 < 1.0f) {
                return f2 - (1.0f - ((float) Math.exp((double) (-f2))));
            }
            return kw5.a(1.0f, (float) Math.exp((double) (1.0f - f2)), 0.63212055f, 0.36787945f);
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float viscousFluid = VISCOUS_FLUID_NORMALIZE * viscousFluid(f);
            if (viscousFluid > 0.0f) {
                return viscousFluid + VISCOUS_FLUID_OFFSET;
            }
            return viscousFluid;
        }
    }

    /* loaded from: classes5.dex */
    public static class ReboundOverScroller {
        private static final float DEFAULT_CUTRATIO = 1.0f;
        private static final double DEFAULT_DAMPINGRATIO = 1.15d;
        private static final double DEFAULT_STIFFNESS = 40.0d;
        private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
        private static final double DELTA_POSITION_HIGH = 0.35d;
        private static final double DELTA_POSITION_LOW = 0.2d;
        private static final double DELTA_POSITION_MID = 0.3d;
        private static final double DELTA_POSITION_VELOCITY_HIGH = 8000.0d;
        private static final double DELTA_POSITION_VELOCITY_LOW = 5000.0d;
        private static final float DISTANCE_SCALE_MAX = 1.0f;
        private static final float DISTANCE_SCALE_MID = 0.8f;
        private static final float DISTANCE_SCALE_MIN = 0.4f;
        private static final float DURATION_SCALE_MAX = 1.3f;
        private static final float DURATION_SCALE_MID = 0.8f;
        private static final float DURATION_SCALE_MIN = 0.5f;
        private static final float FLING_CHANGE_INCREASE_STEP = 1.2f;
        private static final float FLING_CHANGE_REDUCE_STEP = 0.6f;
        private static final float FLING_DXDT_RATIO = 0.167f;
        private static final double FLING_FRICTION_DIVISOR = 10000.0d;
        private static final float FLING_VELOCITY_HIGH = 10000.0f;
        private static final float FLING_VELOCITY_HIGHEST = 20000.0f;
        private static final float FLING_VELOCITY_LOW = 6000.0f;
        private static final float FLING_VELOCITY_LOWEST = 2000.0f;
        private static final float FLOAT_1 = 1.0f;
        private static final float FLOAT_2 = 2.0f;
        private static final double INCREASE_FRICTION_COEF = 0.00125d;
        private static final double MAX_VELOCITY_ADJUST_FRICTION = 10000.0d;
        private static final double MID_VELOCITY_ADJUST_FRICTION = 4000.0d;
        private static final double MIN_FLING_FRICTION_REDUCE = 2.0d;
        private static final double MIN_VELOCITY_ADJUST_FRICTION = 1000.0d;
        public static final long NANOS_PER_MS = 1000000;
        private static final int NUM_60 = 60;
        private static final float ONE_MILLION = 1.0E-7f;
        private static final double REDUCE_FRICTION_COEF = 0.00125d;
        private static final float REST_SPEED_THRESHOLD = 5.0f;
        private static final int SPRING_BACK_ADJUST_TENSION_VALUE = 100;
        private static final int SPRING_BACK_ADJUST_THRESHOLD = 180;
        private static final float SPRING_BACK_FRICTION = 12.19f;
        private static final float SPRING_BACK_STOP_THRESHOLD = 0.25f;
        private static final float SPRING_BACK_TENSION = 16.0f;
        private static final long TIME_ADJUST_FRICTION = 480;
        private static final double VELOCITY_REDUCE_FRICTION = 2000.0d;
        private static float sCouiFlingFrictionNormal = 0.2f;
        private static double sMidFlingBaseFriction = 2.5d;
        private static double sSlowFlingBaseFriction = 2.5d;
        private static float sTimeIncrease = 1.0f;
        private boolean mCancelCallback;
        private Choreographer mChoreographer;
        private boolean mComputeTimeFromCallbackUpdated;
        private ReboundConfig mConfig;
        private long mCurrentComputeTime;
        private long mCurrentComputeTimeFromCallback;
        private int mDuration;
        private double mEndValue;
        private ReboundConfig mFlingConfig;
        private float mFlingFriction;
        private Method mGetFrameIntervalNanos;
        private boolean mIsSpringBack;
        private long mLastComputeTime;
        private long mLastComputeTimeFromCallback;
        private long mLastFlingUpdateTime;
        private int mScrollFinal;
        private int mScrollStart;
        private long mScrollStartTime;
        private int mSimulateDuration;
        private int mSimulateSplineDistance;
        private int mSimulateSplineDuration;
        private int mSplineDistance;
        private int mSplineDuration;
        private double mSplineMinDelta;
        private COUISpringInterpolator mSpringInterpolator;
        private long mStartTime;
        private double mStartValue;
        private boolean mTensionAdjusted;
        private boolean mWithSpring;
        private PhysicsState mCurrentState = new PhysicsState();
        private PhysicsState mPreviousState = new PhysicsState();
        private PhysicsState mTempState = new PhysicsState();
        private double mRestSpeedThreshold = 20.0d;
        private double mDisplacementFromRestThreshold = 0.05d;
        private int mCOUICount = 1;
        private boolean mIsScrollView = false;
        private float mSpringBackTensionMultiple = 0.83f;
        private ReboundConfig mSpringBackConfig = new ReboundConfig(12.1899995803833d, 16.0d);
        private boolean mFinished = true;

        /* loaded from: classes5.dex */
        public static class PhysicsState {
            double mPosition;
            double mVelocity;
        }

        /* loaded from: classes5.dex */
        public static class ReboundConfig {
            double mFriction;
            double mTension;

            public ReboundConfig(double d, double d2) {
                this.mFriction = (double) frictionFromOrigamiValue((float) d);
                this.mTension = tensionFromOrigamiValue((float) d2);
            }

            private float frictionFromOrigamiValue(float f) {
                if (f == 0.0f) {
                    return 0.0f;
                }
                return kw5.a(f, 8.0f, 3.0f, 25.0f);
            }

            private double tensionFromOrigamiValue(float f) {
                if (f == 0.0f) {
                    return 0.0d;
                }
                return (double) kw5.a(f, 30.0f, 3.62f, 194.0f);
            }

            public void setFriction(double d) {
                this.mFriction = (double) frictionFromOrigamiValue((float) d);
            }

            public void setTension(double d) {
                this.mTension = tensionFromOrigamiValue((float) d);
            }
        }

        public ReboundOverScroller() {
            float f = sCouiFlingFrictionNormal;
            this.mFlingFriction = f;
            this.mFlingConfig = new ReboundConfig((double) f, 0.0d);
            setConfig(this.mFlingConfig);
            int animLevel = UIUtil.getAnimLevel();
            if (animLevel == 2) {
                sMidFlingBaseFriction = 3.799999952316284d;
                sSlowFlingBaseFriction = 3.4000000953674316d;
            } else if (animLevel >= 3) {
                sMidFlingBaseFriction = 4.5d;
                sSlowFlingBaseFriction = 4.0d;
                sCouiFlingFrictionNormal = 0.24f;
            }
        }

        private void adjustFrictionByStartVelocity() {
            if (!this.mIsSpringBack && this.mCOUICount == 1) {
                if (Math.abs(this.mCurrentState.mVelocity) > MID_VELOCITY_ADJUST_FRICTION && Math.abs(this.mCurrentState.mVelocity) < 10000.0d) {
                    this.mConfig.mFriction = sMidFlingBaseFriction;
                } else if (Math.abs(this.mCurrentState.mVelocity) <= MID_VELOCITY_ADJUST_FRICTION) {
                    this.mConfig.mFriction = sSlowFlingBaseFriction;
                }
            }
        }

        private void calculateCurStateWithInterpolator(float f) {
            float interpolation = this.mSpringInterpolator.getInterpolation(f);
            PhysicsState physicsState = this.mCurrentState;
            physicsState.mPosition = ((double) (((float) this.mSimulateSplineDistance) * interpolation)) + this.mStartValue;
            physicsState.mVelocity = (double) (((this.mSpringInterpolator.getSpeed(f) * ((float) this.mSimulateSplineDistance)) / ((float) this.mSimulateSplineDuration)) * 1000.0f);
            if (SpringOverScroller.DEBUG) {
                StringBuilder a2 = d0f.a(" calculateCurStateWithInterpolator fraction:", f, ", ratio: ", interpolation, ", position : ");
                a2.append(this.mCurrentState.mPosition);
                a2.append(", mVelocity: ");
                a2.append(this.mCurrentState.mVelocity);
                Log.d(SpringOverScroller.TAG, a2.toString());
            }
            this.mCOUICount++;
        }

        private int[] calculateFinalPosition(double d, boolean z) {
            PhysicsState physicsState = this.mCurrentState;
            int i = (int) physicsState.mPosition;
            int i2 = (int) physicsState.mVelocity;
            int i3 = this.mCOUICount;
            boolean z2 = this.mFinished;
            PhysicsState physicsState2 = this.mTempState;
            physicsState2.mPosition = 0.0d;
            physicsState2.mVelocity = 0.0d;
            float f = 1000.0f;
            float unused = SpringOverScroller.mRefreshTime = (((float) getFrameIntervalNanos()) / SpringOverScroller.NANO_TO_MILLIS) / 1000.0f;
            if (SpringOverScroller.mRefreshTime == 0.0f) {
                calculateRefreshTime();
            }
            if (SpringOverScroller.DEBUG) {
                Log.d(SpringOverScroller.TAG, this + " calculateFinalPosition finalValue " + d + " savedPosition " + i + " savedVelocity " + i2 + ", mRefreshTime: " + SpringOverScroller.mRefreshTime);
            }
            boolean z3 = true;
            this.mCOUICount = 1;
            boolean z4 = false;
            while (!this.mFinished) {
                double d2 = this.mCurrentState.mPosition;
                if (z) {
                    calculateCurStateWithInterpolator(((SpringOverScroller.mRefreshTime * ((float) this.mCOUICount)) * f) / ((float) this.mSimulateSplineDuration));
                } else {
                    calculateOnceWithRebound();
                }
                double d3 = this.mCurrentState.mPosition;
                double abs = Math.abs(d3 - d2);
                if (lostVelocity()) {
                    if (SpringOverScroller.DEBUG) {
                        Log.d(SpringOverScroller.TAG, this + " calculateFinalPosition lostVelocity");
                    }
                    this.mFinished = z3;
                }
                if (abs < this.mSplineMinDelta) {
                    if (SpringOverScroller.DEBUG) {
                        Log.d(SpringOverScroller.TAG, this + " calculateFinalPosition deltaPosition < " + this.mSplineMinDelta);
                    }
                    z3 = true;
                    this.mFinished = true;
                } else {
                    z3 = true;
                }
                if (d != -1.0d && !z4) {
                    if ((d3 - d) * (d2 - d) <= 0.0d) {
                        this.mCurrentState.mPosition = d;
                        if (z) {
                            this.mDuration = (int) (SpringOverScroller.mRefreshTime * ((float) this.mCOUICount) * 1000.0f);
                        } else {
                            this.mSimulateDuration = (int) (SpringOverScroller.mRefreshTime * ((float) this.mCOUICount) * 1000.0f);
                        }
                        if (SpringOverScroller.DEBUG) {
                            Log.d(SpringOverScroller.TAG, this + " calculateFinalPosition reaching edge" + d);
                        }
                        z4 = z3;
                    }
                }
                f = 1000.0f;
            }
            int i4 = (int) (SpringOverScroller.mRefreshTime * ((float) this.mCOUICount) * 1000.0f);
            PhysicsState physicsState3 = this.mCurrentState;
            physicsState3.mPosition = (double) i;
            physicsState3.mVelocity = (double) i2;
            this.mCOUICount = i3;
            PhysicsState physicsState4 = this.mTempState;
            physicsState4.mPosition = 0.0d;
            physicsState4.mVelocity = 0.0d;
            this.mFinished = z2;
            return new int[]{(int) this.mCurrentState.mPosition, i4};
        }

        private void calculateOnceWithRebound() {
            PhysicsState physicsState = this.mCurrentState;
            double d = physicsState.mPosition;
            double d2 = physicsState.mVelocity;
            PhysicsState physicsState2 = this.mTempState;
            double d3 = physicsState2.mPosition;
            double d4 = physicsState2.mVelocity;
            adjustFrictionByStartVelocity();
            double d5 = (this.mEndValue - d3) * this.mConfig.mTension;
            double d6 = ((((double) SpringOverScroller.mRefreshTime) * d5) / MIN_FLING_FRICTION_REDUCE) + d2;
            ReboundConfig reboundConfig = this.mConfig;
            double d7 = ((this.mEndValue - (((((double) SpringOverScroller.mRefreshTime) * d2) / MIN_FLING_FRICTION_REDUCE) + d)) * reboundConfig.mTension) - (reboundConfig.mFriction * d6);
            double d8 = ((((double) SpringOverScroller.mRefreshTime) * d7) / MIN_FLING_FRICTION_REDUCE) + d2;
            ReboundConfig reboundConfig2 = this.mConfig;
            double d9 = ((this.mEndValue - (((((double) SpringOverScroller.mRefreshTime) * d6) / MIN_FLING_FRICTION_REDUCE) + d)) * reboundConfig2.mTension) - (reboundConfig2.mFriction * d8);
            double d10 = (((double) SpringOverScroller.mRefreshTime) * d8) + d;
            double d11 = (((double) SpringOverScroller.mRefreshTime) * d9) + d2;
            ReboundConfig reboundConfig3 = this.mConfig;
            double d12 = reboundConfig3.mTension;
            double d13 = ((d7 + d9) * MIN_FLING_FRICTION_REDUCE) + d5;
            PhysicsState physicsState3 = this.mTempState;
            physicsState3.mVelocity = d11;
            physicsState3.mPosition = d10;
            PhysicsState physicsState4 = this.mCurrentState;
            physicsState4.mVelocity = ((d13 + (((this.mEndValue - d10) * d12) - (reboundConfig3.mFriction * d11))) * 0.16699999570846558d * ((double) SpringOverScroller.mRefreshTime)) + d2;
            physicsState4.mPosition = ((((d6 + d8) * MIN_FLING_FRICTION_REDUCE) + d2 + d11) * 0.16699999570846558d * ((double) SpringOverScroller.mRefreshTime)) + d;
            if (SpringOverScroller.DEBUG) {
                Log.d(SpringOverScroller.TAG, " calculateOnceWithRebound, position : " + this.mCurrentState.mPosition + ", mVelocity: " + this.mCurrentState.mVelocity + ",mTempState.mPosition:" + this.mTempState.mPosition + ",mTempState.mVelocity:" + this.mTempState.mVelocity);
            }
            this.mCOUICount++;
        }

        /* access modifiers changed from: private */
        public void fling(int i, int i2, int i3, int i4, int i5) {
            double d;
            if (SpringOverScroller.DEBUG) {
                Log.d(SpringOverScroller.TAG, this + " fling start " + i + " min " + i2 + " max " + i3 + " velocity " + i4 + " over " + i5);
            }
            this.mSplineMinDelta = getSplineMinDelta((float) Math.abs(i4));
            this.mFinished = false;
            initFling(i, i4);
            this.mSplineDuration = 0;
            this.mDuration = 0;
            this.mSimulateSplineDuration = 0;
            this.mSimulateDuration = 0;
            this.mSpringInterpolator = new COUISpringInterpolator(DEFAULT_STIFFNESS, DEFAULT_DAMPINGRATIO, (double) i4, 1.0f, DEFAULT_VELOCITY_UNIT, true);
            initFling(i, i4);
            float durationScale = getDurationScale((float) Math.abs(i4));
            float distanceScale = getDistanceScale((float) Math.abs(i4));
            if (i4 >= 0) {
                d = (double) i3;
            } else {
                d = (double) i2;
            }
            int[] calculateFinalPosition = calculateFinalPosition(d, false);
            int i6 = calculateFinalPosition[0];
            int i7 = i6 - i;
            boolean z = true;
            int i8 = calculateFinalPosition[1];
            int i9 = this.mSimulateDuration;
            if (i9 == 0) {
                i9 = i8;
            }
            this.mSimulateDuration = i9;
            this.mSimulateSplineDistance = (int) (((float) i7) * distanceScale);
            this.mSimulateSplineDuration = (int) (((float) i8) * durationScale);
            int[] calculateFinalPosition2 = calculateFinalPosition(d, true);
            int i10 = calculateFinalPosition2[0];
            this.mSplineDistance = i10 - i;
            int i11 = calculateFinalPosition2[1];
            this.mSplineDuration = i11;
            int i12 = this.mDuration;
            if (i12 == 0) {
                i12 = i11;
            }
            this.mDuration = i12;
            if (i11 != i12) {
                z = false;
            }
            this.mWithSpring = z;
            if (SpringOverScroller.DEBUG) {
                StringBuilder sb = new StringBuilder();
                sb.append(this);
                sb.append(" fling mStartTime ");
                sb.append(this.mStartTime);
                sb.append(" mStart ");
                sb.append(this.mStartValue);
                sb.append(" edge ");
                sb.append(d);
                sb.append(" distanceScale ");
                zl2.a(sb, distanceScale, " durationScale ", durationScale, " mWithSpring ");
                sb.append(this.mWithSpring);
                sb.append(" [ Distance_old ");
                sb.append(i7);
                sb.append(" Distance_new ");
                u61.b(sb, this.mSplineDistance, " ] [ SplineDuration_old ", i8, " Duration_old ");
                sb.append(this.mSimulateDuration);
                sb.append(" SplineDuration_new ");
                sb.append(this.mSplineDuration);
                sb.append(" Duration_new ");
                sb.append(this.mDuration);
                sb.append(" ]");
                Log.d(SpringOverScroller.TAG, sb.toString());
            }
            if (!this.mWithSpring) {
                this.mSplineDistance = i7;
                this.mSplineDuration = i8;
                this.mDuration = this.mSimulateDuration;
                this.mEndValue = (double) Math.max(Math.min(i6, i3), i2);
                return;
            }
            this.mEndValue = (double) Math.max(Math.min(i10, i3), i2);
        }

        private float getDistanceScale(float f) {
            float f2;
            float f3 = 1.0f;
            if (f <= FLING_VELOCITY_LOWEST) {
                return 1.0f;
            }
            if (f <= FLING_VELOCITY_LOW) {
                f2 = ((f - FLING_VELOCITY_LOWEST) / 4000.0f) * 0.19999999f;
            } else {
                f3 = 0.8f;
                if (f <= 10000.0f) {
                    return 0.8f;
                }
                if (f > FLING_VELOCITY_HIGHEST) {
                    return DISTANCE_SCALE_MIN;
                }
                f2 = ((f - 10000.0f) / 10000.0f) * DISTANCE_SCALE_MIN;
            }
            return f3 - f2;
        }

        private float getDurationScale(float f) {
            float f2;
            float f3;
            int i = (f > FLING_VELOCITY_LOWEST ? 1 : (f == FLING_VELOCITY_LOWEST ? 0 : -1));
            float f4 = DURATION_SCALE_MAX;
            if (i <= 0) {
                return DURATION_SCALE_MAX;
            }
            if (f <= FLING_VELOCITY_LOW) {
                f2 = (f - FLING_VELOCITY_LOWEST) / 4000.0f;
                f3 = 0.49999994f;
            } else {
                f4 = 0.8f;
                if (f <= 10000.0f) {
                    return 0.8f;
                }
                if (f > FLING_VELOCITY_HIGHEST) {
                    return 0.5f;
                }
                f2 = (f - 10000.0f) / 10000.0f;
                f3 = 0.3f;
            }
            return f4 - (f2 * f3);
        }

        private long getFrameIntervalNanos() {
            try {
                if (this.mChoreographer == null) {
                    this.mChoreographer = Choreographer.getInstance();
                }
                if (this.mGetFrameIntervalNanos == null) {
                    Method declaredMethod = Class.forName("android.view.Choreographer").getDeclaredMethod("getFrameIntervalNanos", new Class[0]);
                    this.mGetFrameIntervalNanos = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                return ((Long) this.mGetFrameIntervalNanos.invoke(this.mChoreographer, new Object[0])).longValue();
            } catch (Exception e) {
                if (!SpringOverScroller.DEBUG) {
                    return 0;
                }
                Log.e(SpringOverScroller.TAG, "getFrameIntervalNanos error" + e);
                return 0;
            }
        }

        private double getSplineMinDelta(float f) {
            double d = (double) f;
            if (d <= DELTA_POSITION_VELOCITY_LOW) {
                return DELTA_POSITION_LOW;
            }
            if (d <= DELTA_POSITION_VELOCITY_HIGH) {
                return DELTA_POSITION_MID;
            }
            return DELTA_POSITION_HIGH;
        }

        private boolean lostVelocity() {
            if (Math.abs(this.mCurrentState.mVelocity) >= 5.0d) {
                return false;
            }
            if (!SpringOverScroller.DEBUG) {
                return true;
            }
            Log.d(SpringOverScroller.TAG, this + " lostVelocity");
            return true;
        }

        /* access modifiers changed from: private */
        public void updateComputeTimeFromCallback(long j) {
            this.mLastComputeTimeFromCallback = this.mCurrentComputeTimeFromCallback;
            this.mCurrentComputeTimeFromCallback = j;
            this.mComputeTimeFromCallbackUpdated = true;
        }

        public void calculateRefreshTime() {
            this.mCurrentComputeTime = SystemClock.elapsedRealtime();
            if (this.mComputeTimeFromCallbackUpdated) {
                this.mComputeTimeFromCallbackUpdated = false;
                if (SpringOverScroller.DEBUG) {
                    Log.d(SpringOverScroller.TAG, "update if: " + (((float) (this.mCurrentComputeTimeFromCallback - this.mLastComputeTimeFromCallback)) / SpringOverScroller.NANO_ONE_SECOND));
                }
                float unused = SpringOverScroller.mRefreshTime = Math.max((float) SpringOverScroller.MIN_FRAME_INTERVAL, ((float) (this.mCurrentComputeTimeFromCallback - this.mLastComputeTimeFromCallback)) / SpringOverScroller.NANO_ONE_SECOND);
            } else {
                if (SpringOverScroller.DEBUG) {
                    Log.d(SpringOverScroller.TAG, "update else: " + (((float) (this.mCurrentComputeTime - this.mLastComputeTime)) / 1000.0f));
                }
                float unused2 = SpringOverScroller.mRefreshTime = Math.max((float) SpringOverScroller.MIN_FRAME_INTERVAL, ((float) (this.mCurrentComputeTime - this.mLastComputeTime)) / 1000.0f);
            }
            if (SpringOverScroller.mRefreshTime > SpringOverScroller.ERROR_THRESHOLD) {
                if (SpringOverScroller.DEBUG) {
                    Log.d(SpringOverScroller.TAG, "update: error mRefreshTime = " + SpringOverScroller.mRefreshTime);
                }
                float unused3 = SpringOverScroller.mRefreshTime = SpringOverScroller.MIN_FRAME_INTERVAL;
            }
            if (SpringOverScroller.DEBUG) {
                StringBuilder sb = new StringBuilder("update: mRefreshTime = ");
                sb.append(SpringOverScroller.mRefreshTime);
                sb.append(" mLastComputeTime = ");
                v61.c(sb, this.mLastComputeTime, SpringOverScroller.TAG);
            }
            this.mLastComputeTime = this.mCurrentComputeTime;
        }

        public double getCurrentValue() {
            return this.mCurrentState.mPosition;
        }

        public double getDisplacementDistanceForState(PhysicsState physicsState) {
            return Math.abs(this.mEndValue - physicsState.mPosition);
        }

        public double getEndValue() {
            return this.mEndValue;
        }

        public double getVelocity() {
            return this.mCurrentState.mVelocity;
        }

        public void initFling(int i, int i2) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.mStartTime = currentAnimationTimeMillis;
            this.mLastFlingUpdateTime = currentAnimationTimeMillis;
            this.mCOUICount = 1;
            sTimeIncrease = 1.0f;
            this.mFlingConfig.setFriction((double) this.mFlingFriction);
            this.mFlingConfig.setTension(0.0d);
            setConfig(this.mFlingConfig);
            setCurrentValue((double) i, true);
            setVelocity((double) i2);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mLastComputeTime = elapsedRealtime;
            this.mCurrentComputeTime = elapsedRealtime;
        }

        public boolean isAtRest() {
            if (Math.abs(this.mCurrentState.mVelocity) > this.mRestSpeedThreshold || (getDisplacementDistanceForState(this.mCurrentState) > this.mDisplacementFromRestThreshold && this.mConfig.mTension != 0.0d)) {
                return false;
            }
            return true;
        }

        public void notifyEdgeReached(int i, int i2, int i3) {
            PhysicsState physicsState = this.mCurrentState;
            physicsState.mPosition = (double) i;
            PhysicsState physicsState2 = this.mPreviousState;
            physicsState2.mPosition = 0.0d;
            physicsState2.mVelocity = 0.0d;
            PhysicsState physicsState3 = this.mTempState;
            physicsState3.mPosition = (double) i2;
            physicsState3.mVelocity = physicsState.mVelocity;
        }

        public void setAtRest() {
            PhysicsState physicsState = this.mCurrentState;
            double d = physicsState.mPosition;
            this.mEndValue = d;
            this.mTempState.mPosition = d;
            physicsState.mVelocity = 0.0d;
            this.mIsSpringBack = false;
            this.mCancelCallback = true;
        }

        public void setConfig(ReboundConfig reboundConfig) {
            if (reboundConfig != null) {
                this.mConfig = reboundConfig;
                return;
            }
            throw new IllegalArgumentException("springConfig is required");
        }

        public void setCurrentValue(double d, boolean z) {
            this.mStartValue = d;
            if (!this.mIsScrollView) {
                this.mPreviousState.mPosition = 0.0d;
                this.mTempState.mPosition = 0.0d;
            }
            this.mCurrentState.mPosition = d;
            if (z) {
                setAtRest();
            }
        }

        public void setEndValue(double d) {
            if (this.mEndValue != d) {
                this.mStartValue = getCurrentValue();
                this.mEndValue = d;
                this.mFinished = false;
            }
        }

        public void setVelocity(double d) {
            if (Math.abs(d - this.mCurrentState.mVelocity) >= 1.0000000116860974E-7d) {
                this.mCurrentState.mVelocity = d;
            }
        }

        public boolean springBack(int i, int i2, int i3) {
            setCurrentValue((double) i, false);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mLastComputeTime = elapsedRealtime;
            this.mCurrentComputeTime = elapsedRealtime;
            if (i > i3 || i < i2) {
                if (i > i3) {
                    setEndValue((double) i3);
                } else if (i < i2) {
                    setEndValue((double) i2);
                }
                this.mIsSpringBack = true;
                this.mSpringBackConfig.setFriction((double) SpringOverScroller.mSpringBackFriction);
                this.mSpringBackConfig.setTension((double) (this.mSpringBackTensionMultiple * 16.0f));
                setConfig(this.mSpringBackConfig);
                return true;
            }
            setConfig(new ReboundConfig((double) this.mFlingFriction, 0.0d));
            return false;
        }

        public void startScroll(int i, int i2, int i3, long j) {
            this.mScrollStart = i;
            int i4 = i + i2;
            this.mScrollFinal = i4;
            this.mEndValue = (double) i4;
            this.mDuration = i3;
            this.mScrollStartTime = j;
            setConfig(this.mFlingConfig);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mLastComputeTime = elapsedRealtime;
            this.mCurrentComputeTime = elapsedRealtime;
        }

        public boolean update() {
            String str;
            calculateRefreshTime();
            boolean z = this.mIsSpringBack;
            String str2 = SpringOverScroller.TAG;
            if (!z) {
                if (isAtRest()) {
                    this.mCancelCallback = true;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float frameIntervalNanos = (float) getFrameIntervalNanos();
                if (frameIntervalNanos != 0.0f) {
                    float unused = SpringOverScroller.mRefreshTime = Math.min((frameIntervalNanos / 1000.0f) / SpringOverScroller.NANO_TO_MILLIS, ((float) (currentAnimationTimeMillis - this.mLastFlingUpdateTime)) / 1000.0f);
                }
                this.mLastFlingUpdateTime = currentAnimationTimeMillis;
                double d = this.mCurrentState.mPosition;
                if (!this.mWithSpring || this.mIsSpringBack) {
                    calculateOnceWithRebound();
                } else if (this.mSimulateSplineDuration <= 0) {
                    if (SpringOverScroller.DEBUG) {
                        Log.d(str2, this + " update end : SPLINE OSpring error duration");
                    }
                    return false;
                } else {
                    calculateCurStateWithInterpolator(Math.max((float) (currentAnimationTimeMillis - this.mStartTime), 0.0f) / ((float) this.mSimulateSplineDuration));
                }
                double d2 = this.mCurrentState.mPosition;
                double abs = Math.abs(d2 - d);
                if (!this.mWithSpring && abs < this.mSplineMinDelta && SpringOverScroller.mRefreshTime != 0.0f) {
                    if (SpringOverScroller.DEBUG) {
                        Log.d(str2, this + " update end : deltaPosition < 0.2");
                    }
                    return false;
                } else if (!this.mWithSpring || !lostVelocity()) {
                    double d3 = this.mEndValue;
                    if ((d2 - d3) * (d - d3) <= 0.0d) {
                        this.mCurrentState.mPosition = d3;
                        if (SpringOverScroller.DEBUG) {
                            Log.d(str2, this + " update end : reaching final " + this.mEndValue);
                        }
                        return false;
                    } else if (Double.isNaN(this.mCurrentState.mVelocity) || Double.isNaN(this.mCurrentState.mPosition)) {
                        if (SpringOverScroller.DEBUG) {
                            Log.d(str2, this + " update end : mVelocity or mPosition NaN ");
                        }
                        return false;
                    } else {
                        str = str2;
                    }
                } else {
                    if (SpringOverScroller.DEBUG) {
                        Log.d(str2, this + " update end : lostVelocity when BALLISTIC (or only SPLINE)");
                    }
                    return false;
                }
            } else if (isAtRest()) {
                return false;
            } else {
                PhysicsState physicsState = this.mCurrentState;
                double d4 = physicsState.mPosition;
                double d5 = physicsState.mVelocity;
                PhysicsState physicsState2 = this.mTempState;
                double d6 = physicsState2.mPosition;
                double d7 = physicsState2.mVelocity;
                double displacementDistanceForState = getDisplacementDistanceForState(physicsState);
                if (!this.mTensionAdjusted && displacementDistanceForState < 180.0d) {
                    this.mTensionAdjusted = true;
                } else if (displacementDistanceForState < 0.25d) {
                    this.mCurrentState.mPosition = this.mEndValue;
                    this.mTensionAdjusted = false;
                    this.mIsSpringBack = false;
                    this.mCancelCallback = true;
                    return false;
                }
                double d8 = d4;
                while (true) {
                    double d9 = (this.mEndValue - d6) * this.mConfig.mTension;
                    double d10 = ((((double) SpringOverScroller.mRefreshTime) * d9) / MIN_FLING_FRICTION_REDUCE) + d5;
                    ReboundConfig reboundConfig = this.mConfig;
                    str = str2;
                    double d11 = ((this.mEndValue - (((((double) SpringOverScroller.mRefreshTime) * d5) / MIN_FLING_FRICTION_REDUCE) + d8)) * reboundConfig.mTension) - (reboundConfig.mFriction * d10);
                    double d12 = ((((double) SpringOverScroller.mRefreshTime) * d11) / MIN_FLING_FRICTION_REDUCE) + d5;
                    ReboundConfig reboundConfig2 = this.mConfig;
                    double d13 = ((this.mEndValue - (((((double) SpringOverScroller.mRefreshTime) * d10) / MIN_FLING_FRICTION_REDUCE) + d8)) * reboundConfig2.mTension) - (reboundConfig2.mFriction * d12);
                    d6 = (((double) SpringOverScroller.mRefreshTime) * d12) + d8;
                    double d14 = (((double) SpringOverScroller.mRefreshTime) * d13) + d5;
                    ReboundConfig reboundConfig3 = this.mConfig;
                    double d15 = ((this.mEndValue - d6) * reboundConfig3.mTension) - (reboundConfig3.mFriction * d14);
                    d8 = ((((d10 + d12) * MIN_FLING_FRICTION_REDUCE) + d5 + d14) * 0.16699999570846558d * ((double) SpringOverScroller.mRefreshTime)) + d8;
                    d5 = ((((d11 + d13) * MIN_FLING_FRICTION_REDUCE) + d9 + d15) * 0.16699999570846558d * ((double) SpringOverScroller.mRefreshTime)) + d5;
                    PhysicsState physicsState3 = this.mTempState;
                    physicsState3.mVelocity = d14;
                    physicsState3.mPosition = d6;
                    PhysicsState physicsState4 = this.mCurrentState;
                    physicsState4.mVelocity = d5;
                    physicsState4.mPosition = d8;
                    if (Math.abs(d4 - d8) > SpringOverScroller.MIN_UPDATE_ONE_STEP || !this.mIsSpringBack || isAtRest()) {
                        break;
                    }
                    str2 = str;
                    d4 = d4;
                }
                this.mCOUICount++;
            }
            if (!SpringOverScroller.DEBUG) {
                return true;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this);
            sb.append(" <<< FLING_MODE: update mSplineDuration:");
            sb.append(this.mSplineDuration);
            sb.append(" ,elapsedInternalTime:");
            mu7.b(this.mLastFlingUpdateTime, this.mStartTime, sb, " ,mFinal:");
            sb.append(this.mEndValue);
            sb.append(" ,position:");
            sb.append(this.mCurrentState.mPosition);
            sb.append(" ,velocity:");
            sb.append(this.mCurrentState.mVelocity);
            sb.append(" ,tension: ");
            sb.append(this.mConfig.mTension);
            sb.append(" ,friction: ");
            sb.append(this.mConfig.mFriction);
            sb.append(" ,mOplusCount:");
            sb.append(this.mCOUICount);
            sb.append(" >>> ");
            Log.d(str, sb.toString());
            return true;
        }

        public void updateScroll(float f) {
            PhysicsState physicsState = this.mCurrentState;
            int i = this.mScrollStart;
            physicsState.mPosition = (double) (Math.round(f * ((float) (this.mScrollFinal - i))) + i);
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
        mSpringBackFriction = 12.19f;
    }

    public SpringOverScroller(Context context, Interpolator interpolator) {
        super(context, interpolator);
        this.mMode = 2;
        this.mEnableFlingSpeedIncrease = true;
        this.mLastFlingSpeedIncreaseRate = 1.0f;
        this.mIsUpdateTimeFromCallback = false;
        this.mCallback = new Choreographer.FrameCallback() { // from class: com.coui.appcompat.scroll.SpringOverScroller.1
            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                if (SpringOverScroller.this.mScrollerX != null) {
                    SpringOverScroller.this.mScrollerX.updateComputeTimeFromCallback(j);
                }
                if (SpringOverScroller.this.mScrollerY != null) {
                    SpringOverScroller.this.mScrollerY.updateComputeTimeFromCallback(j);
                }
                SpringOverScroller springOverScroller = SpringOverScroller.this;
                springOverScroller.mLastComputeTimeFromCallback = springOverScroller.mCurrentComputeTimeFromCallback;
                SpringOverScroller.this.mCurrentComputeTimeFromCallback = j;
                SpringOverScroller.this.mIsUpdateTimeFromCallback = true;
                if (!SpringOverScroller.this.mCancelCallback) {
                    Choreographer.getInstance().postFrameCallback(this);
                }
            }
        };
        this.mScrollerX = new ReboundOverScroller();
        this.mScrollerY = new ReboundOverScroller();
        if (interpolator == null) {
            this.mInterpolator = new COUIViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
        setRefreshRateUnConvert(SOLVER_TIMESTEP_SEC);
        this.mContext = context;
        this.mFrameRateHelper = new COUlFrameRateScrollSceneHelper(false);
    }

    private int increaseVelocityIfNeed(int i) {
        if (!this.mEnableFlingSpeedIncrease) {
            return i;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int i2 = this.mContinuousFlingCount;
        if (i2 > 0) {
            if (currentTimeMillis - this.mLastFlingTime > 500 || i < 8000) {
                resetFlingSpeedValue();
                return i;
            }
            this.mLastFlingTime = currentTimeMillis;
            int i3 = i2 + 1;
            this.mContinuousFlingCount = i3;
            if (i3 <= 4) {
                return i;
            }
            float f = this.mLastFlingSpeedIncreaseRate * FLING_SPEED_INCREASE_RATE;
            this.mLastFlingSpeedIncreaseRate = f;
            return Math.max(-70000, Math.min((int) (((float) i) * f), (int) FLING_SPEED_INCREASE_MAX_VELOCITY));
        } else if (i2 != 0) {
            return i;
        } else {
            this.mContinuousFlingCount = i2 + 1;
            this.mLastFlingTime = currentTimeMillis;
            return i;
        }
    }

    private void limitEdgeReachedVelocityIfNeed(ReboundOverScroller reboundOverScroller) {
        if (this.mEnableFlingSpeedIncrease && this.mContinuousFlingCount > 4) {
            ReboundOverScroller.PhysicsState physicsState = reboundOverScroller.mCurrentState;
            double d = physicsState.mVelocity;
            if (d > 20000.0d) {
                physicsState.mVelocity = 1000.0d;
            } else if (d < -20000.0d) {
                physicsState.mVelocity = -1000.0d;
            }
        }
    }

    private void resetFlingSpeedValue() {
        this.mLastFlingTime = 0;
        this.mContinuousFlingCount = 0;
        this.mLastFlingSpeedIncreaseRate = 1.0f;
    }

    private void setRefreshRateUnConvert(float f) {
        mRefreshTime = f;
    }

    private static synchronized void setStaticSpringBackFriction(float f) {
        synchronized (SpringOverScroller.class) {
            mSpringBackFriction = f;
        }
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void abortAnimation() {
        if (DEBUG) {
            Log.d(TAG, "abortAnimation", new Throwable());
        }
        this.mMode = 2;
        this.mScrollerX.setAtRest();
        this.mScrollerY.setAtRest();
        this.mCancelCallback = true;
        this.mFrameRateHelper.setFrameRate(false);
    }

    public void cancelCallback() {
        this.mCancelCallback = true;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public boolean computeScrollOffset() {
        boolean z = true;
        if (isCOUIFinished()) {
            if (!this.mScrollerX.mCancelCallback || !this.mScrollerY.mCancelCallback) {
                z = false;
            }
            this.mCancelCallback = z;
            return false;
        }
        int i = this.mMode;
        if (i == 0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mScrollerX.mScrollStartTime;
            int i2 = this.mScrollerX.mDuration;
            if (currentAnimationTimeMillis < ((long) i2)) {
                float interpolation = this.mInterpolator.getInterpolation(((float) currentAnimationTimeMillis) / ((float) i2));
                this.mScrollerX.updateScroll(interpolation);
                this.mScrollerY.updateScroll(interpolation);
            } else {
                this.mScrollerX.updateScroll(1.0f);
                this.mScrollerY.updateScroll(1.0f);
                abortAnimation();
            }
        } else if (i == 1 && !this.mScrollerX.update() && !this.mScrollerY.update()) {
            abortAnimation();
        }
        return true;
    }

    public void enableFrameRate(boolean z) {
        this.mFrameRateHelper.enableFrameRate(z);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        fling(i, i2, i3, i4, i5, i6, i7, i8);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrX() {
        return (int) Math.round(this.mScrollerX.getCurrentValue());
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUICurrY() {
        return (int) Math.round(this.mScrollerY.getCurrentValue());
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalX() {
        return (int) this.mScrollerX.getEndValue();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final int getCOUIFinalY() {
        return (int) this.mScrollerY.getEndValue();
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocity() {
        double velocity = this.mScrollerX.getVelocity();
        double velocity2 = this.mScrollerY.getVelocity();
        return (float) ((int) Math.sqrt((velocity2 * velocity2) + (velocity * velocity)));
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityX() {
        return (float) this.mScrollerX.getVelocity();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public float getCurrVelocityY() {
        return (float) this.mScrollerY.getVelocity();
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public final boolean isCOUIFinished() {
        boolean isAtRest = this.mScrollerX.isAtRest();
        boolean isAtRest2 = this.mScrollerY.isAtRest();
        if (DEBUG) {
            StringBuilder sb = new StringBuilder("scrollX is rest: ");
            sb.append(this.mScrollerX.isAtRest());
            sb.append("  scrollY is rest: ");
            sb.append(this.mScrollerY.isAtRest());
            sb.append("  mMode = ");
            ci5.a(sb, this.mMode, TAG);
        }
        if (!isAtRest || !isAtRest2 || this.mMode == 0) {
            return false;
        }
        return true;
    }

    public boolean isEnableFlingSpeedIncrease() {
        return this.mEnableFlingSpeedIncrease;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public boolean isScrollingInDirection(float f, float f2) {
        int i = (int) (this.mScrollerX.mEndValue - this.mScrollerX.mStartValue);
        int i2 = (int) (this.mScrollerY.mEndValue - this.mScrollerY.mStartValue);
        if (!isFinished() && Math.signum(f) == Math.signum((float) i) && Math.signum(f2) == Math.signum((float) i2)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        this.mScrollerX.notifyEdgeReached(i, i2, i3);
        springBack(i, 0, 0, i2, 0, 0);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void notifyVerticalEdgeReached(int i, int i2, int i3) {
        this.mScrollerY.notifyEdgeReached(i, i2, i3);
        springBack(0, i, 0, 0, 0, i2);
    }

    public void postChoreographerCallback() {
        if (DEBUG) {
            Log.d(TAG, "postChoreographerCallback: post Callback");
        }
        Choreographer.getInstance().postFrameCallback(this.mCallback);
    }

    public void removeChoreographerCallback() {
        if (DEBUG) {
            Log.d(TAG, "removeChoreographerCallback: remove Callback");
        }
        Choreographer.getInstance().removeFrameCallback(this.mCallback);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityX(float f) {
        this.mScrollerX.mCurrentState.mVelocity = (double) f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCurrVelocityY(float f) {
        this.mScrollerY.mCurrentState.mVelocity = (double) f;
    }

    public void setDebug(boolean z) {
        DEBUG = z;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        if (this.mEnableFlingSpeedIncrease != z) {
            this.mEnableFlingSpeedIncrease = z;
            resetFlingSpeedValue();
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFlingFriction(float f) {
        this.mScrollerX.mFlingFriction = f;
        this.mScrollerY.mFlingFriction = f;
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setInterpolator(Interpolator interpolator) {
        if (interpolator == null) {
            this.mInterpolator = new COUIViscousFluidInterpolator();
        } else {
            this.mInterpolator = interpolator;
        }
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setIsScrollView(boolean z) {
        this.mScrollerX.mIsScrollView = z;
        this.mScrollerY.mIsScrollView = z;
    }

    public void setRefreshRate(float f) {
        mRefreshTime = ((float) Math.round(10000.0f / f)) / 10000.0f;
    }

    public void setSpringBackFriction(float f) {
        setStaticSpringBackFriction(f);
    }

    public void setSpringBackTensionMultiple(float f) {
        this.mScrollerX.mSpringBackTensionMultiple = f;
        this.mScrollerY.mSpringBackTensionMultiple = f;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public boolean springBack(int i, int i2, int i3, int i4, int i5, int i6) {
        if (DEBUG) {
            StringBuilder a2 = bl2.a("springBack startX = ", i, " startY = ", i2, " minX = ");
            u61.b(a2, i3, " minY = ", i5, " maxY = ");
            a2.append(i6);
            Log.d(TAG, a2.toString(), new Throwable());
        }
        boolean springBack = this.mScrollerX.springBack(i, i3, i4);
        boolean springBack2 = this.mScrollerY.springBack(i2, i5, i6);
        if (springBack || springBack2) {
            this.mMode = 1;
        }
        if (springBack || springBack2) {
            return true;
        }
        return false;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    public void triggerCallback() {
        removeChoreographerCallback();
        postChoreographerCallback();
        this.mCancelCallback = false;
        this.mScrollerX.mCancelCallback = false;
        this.mScrollerY.mCancelCallback = false;
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4);
    }

    @Override // android.widget.OverScroller, com.coui.appcompat.scroll.COUIIOverScroller
    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        if (DEBUG) {
            StringBuilder a2 = bl2.a("startScroll startX = ", i, " startY = ", i2, " dx = ");
            u61.b(a2, i3, " dy = ", i4, " duration = ");
            a2.append(i5);
            Log.d(TAG, a2.toString(), new Throwable());
        }
        this.mMode = 0;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.mScrollerX.startScroll(i, i3, i5, currentAnimationTimeMillis);
        this.mScrollerY.startScroll(i2, i4, i5, currentAnimationTimeMillis);
        this.mFrameRateHelper.setFrameRate(true);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void fling(int i, int i2, int i3, int i4) {
        if (DEBUG) {
            Log.d(TAG, yge.a(bl2.a("fling startX = ", i, " startY = ", i2, " velocityX = "), i3, " velocityY = ", i4), new Throwable());
        }
        this.mMode = 1;
        this.mScrollerX.fling(i, Integer.MIN_VALUE, Integer.MAX_VALUE, increaseVelocityIfNeed(i3), 0);
        this.mScrollerY.fling(i2, Integer.MIN_VALUE, Integer.MAX_VALUE, increaseVelocityIfNeed(i4), 0);
        this.mFrameRateHelper.setFrameRate(true);
    }

    public SpringOverScroller(Context context) {
        this(context, null);
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setCOUIFriction(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setDurationRatio(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalX(int i) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setFinalY(int i) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityXRatio(float f) {
    }

    @Override // com.coui.appcompat.scroll.COUIIOverScroller
    public void setVelocityYRatio(float f) {
    }
}
