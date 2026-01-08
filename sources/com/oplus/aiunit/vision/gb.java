package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateInterceptors.kt */
/* loaded from: classes10.dex */
public final class gb extends Lambda implements Function0<Integer> {
    public static final gb INSTANCE = new gb();

    public gb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        return Integer.valueOf(bq4.f("ai_eliminate_detect_state", 0));
    }
}
