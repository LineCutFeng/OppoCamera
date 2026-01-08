package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class j7o extends Lambda implements Function0<String> {
    final /* synthetic */ long $costTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j7o(long j) {
        super(0);
        this.$costTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "buildAllXqipMemCache costTime=" + this.$costTime;
    }
}
