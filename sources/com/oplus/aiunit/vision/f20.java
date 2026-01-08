package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class f20 extends Lambda implements Function0<String> {
    final /* synthetic */ long $makeMicroStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f20(long j) {
        super(0);
        this.$makeMicroStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$makeMicroStart, new StringBuilder("[SaveStyleTask] makeMicro cost="));
    }
}
