package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EliminateSection.kt */
/* loaded from: classes10.dex */
public final class u27 extends Lambda implements Function0<String> {
    final /* synthetic */ long $duration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u27(long j) {
        super(0);
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[updatePasserbyDetectViewState] from start to success cost time:"), this.$duration, "ms");
    }
}
