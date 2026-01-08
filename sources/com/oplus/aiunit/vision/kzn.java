package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkSheet.kt */
/* loaded from: classes10.dex */
public final class kzn extends Lambda implements Function0<String> {
    public static final kzn INSTANCE = new kzn();

    public kzn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[removeWatermark] watermark is drawing or animating, only update UI state";
    }
}
