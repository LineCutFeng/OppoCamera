package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveVideoEditTransformUtils.kt */
/* loaded from: classes10.dex */
public final class g6e {
    public static boolean a(Size size, Size size2) {
        Intrinsics.checkNotNullParameter(size, "size1");
        Intrinsics.checkNotNullParameter(size2, "size2");
        int min = Math.min(size.getWidth(), size.getHeight());
        int max = Math.max(size.getWidth(), size.getHeight());
        int min2 = Math.min(size2.getWidth(), size2.getHeight());
        int max2 = Math.max(size2.getWidth(), size2.getHeight());
        int height = size.getHeight() * size.getWidth();
        int height2 = size2.getHeight() * size2.getWidth();
        if (height == 0 || height2 == 0 ? height != height2 : (((float) Math.abs(min2 - min)) * 1.0f) / ((float) Math.max(min2, min)) >= 0.008f || (((float) Math.abs(max2 - max)) * 1.0f) / ((float) Math.max(max2, max)) >= 0.008f) {
            return false;
        }
        return true;
    }
}
