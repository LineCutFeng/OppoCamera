package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocationInfoUpdateManager.kt */
/* loaded from: classes8.dex */
public final class ryb extends Lambda implements Function0<String> {
    public static final ryb INSTANCE = new ryb();

    public ryb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onStartJob] Have no network use permission from user, cancel Geo updating";
    }
}
