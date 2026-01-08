package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: AnimatableGradientColorValue.java */
/* loaded from: classes7.dex */
public final class vv0 extends bn1 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vv0(ArrayList arrayList) {
        super(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            efb efb = (efb) arrayList.get(i);
            r89 r89 = (r89) efb.b;
            r89 r892 = (r89) efb.c;
            if (!(r89 == null || r892 == null)) {
                float[] fArr = r89.f9328a;
                int length = fArr.length;
                float[] fArr2 = r892.f9328a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i2 = 0;
                    for (int i3 = 0; i3 < length2; i3++) {
                        float f2 = fArr3[i3];
                        if (f2 != f) {
                            fArr3[i2] = f2;
                            i2++;
                            f = fArr3[i3];
                        }
                    }
                    float[] copyOfRange = Arrays.copyOfRange(fArr3, 0, i2);
                    efb = new efb(r89.a(copyOfRange), r892.a(copyOfRange));
                }
            }
            arrayList.set(i, efb);
        }
    }

    @Override // com.oplus.aiunit.vision.uw0
    public final pq1<r89, r89> a() {
        return new t89((List) this.b);
    }
}
