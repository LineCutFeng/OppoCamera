package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoSliceRetriever.kt */
/* loaded from: classes8.dex */
public final class yhn extends Lambda implements Function0<Boolean> {
    public static final yhn INSTANCE = new yhn();

    public yhn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(bq4.e("feature_is_support_dolby_video_hardware_decoder", false, 6));
    }
}
