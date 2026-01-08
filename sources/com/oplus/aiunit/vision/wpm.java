package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParam.kt */
/* loaded from: classes9.dex */
public final class wpm extends ypm<Bitmap> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpm(Bitmap bitmap, Bitmap bitmap2) {
        super(bitmap, bitmap2);
        Intrinsics.checkNotNullParameter(bitmap, "inputData");
        Intrinsics.checkNotNullParameter(bitmap2, "outputData");
    }
}
