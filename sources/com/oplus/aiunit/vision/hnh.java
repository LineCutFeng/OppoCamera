package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.tii;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PresentationAlignment.kt */
/* loaded from: classes8.dex */
public final class hnh {
    public static final tii a(k38 k38, tii tii) {
        float f;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(k38, "contentSize");
        Intrinsics.checkNotNullParameter(tii, "layoutArea");
        float m2 = tii.m2() / tii.L1();
        float b = k38.b() / k38.a();
        int i = (m2 > b ? 1 : (m2 == b ? 0 : -1));
        float[] fArr = tii.f8797a;
        if (i > 0) {
            f2 = tii.L1() * b;
            f3 = tii.L1();
            f = ((tii.m2() - f2) / 2.0f) + fArr[0];
            f4 = fArr[1];
        } else {
            f2 = tii.m2();
            f3 = tii.m2() / b;
            float f5 = fArr[0];
            f4 = ((tii.L1() - f3) / 2.0f) + fArr[1];
            f = f5;
        }
        LinkedList linkedList = tii.d;
        return tii.b.c(f, f4, f2 + f, f3 + f4);
    }
}
