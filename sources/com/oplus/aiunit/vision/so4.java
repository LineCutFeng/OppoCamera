package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: IDownsampleStrategy.kt */
/* loaded from: classes8.dex */
public class so4 implements t8a {

    /* renamed from: a  reason: collision with root package name */
    public final fin f10017a;
    public final fin b;

    public so4() {
        int i;
        int i2 = 2048;
        if (v1c.b()) {
            i = 2048;
        } else {
            i = 4096;
        }
        this.f10017a = w07.c(new h3b(i, i));
        i2 = v1c.b() ? 1024 : i2;
        this.b = w07.c(new h3b(i2, i2));
    }

    @Override // com.oplus.aiunit.vision.t8a
    public final fin a(fin fin, int i) {
        Intrinsics.checkNotNullParameter(fin, "srcSpec");
        fin fin2 = this.f10017a;
        double d = (double) i;
        int sqrt = (int) (((double) ((float) fin2.f4158a)) / Math.sqrt(d));
        int sqrt2 = (int) (((double) ((float) fin2.b)) / Math.sqrt(d));
        int i2 = fin.f4158a;
        int i3 = fin.b;
        if (i2 < sqrt && i3 < sqrt2) {
            return fin;
        }
        float f = ((float) sqrt) / ((float) i2);
        float f2 = (float) sqrt2;
        float f3 = (float) i3;
        float coerceAtMost = RangesKt.coerceAtMost(f, f2 / f3);
        fin fin3 = this.b;
        float f4 = (float) i2;
        float coerceAtMost2 = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(coerceAtMost, RangesKt.coerceAtLeast(((float) fin3.f4158a) / f4, ((float) fin3.b) / f3)), 1.0f);
        return w07.c(new h3b((int) (f4 * coerceAtMost2), (int) (f3 * coerceAtMost2)));
    }
}
