package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BrightenPreviewTransitionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class pe2 extends Lambda implements Function0<Boolean> {
    public static final pe2 INSTANCE = new pe2();

    public pe2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_hdr_image_only_dimming", false, 6));
    }
}
