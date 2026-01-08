package com.oplus.aiunit.vision;

import android.animation.TypeEvaluator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: AnimatableValue.kt */
/* loaded from: classes8.dex */
public final class ex3<T> implements vw0<T> {

    /* renamed from: a  reason: collision with root package name */
    public final T f3879a;
    public final TypeEvaluator<T> b;
    public T c;
    public T d;
    public long e = -1;
    public long f;
    public Interpolator g;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.tii */
    /* JADX WARN: Multi-variable type inference failed */
    public ex3(tii tii, zii zii) {
        Intrinsics.checkNotNullParameter(zii, "evaluator");
        this.f3879a = tii;
        this.b = zii;
        this.c = tii;
        this.d = tii;
    }

    @Override // com.oplus.aiunit.vision.vw0
    public final T a() {
        if (this.f <= 0) {
            return this.d;
        }
        float f = (float) RangesKt___RangesKt.coerceIn(((double) (AnimationUtils.currentAnimationTimeMillis() - this.e)) / ((double) this.f), 0.0d, 1.0d);
        if (f >= 1.0f) {
            return this.d;
        }
        if (f <= 0.0f) {
            return this.c;
        }
        Interpolator interpolator = this.g;
        if (interpolator != null) {
            f = interpolator.getInterpolation(f);
        }
        return this.b.evaluate(f, this.c, this.d);
    }

    @Override // com.oplus.aiunit.vision.vw0
    public final void b(T t, long j, Interpolator interpolator) {
        if (!Intrinsics.areEqual(this.d, t)) {
            this.c = a();
            this.d = t;
            this.f = j;
            this.g = interpolator;
            this.e = AnimationUtils.currentAnimationTimeMillis();
        }
    }
}
