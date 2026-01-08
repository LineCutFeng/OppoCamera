package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.dynamicanimation.animation.DynamicAnimation;
import com.oplus.aiunit.vision.kw5;

/* loaded from: classes.dex */
public class COUIPanelDragToHiddenAnimation extends DynamicAnimation<COUIPanelDragToHiddenAnimation> {
    private final DragForce mFlingForce;
    private float mStartVelocity = 0.0f;
    private float mEndVelocity = -1.0f;
    private long mStartTime = 0;
    private long mDuration = 120;

    /* loaded from: classes.dex */
    public static final class DragForce implements Force {
        private static final float DEFAULT_FRICTION = -4.2f;
        private static final float THOUSAND = 1000.0f;
        private static final float VELOCITY_THRESHOLD_MULTIPLIER = 62.5f;
        private static final float ZERO = 0.0f;
        private float mVelocityThreshold;
        private final DynamicAnimation.MassState mMassState = new DynamicAnimation.MassState();
        private float mFriction = DEFAULT_FRICTION;
        private long mStartTime = 0;
        private long mEndTime = 0;
        private float mStartVelocity = 0.0f;
        private float mEndVelocity = 0.0f;
        private float mStartValue = 0.0f;
        private float mEndValue = 0.0f;

        private float getCurrentValue(long j) {
            long j2 = this.mEndTime;
            if (j >= j2) {
                return this.mEndValue;
            }
            long j3 = this.mStartTime;
            float f = ((float) (j - j3)) / ((float) (j2 - j3));
            float f2 = this.mStartValue;
            return kw5.a(this.mEndValue, f2, f, f2);
        }

        private float getCurrentVelocity(long j) {
            long j2 = this.mEndTime;
            if (j >= j2) {
                return this.mEndVelocity;
            }
            long j3 = this.mStartTime;
            float f = ((float) (j - j3)) / ((float) (j2 - j3));
            float f2 = this.mStartVelocity;
            return kw5.a(this.mEndVelocity, f2, f, f2);
        }

        @Override // androidx.dynamicanimation.animation.Force
        public float getAcceleration(float f, float f2) {
            return this.mMassState.mVelocity;
        }

        public float getFrictionScalar() {
            return this.mFriction / DEFAULT_FRICTION;
        }

        @Override // androidx.dynamicanimation.animation.Force
        public boolean isAtEquilibrium(float f, float f2) {
            if (Math.abs(f2) < this.mVelocityThreshold) {
                return true;
            }
            return false;
        }

        public void setFrictionScalar(float f) {
            this.mFriction = f * DEFAULT_FRICTION;
        }

        public void setValueThreshold(float f) {
            this.mVelocityThreshold = f * VELOCITY_THRESHOLD_MULTIPLIER;
        }

        public DynamicAnimation.MassState updateValueAndVelocity(float f, float f2, long j, long j2) {
            if (this.mEndVelocity < 0.0f) {
                float f3 = (float) j2;
                this.mMassState.mVelocity = (float) (Math.exp((double) ((f3 / 1000.0f) * this.mFriction)) * ((double) f2));
                DynamicAnimation.MassState massState = this.mMassState;
                float f4 = this.mFriction;
                massState.mValue = (float) ((Math.exp((double) ((f4 * f3) / 1000.0f)) * ((double) (f2 / f4))) + ((double) (f - (f2 / f4))));
            } else {
                this.mMassState.mVelocity = getCurrentVelocity(j);
                this.mMassState.mValue = getCurrentValue(j);
            }
            DynamicAnimation.MassState massState2 = this.mMassState;
            if (isAtEquilibrium(massState2.mValue, massState2.mVelocity)) {
                this.mMassState.mVelocity = 0.0f;
            }
            return this.mMassState;
        }
    }

    public COUIPanelDragToHiddenAnimation(FloatValueHolder floatValueHolder) {
        super(floatValueHolder);
        DragForce dragForce = new DragForce();
        this.mFlingForce = dragForce;
        dragForce.setValueThreshold(getValueThreshold());
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public float getAcceleration(float f, float f2) {
        return this.mFlingForce.getAcceleration(f, f2);
    }

    public float getFriction() {
        return this.mFlingForce.getFrictionScalar();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean isAtEquilibrium(float f, float f2) {
        if (f >= this.mMaxValue || f <= this.mMinValue || this.mFlingForce.isAtEquilibrium(f, f2)) {
            return true;
        }
        return false;
    }

    public COUIPanelDragToHiddenAnimation setDuration(long j) {
        if (j > 0) {
            this.mDuration = j;
            return this;
        }
        throw new IllegalArgumentException("Duration must be positive");
    }

    public COUIPanelDragToHiddenAnimation setEndVelocity(float f) {
        if (f > 0.0f) {
            this.mEndVelocity = f;
            return this;
        }
        throw new IllegalArgumentException("Velocity must be positive");
    }

    public COUIPanelDragToHiddenAnimation setFriction(@FloatRange(from = 0.0d, fromInclusive = false) float f) {
        if (f > 0.0f) {
            this.mFlingForce.setFrictionScalar(f);
            return this;
        }
        throw new IllegalArgumentException("Friction must be positive");
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void setValueThreshold(float f) {
        this.mFlingForce.setValueThreshold(f);
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public void start() {
        long currentTimeMillis = System.currentTimeMillis();
        this.mStartTime = currentTimeMillis;
        this.mFlingForce.mStartTime = currentTimeMillis;
        this.mFlingForce.mEndTime = this.mStartTime + this.mDuration;
        this.mFlingForce.mStartVelocity = this.mStartVelocity;
        this.mFlingForce.mEndVelocity = this.mEndVelocity;
        this.mFlingForce.mStartValue = 0.0f;
        this.mFlingForce.mEndValue = this.mMaxValue;
        super.start();
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public boolean updateValueAndVelocity(long j) {
        long currentTimeMillis = System.currentTimeMillis();
        DynamicAnimation.MassState updateValueAndVelocity = this.mFlingForce.updateValueAndVelocity(this.mValue, this.mVelocity, currentTimeMillis, j);
        float f = updateValueAndVelocity.mValue;
        this.mValue = f;
        float f2 = updateValueAndVelocity.mVelocity;
        this.mVelocity = f2;
        float f3 = this.mEndVelocity;
        if (f3 < 0.0f || (f2 > f3 && currentTimeMillis < this.mStartTime + this.mDuration)) {
            float f4 = this.mMinValue;
            if (f < f4) {
                this.mValue = f4;
                return true;
            }
            float f5 = this.mMaxValue;
            if (f > f5) {
                this.mValue = f5;
                return true;
            } else if (isAtEquilibrium(f, f2)) {
                return true;
            } else {
                return false;
            }
        } else {
            this.mValue = this.mMaxValue;
            return true;
        }
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public COUIPanelDragToHiddenAnimation setMaxValue(float f) {
        super.setMaxValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public COUIPanelDragToHiddenAnimation setMinValue(float f) {
        super.setMinValue(f);
        return this;
    }

    @Override // androidx.dynamicanimation.animation.DynamicAnimation
    public COUIPanelDragToHiddenAnimation setStartVelocity(float f) {
        super.setStartVelocity(f);
        this.mStartVelocity = f;
        return this;
    }

    public <K> COUIPanelDragToHiddenAnimation(K k, FloatPropertyCompat<K> floatPropertyCompat) {
        super(k, floatPropertyCompat);
        DragForce dragForce = new DragForce();
        this.mFlingForce = dragForce;
        dragForce.setValueThreshold(getValueThreshold());
    }
}
