package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AppAbilityBrokerImpl.kt */
/* loaded from: classes7.dex */
public final class q01 extends Lambda implements Function0<String> {
    public static final q01 INSTANCE = new q01();

    public q01() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doCheckIsolatedProcessOrThrow] Only main process can publish abilities, isolated process is not permitted!";
    }
}
