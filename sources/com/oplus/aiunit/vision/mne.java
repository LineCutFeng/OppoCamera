package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;

/* compiled from: OverScroller.java */
/* loaded from: classes10.dex */
public final class mne {

    /* renamed from: a  reason: collision with root package name */
    public final a f7247a;
    public Interpolator b;

    /* compiled from: OverScroller.java */
    /* loaded from: classes10.dex */
    public static class a {
        public static final float[] g = new float[101];
        public static final float[] h = new float[101];

        /* renamed from: a  reason: collision with root package name */
        public float f7248a;
        public float b;
        public float c;
        public long d;
        public long e;
        public boolean f = true;

        static {
            float a2;
            float f;
            float f2;
            float f3;
            Math.log(0.78d);
            Math.log(0.9d);
            float f4 = 0.0f;
            for (int i = 0; i < 100; i++) {
                float f5 = ((float) i) / 100.0f;
                float f6 = 1.0f;
                while (true) {
                    a2 = vp1.a(f6, f4, 2.0f, f4);
                    f = 1.0f - a2;
                    f2 = 3.0f * a2 * f;
                    f3 = a2 * a2 * a2;
                    float f7 = (((0.35000002f * a2) + (0.175f * f)) * f2) + f3;
                    if (((double) Math.abs(f7 - f5)) < 1.0E-5d) {
                        break;
                    } else if (f7 > f5) {
                        f6 = a2;
                    } else {
                        f4 = a2;
                    }
                }
                g[i] = (((f * 0.5f) + a2) * f2) + f3;
            }
            g[100] = 1.0f;
            h[100] = 1.0f;
        }

        public a(Context context) {
            ViewConfiguration.getScrollFriction();
            float f = context.getResources().getDisplayMetrics().density;
        }
    }

    public mne(Context context, oo ooVar) {
        this.b = ooVar;
        this.f7247a = new a(context);
    }
}
