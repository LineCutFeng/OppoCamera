package com.coui.appcompat.animation;

import android.view.animation.BaseInterpolator;
import androidx.annotation.RequiresApi;

@RequiresApi(api = 22)
/* loaded from: classes5.dex */
public class COUISpringInterpolator extends BaseInterpolator {
    private static final double DEFAULT_DAMPINGRATIO = 1.15d;
    private static final double DEFAULT_STIFFNESS = 40.0d;
    private static final float DEFAULT_VELOCITY_UNIT = 15000.0f;
    private static final double VELOCITY_MAX = 20000.0d;
    private double mAngularFreq;
    private final float mCutRatio;
    private final double mDampingRatio;
    private float mFinalValue;
    private final double mImpulse;
    private final double mInitialVel;
    private boolean mIsFling;
    private final double mUnDampedAngularFreq;

    public COUISpringInterpolator(double d, double d2) {
        this(d, d2, 0.0d, DEFAULT_VELOCITY_UNIT);
    }

    private float getOriginInterpolation(float f) {
        double d;
        double sinh;
        double cosh;
        double d2;
        double cosh2;
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = f;
        }
        float f3 = f2 * this.mCutRatio;
        double d3 = (double) f3;
        double exp = Math.exp((-this.mDampingRatio) * this.mUnDampedAngularFreq * d3);
        double d4 = this.mDampingRatio;
        if (d4 < 1.0d) {
            sinh = Math.cos(this.mAngularFreq * d3);
            cosh = Math.sin(this.mAngularFreq * d3) * this.mImpulse;
        } else {
            if (Double.compare(1.0d, d4) == 0) {
                d2 = (this.mImpulse * d3) + 1.0d;
                cosh2 = Math.exp(((double) (-f3)) * this.mUnDampedAngularFreq);
            } else {
                double d5 = this.mUnDampedAngularFreq;
                double d6 = this.mDampingRatio;
                double sqrt = Math.sqrt((d6 * d6) - 1.0d) * d5;
                if (!this.mIsFling) {
                    d2 = exp / sqrt;
                    double d7 = (this.mDampingRatio * this.mUnDampedAngularFreq) + (-this.mInitialVel);
                    double d8 = ((double) f) * sqrt;
                    cosh2 = (Math.cosh(d8) * sqrt) + (Math.sinh(d8) * d7);
                } else {
                    exp /= sqrt;
                    double d9 = this.mDampingRatio;
                    sinh = Math.sinh(d9 * d3) * ((this.mUnDampedAngularFreq * d9) + (-this.mInitialVel));
                    cosh = Math.cosh(this.mDampingRatio * d3) * sqrt;
                }
            }
            d = cosh2 * d2;
            return (float) (1.0d - d);
        }
        d = (cosh + sinh) * exp;
        return (float) (1.0d - d);
    }

    public float getCutRatio() {
        return this.mCutRatio;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (this.mFinalValue == -1.0f) {
            float f2 = 1.0f;
            float originInterpolation = getOriginInterpolation(1.0f);
            if (originInterpolation != 0.0f && !Float.isNaN(originInterpolation)) {
                f2 = originInterpolation;
            }
            this.mFinalValue = f2;
        }
        return getOriginInterpolation(f) / this.mFinalValue;
    }

    public float getSpeed(float f) {
        double d;
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = f;
        }
        double d2 = (double) f2;
        double exp = Math.exp(((double) (-this.mCutRatio)) * this.mDampingRatio * this.mUnDampedAngularFreq * d2);
        double d3 = this.mDampingRatio;
        if (d3 < 1.0d) {
            float f3 = this.mCutRatio;
            double d4 = this.mImpulse;
            double d5 = this.mUnDampedAngularFreq;
            double d6 = this.mAngularFreq;
            double d7 = ((d4 * d3 * d5) + d6) * ((double) (-f3));
            double cos = Math.cos(((double) this.mCutRatio) * this.mAngularFreq * d2);
            d = Math.abs(((cos * ((d4 * d6) - (d3 * d5)) * ((double) f3)) + (Math.sin(((double) f3) * d6 * d2) * d7)) * exp);
        } else if (Double.compare(1.0d, d3) == 0) {
            float f4 = this.mCutRatio;
            double d8 = this.mImpulse;
            double d9 = this.mUnDampedAngularFreq;
            double exp2 = Math.exp(((double) (-f4)) * d9 * d2);
            d = Math.abs(exp2 * ((d8 - d9) - (((d8 * ((double) f4)) * d9) * d2)) * ((double) f4));
        } else {
            double d10 = this.mUnDampedAngularFreq;
            double d11 = this.mDampingRatio;
            double sqrt = Math.sqrt((d11 * d11) - 1.0d) * d10;
            float f5 = this.mCutRatio;
            double d12 = this.mInitialVel;
            double d13 = this.mDampingRatio;
            double d14 = this.mUnDampedAngularFreq;
            double d15 = ((((d12 * d13) * d14) + (sqrt * sqrt)) - (((d13 * d13) * d14) * d14)) * ((double) f5);
            if (!this.mIsFling) {
                double d16 = (double) f;
                d = Math.abs(((Math.cosh(((double) this.mCutRatio) * sqrt * d16) * ((double) (-f5)) * d12 * sqrt) + (Math.sinh(((double) f5) * sqrt * d16) * d15)) * (exp / sqrt));
            } else {
                double cosh = Math.cosh(((double) this.mCutRatio) * this.mDampingRatio * d2);
                d = Math.abs(((cosh * (((d13 * d14) - d12) - (d14 * sqrt)) * ((double) f5) * d13) + (Math.sinh(((double) f5) * d13 * d2) * d15)) * (exp / sqrt));
            }
        }
        return (float) d;
    }

    public COUISpringInterpolator(double d, double d2, double d3, float f) {
        this(Math.pow(6.283185307179586d / (d == 0.0d ? 1.0d : d), 2.0d), 1.0d - d2, d3, 1.0f, f);
    }

    public COUISpringInterpolator(double d, double d2, double d3, float f, float f2, boolean z) {
        this(d, d2, d3, f, f2);
        this.mIsFling = z;
    }

    public COUISpringInterpolator(double d, double d2, double d3, float f, float f2) {
        this.mFinalValue = -1.0f;
        double sqrt = Math.sqrt(d <= 0.0d ? DEFAULT_STIFFNESS : d);
        this.mUnDampedAngularFreq = sqrt;
        d2 = d2 <= 0.0d ? DEFAULT_DAMPINGRATIO : d2;
        this.mDampingRatio = d2;
        double min = Math.min(Math.abs(d3), (double) VELOCITY_MAX) / ((double) (f2 <= 0.0f ? DEFAULT_VELOCITY_UNIT : f2));
        this.mInitialVel = min;
        this.mCutRatio = f <= 0.0f ? 1.0f : f;
        if (d2 < 1.0d) {
            double sqrt2 = Math.sqrt(1.0d - (d2 * d2)) * sqrt;
            this.mAngularFreq = sqrt2;
            this.mImpulse = ((d2 * sqrt) - min) / sqrt2;
        } else if (Double.compare(1.0d, d2) == 0) {
            this.mImpulse = (-min) + sqrt;
        } else {
            this.mImpulse = (d2 * sqrt) + (-min);
        }
    }
}
