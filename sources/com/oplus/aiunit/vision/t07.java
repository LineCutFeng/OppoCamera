package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateEntranceHelper.kt */
/* loaded from: classes10.dex */
public final class t07 extends Lambda implements Function0<Boolean> {
    public static final t07 INSTANCE = new t07();

    public t07() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_device_support_ai_eliminate", false, 6));
    }
}
