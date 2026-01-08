package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.oplus.aiunit.vision.q9n;
import java.lang.ref.WeakReference;

/* compiled from: KeyframeParser.java */
/* loaded from: classes.dex */
public final class jfb {
    public static SparseArrayCompat<WeakReference<Interpolator>> b;

    /* renamed from: a  reason: collision with root package name */
    public static final LinearInterpolator f5874a = new LinearInterpolator();
    public static final JsonReader.a c = JsonReader.a.a("t", "s", "e", "o", "i", "h", TypedValues.TransitionType.S_TO, "ti");
    public static final JsonReader.a d = JsonReader.a.a("x", "y");

    public static Interpolator a(PointF pointF, PointF pointF2) {
        int i;
        WeakReference<Interpolator> weakReference;
        Interpolator interpolator;
        Interpolator interpolator2;
        pointF.x = x0d.b(pointF.x, -1.0f, 1.0f);
        pointF.y = x0d.b(pointF.y, -100.0f, 100.0f);
        pointF2.x = x0d.b(pointF2.x, -1.0f, 1.0f);
        float b2 = x0d.b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = b2;
        float f = pointF.x;
        float f2 = pointF.y;
        float f3 = pointF2.x;
        q9n.a aVar = q9n.f8881a;
        if (f != 0.0f) {
            i = (int) (((float) 527) * f);
        } else {
            i = 17;
        }
        if (f2 != 0.0f) {
            i = (int) (((float) (i * 31)) * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (((float) (i * 31)) * f3);
        }
        if (b2 != 0.0f) {
            i = (int) (((float) (i * 31)) * b2);
        }
        synchronized (jfb.class) {
            if (b == null) {
                b = new SparseArrayCompat<>();
            }
            weakReference = b.get(i);
        }
        if (weakReference != null) {
            interpolator = weakReference.get();
        } else {
            interpolator = null;
        }
        if (weakReference == null || interpolator == null) {
            try {
                interpolator2 = PathInterpolatorCompat.create(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    interpolator2 = PathInterpolatorCompat.create(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    interpolator2 = new LinearInterpolator();
                }
            }
            interpolator = interpolator2;
            try {
                WeakReference<Interpolator> weakReference2 = new WeakReference<>(interpolator);
                synchronized (jfb.class) {
                    b.put(i, weakReference2);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.animation.Interpolator] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01c9 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T> com.oplus.aiunit.vision.ffb<T> b(com.airbnb.lottie.parser.moshi.JsonReader r25, com.oplus.aiunit.vision.y0c r26, float r27, com.oplus.aiunit.vision.oan<T> r28, boolean r29, boolean r30) {
        /*
        // Method dump skipped, instructions count: 676
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jfb.b(com.airbnb.lottie.parser.moshi.JsonReader, com.oplus.aiunit.vision.y0c, float, com.oplus.aiunit.vision.oan, boolean, boolean):com.oplus.aiunit.vision.ffb");
    }
}
