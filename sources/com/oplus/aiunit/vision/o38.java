package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatVec2.kt */
/* loaded from: classes8.dex */
public final class o38 extends q38 {
    public o38() {
        super(new float[4]);
    }

    @Override // com.oplus.aiunit.vision.q38
    public final q38 k() {
        float[] fArr = this.f8797a;
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        return new o38(copyOf);
    }

    @Override // com.oplus.aiunit.vision.q38
    public final q38 n(float f, float f2, float f3, float f4) {
        super.n(f, f2, f3, f4);
        return this;
    }

    @Override // com.oplus.aiunit.vision.q38, java.lang.Object
    public final String toString() {
        float[] fArr = this.f8797a;
        float f = fArr[0];
        float f2 = fArr[1];
        return "FloatVec2(x=" + f + ", y=" + f2 + ")";
    }

    public o38(float[] fArr, int i) {
        super(fArr);
    }
}
