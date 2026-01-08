package com.oplus.aiunit.vision;

import android.animation.TimeInterpolator;
import android.view.animation.PathInterpolator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: TimeAnimator.kt */
/* loaded from: classes9.dex */
public class i9m {

    /* renamed from: a  reason: collision with root package name */
    public TimeInterpolator f5406a;
    public long b = 433;
    public long c = 0;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;

    public i9m(PathInterpolator pathInterpolator) {
        Intrinsics.checkNotNullParameter(pathInterpolator, "interpolator");
        this.f5406a = pathInterpolator;
    }

    public final float a() {
        long j;
        float f;
        boolean z;
        if (this.f) {
            j = this.g;
        } else {
            j = System.currentTimeMillis();
        }
        long j2 = this.c;
        long j3 = this.b;
        if (this.d) {
            f = (float) (((double) ((int) (j - j2))) / ((double) j3));
        } else {
            f = 1.0f;
        }
        float coerceAtMost = RangesKt.coerceAtMost(1.0f, RangesKt.coerceAtLeast(0.0f, f));
        if (coerceAtMost == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.d = false;
            this.e = true;
        }
        return this.f5406a.getInterpolation(coerceAtMost);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" duration = ");
        sb.append(this.b);
        sb.append(" \n startTime = ");
        return mu7.a(sb, this.c, ' ');
    }
}
