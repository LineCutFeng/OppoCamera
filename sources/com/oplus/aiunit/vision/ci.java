package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.toolkits.AISettings;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndesSearchPluginSupportCheckStrategy.kt */
/* loaded from: classes9.dex */
public final class ci extends tp4 {
    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        boolean isGlobalDepSupported = AISettings.isGlobalDepSupported(context);
        boolean e = bq4.e("is_agree_ai_unit_privacy", false, 4);
        if (!isGlobalDepSupported || !e) {
            return false;
        }
        return true;
    }
}
