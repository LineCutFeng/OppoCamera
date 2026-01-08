package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: GradientColorKeyframeAnimation.java */
/* loaded from: classes.dex */
public final class u89 extends hfb<s89> {
    public final s89 i;

    public u89(List<ffb<s89>> list) {
        super(list);
        int i = 0;
        s89 s89 = list.get(0).b;
        i = s89 != null ? s89.b.length : i;
        this.i = new s89(new float[i], new int[i]);
    }

    @Override // com.oplus.aiunit.vision.oq1
    public final Object g(ffb ffb, float f) {
        s89 s89 = (s89) ffb.b;
        s89 s892 = (s89) ffb.c;
        s89 s893 = this.i;
        s893.getClass();
        int[] iArr = s89.b;
        int length = iArr.length;
        int[] iArr2 = s892.b;
        if (length == iArr2.length) {
            for (int i = 0; i < iArr.length; i++) {
                float f2 = s89.f9796a[i];
                float f3 = s892.f9796a[i];
                PointF pointF = x0d.f11925a;
                s893.f9796a[i] = kw5.a(f3, f2, f, f2);
                s893.b[i] = zzb.f(f, iArr[i], iArr2[i]);
            }
            return s893;
        }
        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
        sb.append(iArr.length);
        sb.append(" vs ");
        throw new IllegalArgumentException(cic.a(sb, iArr2.length, ")"));
    }
}
