package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;

/* compiled from: AnimationHelper.java */
/* loaded from: classes9.dex */
public final class vx0 {

    /* renamed from: a  reason: collision with root package name */
    public static final PathInterpolator f11449a = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final PathInterpolator b = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static final PathInterpolator c = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);

    /* compiled from: AnimationHelper.java */
    /* loaded from: classes9.dex */
    public interface a {
        void a();

        void b(float f);
    }

    /* compiled from: AnimationHelper.java */
    /* loaded from: classes9.dex */
    public interface b {
    }

    /* compiled from: AnimationHelper.java */
    /* loaded from: classes9.dex */
    public static class c implements a {
    }

    public static boolean a(y28 y28, long j) {
        if (y28 == null || !y28.b()) {
            return false;
        }
        return y28.a(j);
    }

    public static y28 b(float f, float f2, int i, int i2, PathInterpolator pathInterpolator) {
        y28 y28 = new y28(f, f2, i);
        y28.c = (long) i2;
        y28.b = pathInterpolator;
        if (!y28.b()) {
            y28.f6952a = -1;
        }
        return y28;
    }
}
