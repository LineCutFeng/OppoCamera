package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class oe2 extends Lambda implements Function0<Boolean> {
    public static final oe2 INSTANCE = new oe2();

    public oe2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_disable_local_hdr_layer", false, 6));
    }
}
