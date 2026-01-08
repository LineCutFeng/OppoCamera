package com.oplus.aiunit.vision;

import android.graphics.PointF;
import java.util.List;

/* compiled from: GradientColorKeyframeAnimation.java */
/* loaded from: classes7.dex */
public final class t89 extends gfb<r89> {
    public final r89 i;

    public t89(List<efb<r89>> list) {
        super(list);
        int i = 0;
        r89 r89 = list.get(0).b;
        i = r89 != null ? r89.b.length : i;
        this.i = new r89(new float[i], new int[i]);
    }

    @Override // com.oplus.aiunit.vision.pq1
    public final Object g(efb efb, float f) {
        r89 r89 = (r89) efb.b;
        r89 r892 = (r89) efb.c;
        r89 r893 = this.i;
        r893.getClass();
        int[] iArr = r89.b;
        int length = iArr.length;
        int[] iArr2 = r892.b;
        if (length == iArr2.length) {
            for (int i = 0; i < iArr.length; i++) {
                float f2 = r89.f9328a[i];
                float f3 = r892.f9328a[i];
                PointF pointF = w0d.f11513a;
                r893.f9328a[i] = kw5.a(f3, f2, f, f2);
                r893.b[i] = pu8.d(f, iArr[i], iArr2[i]);
            }
            return r893;
        }
        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
        sb.append(iArr.length);
        sb.append(" vs ");
        throw new IllegalArgumentException(cic.a(sb, iArr2.length, ")"));
    }
}
