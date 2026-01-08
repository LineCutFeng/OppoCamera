package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkVM.kt */
/* loaded from: classes10.dex */
public final class g1o extends Lambda implements Function0<String> {
    public static final g1o INSTANCE = new g1o();

    public g1o() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermark] watermark is animating, only update UI state";
    }
}
