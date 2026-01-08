package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceInfoHelper.kt */
/* loaded from: classes9.dex */
public final class yn7 {
    public static boolean[] a(pel.b[] bVarArr, int i) {
        Intrinsics.checkNotNullParameter(bVarArr, "array");
        boolean[] zArr = new boolean[i];
        int length = bVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            zArr[i2] = bVarArr[i2].c();
        }
        return zArr;
    }

    public static void b(pel.c[] cVarArr) {
        Intrinsics.checkNotNullParameter(cVarArr, "array");
        float[] fArr = new float[30];
        int length = cVarArr.length;
        for (int i = 0; i < length; i++) {
            fArr[i] = cVarArr[i].c();
        }
    }

    public static int[] c(pel.g[] gVarArr, int i) {
        Intrinsics.checkNotNullParameter(gVarArr, "array");
        int[] iArr = new int[i];
        int length = gVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = gVarArr[i2].c();
        }
        return iArr;
    }
}
