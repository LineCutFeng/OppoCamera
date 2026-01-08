package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoSceneLimitProcessor.kt */
/* loaded from: classes8.dex */
public final class ww8 extends Lambda implements Function0<String> {
    public static final ww8 INSTANCE = new ww8();

    public ww8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkGeoServiceDisabled] skip scheduleJob when background";
    }
}
