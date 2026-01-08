package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocationInfoUpdateManager.kt */
/* loaded from: classes8.dex */
public final class qyb extends Lambda implements Function0<String> {
    public static final qyb INSTANCE = new qyb();

    public qyb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isAbortCurrentGeoJob] skip when geo disabled";
    }
}
