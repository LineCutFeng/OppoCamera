package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class ben extends Lambda implements Function0<String> {
    final /* synthetic */ long $duration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ben(long j) {
        super(0);
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return aw.a("[calculateProgress] duration is <= 0: ", this.$duration);
    }
}
