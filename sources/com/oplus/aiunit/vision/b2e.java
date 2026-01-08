package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSection.kt */
/* loaded from: classes10.dex */
public final class b2e extends Lambda implements Function0<String> {
    final /* synthetic */ long $positionUs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b2e(long j) {
        super(0);
        this.$positionUs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onSeekComplete] positionUs: " + this.$positionUs + ", thread=" + Thread.currentThread().getName();
    }
}
