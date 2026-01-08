package com.oplus.aiunit.vision;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpeedDetector.kt */
/* loaded from: classes6.dex */
public final class n3l extends Lambda implements Function0<ScheduledExecutorService> {
    public static final n3l INSTANCE = new n3l();

    public n3l() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ScheduledExecutorService invoke() {
        return Executors.newScheduledThreadPool(2);
    }
}
