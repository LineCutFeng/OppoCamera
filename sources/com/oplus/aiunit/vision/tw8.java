package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeoSceneLimitProcessor.kt */
/* loaded from: classes8.dex */
public final class tw8 extends Lambda implements Function0<String> {
    public static final tw8 INSTANCE = new tw8();

    public tw8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkGeoServiceDisabled] Have no network use permission from user, cancel Geo updating";
    }
}
