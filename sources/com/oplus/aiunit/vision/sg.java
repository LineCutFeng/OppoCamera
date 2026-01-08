package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AISceneryVM.kt */
/* loaded from: classes10.dex */
public final class sg extends Lambda implements Function0<String> {
    final /* synthetic */ long $startRotateTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sg(long j) {
        super(0);
        this.$startRotateTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$startRotateTime, new StringBuilder("[getAISceneryOriginBitmap] rotate bitmap cost time: "));
    }
}
