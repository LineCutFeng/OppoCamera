package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public final class i8o extends Lambda implements Function0<String> {
    final /* synthetic */ gam $timeNode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i8o(gam gam) {
        super(0);
        this.$timeNode = gam;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "not need to load disk cache, timeNode=" + this.$timeNode;
    }
}
