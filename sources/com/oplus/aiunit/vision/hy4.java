package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectFactory.kt */
/* loaded from: classes8.dex */
public final class hy4 extends Lambda implements Function0<String> {
    public static final hy4 INSTANCE = new hy4();

    public hy4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[createCoordinator] can not create effect cause size is null";
    }
}
