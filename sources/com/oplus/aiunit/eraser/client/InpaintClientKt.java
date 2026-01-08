package com.oplus.aiunit.eraser.client;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bl2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class InpaintClientKt {
    public static final String toSimpleString(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        StringBuilder a2 = bl2.a("(", width, ", ", height, ", ");
        a2.append(config);
        a2.append(")");
        return a2.toString();
    }
}
