package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoStrategyLookup.kt */
/* loaded from: classes9.dex */
public final class uxg extends Lambda implements Function0<Boolean> {
    public static final uxg INSTANCE = new uxg();

    public uxg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_single_4k_dolby_codec_device", false, 6));
    }
}
