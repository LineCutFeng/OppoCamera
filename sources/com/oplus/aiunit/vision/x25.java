package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DTTravelApi.kt */
/* loaded from: classes9.dex */
public final class x25 extends Lambda implements Function0<String> {
    public static final x25 INSTANCE = new x25();

    public x25() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getDTLabelData, DT label data is null or empty";
    }
}
