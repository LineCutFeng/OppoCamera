package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: LottieValueAnimator.java */
/* loaded from: classes.dex */
public final class q1c extends wr1 implements Choreographer.FrameCallback {
    @Nullable
    public y0c j;
    public float c = 1.0f;
    public boolean d = false;
    public long e = 0;
    public float f = 0.0f;
    public int g = 0;
    public float h = -2.1474836E9f;
    public float i = 2.1474836E9f;
    @VisibleForTesting
    public boolean k = false;

    @MainThread
    public final void b() {
        g(true);
        boolean f = f();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(this, f);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public final void cancel() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        g(true);
    }

    public final float d() {
        y0c y0c = this.j;
        if (y0c == null) {
            return 0.0f;
        }
        float f = this.i;
        if (f == 2.1474836E9f) {
            return y0c.l;
        }
        return f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        float f;
        float f2;
        boolean z = false;
        if (this.k) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        y0c y0c = this.j;
        if (y0c != null && this.k) {
            long j2 = this.e;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float abs = ((float) j3) / ((1.0E9f / y0c.m) / Math.abs(this.c));
            float f3 = this.f;
            if (f()) {
                abs = -abs;
            }
            float f4 = f3 + abs;
            this.f = f4;
            float e = e();
            float d = d();
            PointF pointF = x0d.f11925a;
            if (f4 >= e && f4 <= d) {
                z = true;
            }
            boolean z2 = !z;
            this.f = x0d.b(this.f, e(), d());
            this.e = j;
            a();
            if (z2) {
                int repeatCount = getRepeatCount();
                CopyOnWriteArraySet copyOnWriteArraySet = this.b;
                if (repeatCount == -1 || this.g < getRepeatCount()) {
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                    }
                    this.g++;
                    if (getRepeatMode() == 2) {
                        this.d = !this.d;
                        this.c = -this.c;
                    } else {
                        if (f()) {
                            f = d();
                        } else {
                            f = e();
                        }
                        this.f = f;
                    }
                    this.e = j;
                } else {
                    if (this.c < 0.0f) {
                        f2 = e();
                    } else {
                        f2 = d();
                    }
                    this.f = f2;
                    g(true);
                    boolean f5 = f();
                    Iterator it2 = copyOnWriteArraySet.iterator();
                    while (it2.hasNext()) {
                        ((Animator.AnimatorListener) it2.next()).onAnimationEnd(this, f5);
                    }
                }
            }
            if (this.j != null) {
                float f6 = this.f;
                if (f6 < this.h || f6 > this.i) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
                }
            }
            jgb.a();
        }
    }

    public final float e() {
        y0c y0c = this.j;
        if (y0c == null) {
            return 0.0f;
        }
        float f = this.h;
        if (f == -2.1474836E9f) {
            return y0c.k;
        }
        return f;
    }

    public final boolean f() {
        if (this.c < 0.0f) {
            return true;
        }
        return false;
    }

    @MainThread
    public final void g(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getAnimatedFraction() {
        float e;
        float d;
        float e2;
        if (this.j == null) {
            return 0.0f;
        }
        if (f()) {
            e = d() - this.f;
            d = d();
            e2 = e();
        } else {
            e = this.f - e();
            d = d();
            e2 = e();
        }
        return e / (d - e2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        float f;
        y0c y0c = this.j;
        if (y0c == null) {
            f = 0.0f;
        } else {
            float f2 = this.f;
            float f3 = y0c.k;
            f = (f2 - f3) / (y0c.l - f3);
        }
        return Float.valueOf(f);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        y0c y0c = this.j;
        if (y0c == null) {
            return 0;
        }
        return (long) y0c.b();
    }

    public final void h(y0c y0c) {
        boolean z;
        if (this.j == null) {
            z = true;
        } else {
            z = false;
        }
        this.j = y0c;
        if (z) {
            j((float) ((int) Math.max(this.h, y0c.k)), (float) ((int) Math.min(this.i, y0c.l)));
        } else {
            j((float) ((int) y0c.k), (float) ((int) y0c.l));
        }
        float f = this.f;
        this.f = 0.0f;
        i((float) ((int) f));
        a();
    }

    public final void i(float f) {
        if (this.f != f) {
            this.f = x0d.b(f, e(), d());
            this.e = 0;
            a();
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.k;
    }

    public final void j(float f, float f2) {
        float f3;
        float f4;
        if (f <= f2) {
            y0c y0c = this.j;
            if (y0c == null) {
                f3 = -3.4028235E38f;
            } else {
                f3 = y0c.k;
            }
            if (y0c == null) {
                f4 = Float.MAX_VALUE;
            } else {
                f4 = y0c.l;
            }
            this.h = x0d.b(f, f3, f4);
            this.i = x0d.b(f2, f3, f4);
            i((float) ((int) x0d.b(this.f, f, f2)));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.d) {
            this.d = false;
            this.c = -this.c;
        }
    }
}
