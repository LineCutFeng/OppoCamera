package com.oplus.aiunit.vision;

import android.view.animation.Interpolator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Polynomial10Interpolator.kt */
/* loaded from: classes9.dex */
public class ghh implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f4588a;
    public final float b;

    public ghh(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "factors");
        this.f4588a = fArr;
        this.b = 1.0f;
        float sum = ArraysKt.sum(fArr);
        if (sum > 0.0f) {
            this.b = 1.0f / sum;
            if (fArr.length != 10) {
                throw new IllegalArgumentException(cic.a(new StringBuilder("FactorsSize["), fArr.length, "] of Polynomial10Interpolator must be 10."));
            }
            return;
        }
        throw new IllegalArgumentException("FactorsSummary[" + sum + "] of Polynomial10Interpolator must > 0f.");
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        float f2 = f;
        float f3 = 0.0f;
        for (int i = 0; i < 10; i++) {
            f3 += this.f4588a[i] * f2;
            f2 *= f;
        }
        return w90.b(f3 * this.b, 0.0f, 1.0f);
    }
}
