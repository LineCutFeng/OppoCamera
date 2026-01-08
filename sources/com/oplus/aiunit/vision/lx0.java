package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;

/* compiled from: Animation.java */
/* loaded from: classes9.dex */
public abstract class lx0 {
    public Interpolator b;
    public long c;

    /* renamed from: a  reason: collision with root package name */
    public long f6952a = -2;
    public int d = 60;
    public int e = 0;

    public final boolean a(long j) {
        long j2 = this.f6952a;
        if (j2 == -2) {
            return false;
        }
        if (j2 == -1) {
            this.e = 0;
            this.f6952a = j;
        }
        if (j >= this.f6952a + this.c) {
            float floatValue = ((Float) tgc.f(Float.valueOf(((float) this.e) / ((float) this.d)), Float.valueOf(0.0f), Float.valueOf(1.0f))).floatValue();
            Interpolator interpolator = this.b;
            if (interpolator != null) {
                floatValue = interpolator.getInterpolation(floatValue);
            }
            c(floatValue);
            int i = this.e;
            if (i >= this.d) {
                this.f6952a = -2;
            }
            this.e = i + 1;
        }
        if (this.f6952a != -2) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        if (this.f6952a != -2) {
            return true;
        }
        return false;
    }

    public abstract void c(float f);
}
