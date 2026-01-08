package com.oplus.aiunit.vision;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class bv0 extends tp4 {
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        if (!bq4.d("feature_is_support_multimodal", true, false) || !bq4.d("feature_is_support_ocrembedding", true, false)) {
            return false;
        }
        return true;
    }
}
