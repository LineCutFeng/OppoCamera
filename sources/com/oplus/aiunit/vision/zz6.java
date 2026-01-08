package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.oplus.wrapper.os.Trace;
import java.util.Iterator;

/* compiled from: EffectiveValueAnimator.java */
/* loaded from: classes7.dex */
public final class zz6 extends dn1 implements Choreographer.FrameCallback {
    public final String d;
    @Nullable
    public ky6 m;
    public float e = 1.0f;
    public boolean f = false;
    public long g = 0;
    public float h = 0.0f;
    public float i = 0.0f;
    public int j = 0;
    public float k = -2.1474836E9f;
    public float l = 2.1474836E9f;
    @VisibleForTesting
    public boolean n = false;
    public boolean o = false;

    public zz6() {
        this.d = "";
        this.d = s9n.d();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public final void cancel() {
        h();
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(g());
        j(true);
    }

    @MainThread
    public final void d() {
        j(true);
        h();
        a(g());
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        float f;
        float f2;
        boolean z = false;
        if (this.n) {
            j(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        ky6 ky6 = this.m;
        if (ky6 != null && this.n) {
            long j2 = this.g;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float abs = ((float) j3) / ((1.0E9f / ky6.m) / Math.abs(this.e));
            float f3 = this.h;
            if (g()) {
                abs = -abs;
            }
            float f4 = f3 + abs;
            float f5 = f();
            float e = e();
            PointF pointF = w0d.f11513a;
            if (f4 >= f5 && f4 <= e) {
                z = true;
            }
            boolean z2 = !z;
            float f6 = this.h;
            float b = w0d.b(f4, f(), e());
            this.h = b;
            if (this.o) {
                b = (float) Math.floor((double) b);
            }
            this.i = b;
            this.g = j;
            if (!this.o || this.h != f6) {
                b();
            }
            if (z2) {
                if (getRepeatCount() == -1 || this.j < getRepeatCount()) {
                    i();
                    Iterator it = this.b.iterator();
                    while (it.hasNext()) {
                        ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
                    }
                    this.j++;
                    if (getRepeatMode() == 2) {
                        this.f = !this.f;
                        this.e = -this.e;
                    } else {
                        if (g()) {
                            f = e();
                        } else {
                            f = f();
                        }
                        this.h = f;
                        this.i = f;
                    }
                    this.g = j;
                } else {
                    if (this.e < 0.0f) {
                        f2 = f();
                    } else {
                        f2 = e();
                    }
                    this.h = f2;
                    this.i = f2;
                    j(true);
                    h();
                    a(g());
                }
            }
            if (this.m != null) {
                float f7 = this.i;
                if (f7 < this.k || f7 > this.l) {
                    throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.k), Float.valueOf(this.l), Float.valueOf(this.i)));
                }
            }
            hgb.a();
        }
    }

    public final float e() {
        ky6 ky6 = this.m;
        if (ky6 == null) {
            return 0.0f;
        }
        float f = this.l;
        if (f == 2.1474836E9f) {
            return ky6.l;
        }
        return f;
    }

    public final float f() {
        ky6 ky6 = this.m;
        if (ky6 == null) {
            return 0.0f;
        }
        float f = this.k;
        if (f == -2.1474836E9f) {
            return ky6.k;
        }
        return f;
    }

    public final boolean g() {
        if (this.e < 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public final float getAnimatedFraction() {
        float f;
        float e;
        float f2;
        if (this.m == null) {
            return 0.0f;
        }
        if (g()) {
            f = e() - this.i;
            e = e();
            f2 = f();
        } else {
            f = this.i - f();
            e = e();
            f2 = f();
        }
        return f / (e - f2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        float f;
        ky6 ky6 = this.m;
        if (ky6 == null) {
            f = 0.0f;
        } else {
            float f2 = this.i;
            float f3 = ky6.k;
            f = (f2 - f3) / (ky6.l - f3);
        }
        return Float.valueOf(f);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        ky6 ky6 = this.m;
        if (ky6 == null) {
            return 0;
        }
        return (long) ky6.b();
    }

    public final void h() {
        if (!this.d.isEmpty()) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
            } catch (Error | Exception unused) {
            }
        }
    }

    public final void i() {
        if (!this.d.isEmpty()) {
            try {
                long j = Trace.TRACE_TAG_VIEW;
                Trace.traceBegin(j, "AnimatorStart " + this.d);
                Trace.traceEnd(Trace.TRACE_TAG_VIEW);
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "lottie_animator", System.identityHashCode(this));
            } catch (Error | Exception unused) {
            }
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.n;
    }

    @MainThread
    public final void j(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.n = false;
        }
    }

    public final void l(ky6 ky6) {
        boolean z;
        if (this.m == null) {
            z = true;
        } else {
            z = false;
        }
        this.m = ky6;
        if (z) {
            o(Math.max(this.k, ky6.k), Math.min(this.l, ky6.l));
        } else {
            o((float) ((int) ky6.k), (float) ((int) ky6.l));
        }
        float f = this.i;
        this.i = 0.0f;
        this.h = 0.0f;
        n((float) ((int) f));
        b();
    }

    public final void n(float f) {
        if (this.h != f) {
            float b = w0d.b(f, f(), e());
            this.h = b;
            if (this.o) {
                b = (float) Math.floor((double) b);
            }
            this.i = b;
            this.g = 0;
            b();
        }
    }

    public final void o(float f, float f2) {
        float f3;
        float f4;
        if (f <= f2) {
            ky6 ky6 = this.m;
            if (ky6 == null) {
                f3 = -3.4028235E38f;
            } else {
                f3 = ky6.k;
            }
            if (ky6 == null) {
                f4 = Float.MAX_VALUE;
            } else {
                f4 = ky6.l;
            }
            float b = w0d.b(f, f3, f4);
            float b2 = w0d.b(f2, f3, f4);
            if (b != this.k || b2 != this.l) {
                this.k = b;
                this.l = b2;
                n((float) ((int) w0d.b(this.i, b, b2)));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.f) {
            this.f = false;
            this.e = -this.e;
        }
    }
}
