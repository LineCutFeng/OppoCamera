package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealmePrivacyWatermarkDrawConfig.kt */
/* loaded from: classes9.dex */
public final class kgi extends w3i {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kgi(Context context, jsn jsn, float f, float f2, float f3) {
        super(context, jsn, f, f2, f3);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsn, "watermarkInfo");
    }

    @Override // com.oplus.aiunit.vision.so1
    public final float f(int i) {
        return super.f(i) * 3.0f;
    }
}
