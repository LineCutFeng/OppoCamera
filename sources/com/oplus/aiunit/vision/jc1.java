package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioMixSystem.kt */
/* loaded from: classes8.dex */
public final class jc1 extends Lambda implements Function0<String> {
    final /* synthetic */ long $timestampNanos;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jc1(long j) {
        super(0);
        this.$timestampNanos = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lp6.a("[6][AudioMix][onUpdateEntities] timestamp: ", this.$timestampNanos / ((long) 1000000), "ms");
    }
}
