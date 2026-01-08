package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoSceneLimitProcessor.kt */
/* loaded from: classes8.dex */
public final class uw8 extends Lambda implements Function0<String> {
    public static final uw8 INSTANCE = new uw8();

    public uw8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkGeoServiceDisabled] privacy aggreement button is not permitted! cancel Geo updating";
    }
}
