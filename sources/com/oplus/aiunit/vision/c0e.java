package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.time.Duration;

/* compiled from: OliveFrameFillerChecker.kt */
/* loaded from: classes8.dex */
public final class c0e extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0e(long j) {
        super(0);
        this.$it = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getOliveVideoRange] finished, time used: " + ((Object) Duration.m1465toStringimpl(this.$it));
    }
}
