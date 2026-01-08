package com.oplus.aiunit.vision;

import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeUtils.kt */
/* loaded from: classes10.dex */
public final class t6 {
    public static final RectF a(RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "<this>");
        float width = rectF.width();
        float height = rectF.height();
        if (width > height) {
            float f = (width - height) * 0.5f;
            return new RectF(rectF.left + f, rectF.top, rectF.right - f, rectF.bottom);
        }
        float f2 = (height - width) * 0.5f;
        return new RectF(rectF.left, rectF.top + f2, rectF.right, rectF.bottom - f2);
    }
}
