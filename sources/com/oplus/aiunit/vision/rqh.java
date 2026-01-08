package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationStrategyLookup.kt */
/* loaded from: classes8.dex */
public final class rqh extends Lambda implements Function0<Boolean> {
    public static final rqh INSTANCE = new rqh();

    public rqh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("is_single_4k_dolby_codec_device", false, 6));
    }
}
