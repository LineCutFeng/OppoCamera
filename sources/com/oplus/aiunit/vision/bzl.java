package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextureCropTransformer.kt */
/* loaded from: classes8.dex */
public final class bzl {
    public static f38 a(vyl vyl, f38 f38) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(f38, "outMatrix");
        int width = vyl.getWidth();
        int height = vyl.getHeight();
        if (width <= 0 || height <= 0) {
            f38.k();
            return f38;
        }
        float m2 = vyl.o().m2();
        float L1 = vyl.o().L1();
        if (m2 <= 0.0f || L1 <= 0.0f) {
            f38.k();
            return f38;
        }
        float f = (float) width;
        float f2 = (float) height;
        float f3 = vyl.o().f8797a[0] / f;
        float f4 = vyl.o().f8797a[1] / f2;
        f38.k();
        f38.a();
        f38.c();
        Matrix matrix = f38.d;
        matrix.postScale(m2 / f, L1 / f2);
        float[] fArr = f38.e;
        matrix.getValues(fArr);
        float[] fArr2 = f38.f3945a;
        f38.m(fArr2, fArr);
        f38.a();
        f38.c();
        matrix.postTranslate(f3, f4);
        matrix.getValues(fArr);
        f38.m(fArr2, fArr);
        return f38;
    }
}
