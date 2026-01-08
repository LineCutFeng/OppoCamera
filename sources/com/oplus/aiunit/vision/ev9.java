package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HeaderTipScrollBehavior.kt */
/* loaded from: classes10.dex */
public final class ev9 extends Lambda implements Function0<String> {
    final /* synthetic */ long $duration;
    final /* synthetic */ int $endHeight;
    final /* synthetic */ int $startHeight;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ev9(long j, int i, int i2) {
        super(0);
        this.$duration = j;
        this.$endHeight = i;
        this.$startHeight = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[startScrollAnima] start duration=" + this.$duration + " d=" + (this.$endHeight - this.$startHeight) + ' ';
    }
}
