package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class oih extends Lambda implements Function0<String> {
    final /* synthetic */ Long $oliveDuration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oih(Long l) {
        super(0);
        this.$oliveDuration = l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateItemStateForLivephoto] disable for durationLimit, duration=" + this.$oliveDuration;
    }
}
